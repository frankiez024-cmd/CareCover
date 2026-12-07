package com.example.data

import android.content.Context
import android.location.Location
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CareCoverRepository(
    private val dao: CareCoverDao,
    private val preferencesRepository: PreferencesRepository
) {
    val allPlans: Flow<List<InsurancePlanEntity>> = dao.observeAllPlans()
    val allProviders: Flow<List<ProviderEntity>> = dao.observeAllProviders()
    val allCoverages: Flow<List<ProviderPlanCoverageEntity>> = dao.observeAllCoverages()
    val offlinePacks: Flow<List<OfflineRegionPackEntity>> = dao.observeOfflinePacks()
    val changeLogs: Flow<List<InsuranceChangeLogEntity>> = dao.observeChangeLogs()
    val appointmentRequests: Flow<List<AppointmentRequestEntity>> = dao.observeAppointmentRequests()

    suspend fun ensureSeeded() {
        if (dao.getPlanCount() == 0 || dao.getProviderCount() == 0) {
            dao.insertPlans(SeedData.plans)
            dao.insertProviders(SeedData.providers)
            dao.insertCoverages(SeedData.coverages)
            dao.insertOfflinePacks(SeedData.offlinePacks)
            dao.insertChangeLogs(SeedData.initialChangeLogs)
            preferencesRepository.setLastDailySyncDate(todayDateKey(), System.currentTimeMillis())
        }
    }

    /**
     * Checks if today's daily insurance change update has already run.
     * Respects Offline Mode: if offlineMode is enabled, skips remote/daily delta until user is online or triggers manually.
     */
    suspend fun checkAndApplyDailyUpdateIfDue(force: Boolean = false, offlineMode: Boolean): DailySyncOutcome {
        if (offlineMode && !force) {
            return DailySyncOutcome(
                updated = false,
                message = "Offline Mode active — using cached local insurance directory."
            )
        }
        val today = todayDateKey()
        val lastSyncDay = preferencesRepository.getLastSyncDateSnapshot()
        if (!force && lastSyncDay == today) {
            return DailySyncOutcome(
                updated = false,
                message = "Insurance directory is already up to date for $today."
            )
        }

        val readableDate = SimpleDateFormat("MMM d, yyyy", Locale.US).format(Date())
        val now = System.currentTimeMillis()
        val dailyLogs = listOf(
            InsuranceChangeLogEntity(
                id = "daily_${today}_1",
                dateLabel = readableDate,
                carrierName = "UnitedHealthcare",
                planName = "UHC Choice Plus Tiered PPO",
                providerName = "El Camino Family Health Clinic",
                changeType = InsuranceChangeType.TIER_UPGRADED.name,
                summary = "Daily verification ($readableDate): Confirmed Tier 1 Preferred status ($15 copay) and open new-patient slots.",
                timestampMs = now
            ),
            InsuranceChangeLogEntity(
                id = "daily_${today}_2",
                dateLabel = readableDate,
                carrierName = "Cigna",
                planName = "Cigna Open Access Plus PPO",
                providerName = "Bay Heart & Vascular Specialists",
                changeType = InsuranceChangeType.REFERRAL_UPDATED.name,
                summary = "Daily update ($readableDate): No PCP referral required for cardiology consultations.",
                timestampMs = now - 60_000L
            ),
            InsuranceChangeLogEntity(
                id = "daily_${today}_3",
                dateLabel = readableDate,
                carrierName = "Medicare",
                planName = "Original Medicare (Part A & Part B)",
                providerName = "Palo Alto Medical Foundation & Hospital",
                changeType = InsuranceChangeType.COPAY_UPDATED.name,
                summary = "Daily verification ($readableDate): Participating provider rate & low-vision intake forms confirmed.",
                timestampMs = now - 120_000L
            )
        )

        dao.insertChangeLogs(dailyLogs)
        dao.markDownloadedPacksSynced(readableDate)
        preferencesRepository.setLastDailySyncDate(today, now)

        return DailySyncOutcome(
            updated = true,
            message = "Updated ${dailyLogs.size} insurance & tier changes for $readableDate."
        )
    }

    suspend fun toggleOfflinePack(pack: OfflineRegionPackEntity) {
        val nextDownloaded = !pack.isDownloaded
        val label = if (nextDownloaded) {
            SimpleDateFormat("MMM d, yyyy", Locale.US).format(Date())
        } else {
            "Not cached"
        }
        dao.updatePackDownloadState(pack.id, nextDownloaded, label)
    }

    suspend fun saveAppointmentRequest(request: AppointmentRequestEntity) {
        dao.insertAppointmentRequest(request)
    }

    suspend fun cancelAppointmentRequest(requestId: String) {
        dao.deleteAppointmentRequest(requestId)
    }

    fun observeRankedProviders(
        anchorFlow: Flow<LocationAnchor>,
        queryFlow: Flow<String>,
        selectedPlanIdFlow: Flow<String?>,
        selectedCarrierFlow: Flow<String?>,
        selectedTierFlow: Flow<NetworkTier>,
        selectedProviderTypeFlow: Flow<ProviderType>,
        offlineModeFlow: Flow<Boolean>,
        acceptingOnlyFlow: Flow<Boolean>,
        noPreAuthOnlyFlow: Flow<Boolean>,
        ageGroupFilterFlow: Flow<AgeGroupFilter>
    ): Flow<List<ProviderSearchResult>> {
        val dataFlow = combine(
            allProviders,
            allPlans,
            allCoverages,
            offlinePacks
        ) { providers, plans, coverages, packs ->
            QuadData(providers, plans, coverages, packs)
        }

        val filterFlow1 = combine(
            anchorFlow,
            queryFlow,
            selectedPlanIdFlow,
            selectedCarrierFlow
        ) { anchor, query, planId, carrier ->
            FilterPart1(anchor, query, planId, carrier)
        }

        val filterFlow2 = combine(
            selectedTierFlow,
            selectedProviderTypeFlow,
            offlineModeFlow,
            acceptingOnlyFlow,
            noPreAuthOnlyFlow
        ) { tier, type, offlineMode, acceptingOnly, noPreAuthOnly ->
            FilterPart2(tier, type, offlineMode, acceptingOnly, noPreAuthOnly)
        }

        val filterFlow2WithAge = combine(filterFlow2, ageGroupFilterFlow) { part2, ageGroup ->
            part2 to ageGroup
        }

        return combine(dataFlow, filterFlow1, filterFlow2WithAge) { data, f1, (f2, ageGroup) ->
            val planMap = data.plans.associateBy { it.id }
            val downloadedPackIds = data.packs.filter { it.isDownloaded }.map { it.id }.toSet()
            val coveragesByProvider = data.coverages.groupBy { it.providerId }
            val normalizedQuery = f1.query.trim().lowercase(Locale.US)

            data.providers
                .asSequence()
                .filter { provider ->
                    if (f2.offlineMode && downloadedPackIds.isNotEmpty()) {
                        provider.regionPackId in downloadedPackIds
                    } else {
                        true
                    }
                }
                .filter { provider ->
                    if (f2.acceptingOnly) provider.acceptingNewPatients else true
                }
                .filter { provider ->
                    f2.providerType == ProviderType.ALL || provider.providerType == f2.providerType.name
                }
                .filter { provider ->
                    ageGroup.matches(provider.ageGroupsServed)
                }
                .mapNotNull { provider ->
                    val providerCovs = coveragesByProvider[provider.id].orEmpty()
                    val details = providerCovs.mapNotNull { cov ->
                        planMap[cov.planId]?.let { plan -> ProviderCoverageDetail(plan, cov) }
                    }

                    // Match carrier / specific plan / network tier
                    val matchingDetails = details.filter { detail ->
                        val carrierOk = f1.carrier.isNullOrBlank() ||
                            detail.plan.carrierName.equals(f1.carrier, ignoreCase = true)
                        val planOk = f1.planId.isNullOrBlank() || detail.plan.id == f1.planId
                        val tierOk = f2.tier == NetworkTier.ALL || detail.coverage.acceptedTier == f2.tier.name
                        val preAuthOk = !f2.noPreAuthOnly ||
                            detail.coverage.preAuthStatus == PreAuthStatus.NONE_REQUIRED.name
                        carrierOk && planOk && tierOk && preAuthOk
                    }

                    val hasInsuranceFilter = !f1.planId.isNullOrBlank() ||
                        !f1.carrier.isNullOrBlank() ||
                        f2.tier != NetworkTier.ALL ||
                        f2.noPreAuthOnly

                    if (hasInsuranceFilter && matchingDetails.isEmpty()) {
                        return@mapNotNull null
                    }

                    val queryMatch = if (normalizedQuery.isEmpty()) {
                        true
                    } else {
                        provider.name.lowercase(Locale.US).contains(normalizedQuery) ||
                            provider.specialty.lowercase(Locale.US).contains(normalizedQuery) ||
                            provider.city.lowercase(Locale.US).contains(normalizedQuery) ||
                            provider.zipCode.lowercase(Locale.US).contains(normalizedQuery) ||
                            provider.ageGroupsServed.lowercase(Locale.US).contains(normalizedQuery) ||
                            provider.accessibilityFeatures.lowercase(Locale.US).contains(normalizedQuery) ||
                            details.any {
                                it.plan.carrierName.lowercase(Locale.US).contains(normalizedQuery) ||
                                    it.plan.planName.lowercase(Locale.US).contains(normalizedQuery) ||
                                    NetworkTier.fromKey(it.coverage.acceptedTier).displayName
                                        .lowercase(Locale.US).contains(normalizedQuery)
                            }
                    }

                    if (!queryMatch) return@mapNotNull null

                    val distanceMiles = calculateDistanceMiles(
                        f1.anchor.latitude,
                        f1.anchor.longitude,
                        provider.latitude,
                        provider.longitude
                    )

                    val primaryMatch = matchingDetails.firstOrNull() ?: details.firstOrNull()
                    ProviderSearchResult(
                        provider = provider,
                        distanceMiles = distanceMiles,
                        matchedCoverage = primaryMatch?.coverage,
                        matchedPlan = primaryMatch?.plan,
                        acceptedCoverages = details
                    )
                }
                .sortedBy { it.distanceMiles }
                .toList()
        }
    }

    companion object {
        fun todayDateKey(): String =
            SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

        fun calculateDistanceMiles(
            lat1: Double,
            lon1: Double,
            lat2: Double,
            lon2: Double
        ): Double {
            val results = FloatArray(1)
            Location.distanceBetween(lat1, lon1, lat2, lon2, results)
            return (results[0] / 1609.344).coerceAtLeast(0.1)
        }
    }
}

data class DailySyncOutcome(
    val updated: Boolean,
    val message: String
)

private data class QuadData(
    val providers: List<ProviderEntity>,
    val plans: List<InsurancePlanEntity>,
    val coverages: List<ProviderPlanCoverageEntity>,
    val packs: List<OfflineRegionPackEntity>
)

private data class FilterPart1(
    val anchor: LocationAnchor,
    val query: String,
    val planId: String?,
    val carrier: String?
)

private data class FilterPart2(
    val tier: NetworkTier,
    val providerType: ProviderType,
    val offlineMode: Boolean,
    val acceptingOnly: Boolean,
    val noPreAuthOnly: Boolean
)
