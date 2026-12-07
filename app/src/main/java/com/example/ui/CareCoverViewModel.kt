package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.data.AgeGroupFilter
import com.example.data.AppointmentRequestEntity
import com.example.data.CareCoverDatabase
import com.example.data.CareCoverRepository
import com.example.data.InsuranceChangeLogEntity
import com.example.data.InsurancePlanEntity
import com.example.data.LocationAnchor
import com.example.data.LocationSource
import com.example.data.NetworkTier
import com.example.data.OfflineRegionPackEntity
import com.example.data.PreAuthStatus
import com.example.data.PreferencesRepository
import com.example.data.ProviderSearchResult
import com.example.data.ProviderType
import com.example.data.UserPreferences
import com.example.services.DailyInsuranceSyncWorker
import com.example.services.LocationService
import com.example.services.VoiceAction
import com.example.services.VoiceCommandParser
import com.example.services.VoiceNavigationManager
import com.example.services.VoiceUiState
import com.example.ui.theme.TextScaleMode
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Locale

data class SearchFiltersState(
    val providerQuery: String = "",
    val planSearchQuery: String = "",
    val locationInputText: String = "Mountain View, CA (94043)",
    val selectedProviderType: ProviderType = ProviderType.ALL,
    val selectedAgeGroup: AgeGroupFilter = AgeGroupFilter.ALL,
    val acceptingNewPatientsOnly: Boolean = false,
    val noPreAuthOnly: Boolean = false,
    val locationStatusMessage: String? = null,
    val isLocating: Boolean = false,
    val syncStatusBanner: String? = null,
    val isSyncing: Boolean = false
)

data class CareCoverMainUiState(
    val preferences: UserPreferences = UserPreferences(),
    val filters: SearchFiltersState = SearchFiltersState(),
    val locationAnchor: LocationAnchor = LocationAnchor(
        label = "Mountain View, CA (94043)",
        latitude = 37.4220,
        longitude = -122.0841,
        source = LocationSource.DEFAULT_FALLBACK
    ),
    val allPlans: List<InsurancePlanEntity> = emptyList(),
    val filteredPlans: List<InsurancePlanEntity> = emptyList(),
    val carriers: List<String> = emptyList(),
    val rankedProviders: List<ProviderSearchResult> = emptyList(),
    val offlinePacks: List<OfflineRegionPackEntity> = emptyList(),
    val changeLogs: List<InsuranceChangeLogEntity> = emptyList(),
    val appointmentRequests: List<AppointmentRequestEntity> = emptyList(),
    val voiceState: VoiceUiState = VoiceUiState(),
    val selectedProviderId: String? = null
)

class CareCoverViewModel(application: Application) : AndroidViewModel(application) {

    private val database: CareCoverDatabase = Room.databaseBuilder(
        application,
        CareCoverDatabase::class.java,
        "carecover_db"
    ).fallbackToDestructiveMigration(true).build()

    private val preferencesRepo = PreferencesRepository(application)
    private val repository = CareCoverRepository(database.careCoverDao(), preferencesRepo)
    private val locationService = LocationService(application)
    val voiceManager = VoiceNavigationManager(application)

    private val _filters = MutableStateFlow(SearchFiltersState())
    private val _locationAnchor = MutableStateFlow(
        LocationAnchor(
            label = "Mountain View, CA (94043)",
            latitude = 37.4220,
            longitude = -122.0841,
            source = LocationSource.DEFAULT_FALLBACK
        )
    )
    private val _selectedProviderId = MutableStateFlow<String?>(null)
    private val _navigationEvents = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val navigationEvents: SharedFlow<String> = _navigationEvents.asSharedFlow()

    private val prefsFlow = preferencesRepo.preferences
        .stateIn(viewModelScope, SharingStarted.Eagerly, UserPreferences())

    private val rankedProvidersFlow = repository.observeRankedProviders(
        anchorFlow = _locationAnchor,
        queryFlow = _filters.map { it.providerQuery },
        selectedPlanIdFlow = prefsFlow.map { it.selectedPlanId },
        selectedCarrierFlow = prefsFlow.map { it.selectedCarrier },
        selectedTierFlow = prefsFlow.map { it.selectedTier },
        selectedProviderTypeFlow = _filters.map { it.selectedProviderType },
        offlineModeFlow = prefsFlow.map { it.offlineMode },
        acceptingOnlyFlow = _filters.map { it.acceptingNewPatientsOnly },
        noPreAuthOnlyFlow = _filters.map { it.noPreAuthOnly },
        ageGroupFilterFlow = _filters.map { it.selectedAgeGroup }
    )

    private val baseDataFlow = combine(
        prefsFlow,
        _filters,
        _locationAnchor,
        repository.allPlans,
        rankedProvidersFlow
    ) { prefs, filters, anchor, plans, providers ->
        BaseCombined(prefs, filters, anchor, plans, providers)
    }

    val uiState: StateFlow<CareCoverMainUiState> = combine(
        baseDataFlow,
        combine(
            repository.offlinePacks,
            repository.changeLogs,
            repository.appointmentRequests
        ) { packs, logs, appts -> Triple(packs, logs, appts) },
        voiceManager.state,
        _selectedProviderId
    ) { base, (packs, logs, appts), voice, selectedId ->
        val planQuery = base.filters.planSearchQuery.trim().lowercase(Locale.US)
        val filteredPlans = if (planQuery.isEmpty()) {
            base.plans
        } else {
            base.plans.filter { plan ->
                plan.carrierName.lowercase(Locale.US).contains(planQuery) ||
                    plan.planName.lowercase(Locale.US).contains(planQuery) ||
                    plan.planCode.lowercase(Locale.US).contains(planQuery) ||
                    plan.planType.lowercase(Locale.US).contains(planQuery) ||
                    plan.metalLevel.lowercase(Locale.US).contains(planQuery) ||
                    plan.networkTierLabel.lowercase(Locale.US).contains(planQuery) ||
                    plan.ageGroupEligibility.lowercase(Locale.US).contains(planQuery)
            }
        }
        val carriers = base.plans.map { it.carrierName }.distinct().sorted()

        CareCoverMainUiState(
            preferences = base.prefs,
            filters = base.filters,
            locationAnchor = base.anchor,
            allPlans = base.plans,
            filteredPlans = filteredPlans,
            carriers = carriers,
            rankedProviders = base.providers,
            offlinePacks = packs,
            changeLogs = logs,
            appointmentRequests = appts,
            voiceState = voice,
            selectedProviderId = selectedId
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), CareCoverMainUiState())

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            val prefs = preferencesRepo.preferences
            val offline = preferencesRepo.isOfflineModeSnapshot()
            val autoDaily = preferencesRepo.isAutoDailyUpdateEnabledSnapshot()
            if (autoDaily) {
                val outcome = repository.checkAndApplyDailyUpdateIfDue(force = false, offlineMode = offline)
                if (outcome.updated) {
                    _filters.value = _filters.value.copy(syncStatusBanner = outcome.message)
                }
            }
        }
        DailyInsuranceSyncWorker.schedule(application)
    }

    fun updateProviderQuery(query: String) {
        _filters.value = _filters.value.copy(providerQuery = query)
    }

    fun updatePlanSearchQuery(query: String) {
        _filters.value = _filters.value.copy(planSearchQuery = query)
    }

    fun updateLocationInputText(text: String) {
        _filters.value = _filters.value.copy(locationInputText = text)
    }

    fun selectProviderType(type: ProviderType) {
        _filters.value = _filters.value.copy(selectedProviderType = type)
        announceIfEnabled("Filtered to ${type.displayName}")
    }

    fun selectAgeGroup(ageGroup: AgeGroupFilter) {
        _filters.value = _filters.value.copy(selectedAgeGroup = ageGroup)
        announceIfEnabled("Showing care for ${ageGroup.displayName}")
    }

    fun toggleAcceptingNewPatientsOnly() {
        val next = !_filters.value.acceptingNewPatientsOnly
        _filters.value = _filters.value.copy(acceptingNewPatientsOnly = next)
    }

    fun toggleNoPreAuthOnly() {
        val next = !_filters.value.noPreAuthOnly
        _filters.value = _filters.value.copy(noPreAuthOnly = next)
        announceIfEnabled(
            if (next) "Showing providers requiring no pre-authorization"
            else "Showing all pre-authorization statuses"
        )
    }

    fun selectCarrier(carrier: String?) {
        viewModelScope.launch {
            preferencesRepo.setSelectedCarrier(carrier)
            announceIfEnabled(
                if (carrier == null) "Showing all insurance carriers"
                else "Selected carrier $carrier"
            )
        }
    }

    fun selectPlan(plan: InsurancePlanEntity?) {
        viewModelScope.launch {
            if (plan == null) {
                preferencesRepo.setSelectedPlan(null, null)
                announceIfEnabled("Cleared insurance plan filter")
            } else {
                preferencesRepo.setSelectedPlan(plan.id, plan.carrierName)
                announceIfEnabled("Selected ${plan.planName}, ${plan.networkTierLabel}")
            }
        }
    }

    fun selectNetworkTier(tier: NetworkTier) {
        viewModelScope.launch {
            preferencesRepo.setSelectedTier(tier)
            announceIfEnabled("Network tier set to ${tier.displayName}")
        }
    }

    fun clearAllFilters() {
        viewModelScope.launch {
            _filters.value = _filters.value.copy(
                providerQuery = "",
                selectedProviderType = ProviderType.ALL,
                selectedAgeGroup = AgeGroupFilter.ALL,
                acceptingNewPatientsOnly = false,
                noPreAuthOnly = false
            )
            preferencesRepo.setSelectedPlan(null, null)
            preferencesRepo.setSelectedTier(NetworkTier.ALL)
            announceIfEnabled("Cleared all insurance and provider filters")
        }
    }

    fun detectCurrentLocation() {
        viewModelScope.launch {
            _filters.value = _filters.value.copy(
                isLocating = true,
                locationStatusMessage = "Detecting your current location…"
            )
            val anchor = locationService.fetchCurrentLocation()
            if (anchor != null) {
                _locationAnchor.value = anchor
                _filters.value = _filters.value.copy(
                    isLocating = false,
                    locationInputText = anchor.label,
                    locationStatusMessage = "Ranked by distance from ${anchor.label}"
                )
                announceIfEnabled("Location updated to ${anchor.label}. Providers ranked by proximity.")
            } else {
                _filters.value = _filters.value.copy(
                    isLocating = false,
                    locationStatusMessage = "GPS unavailable; enter a city or ZIP code below."
                )
            }
        }
    }

    fun applyManualLocation(input: String = _filters.value.locationInputText) {
        viewModelScope.launch {
            val trimmed = input.trim()
            if (trimmed.isEmpty()) return@launch
            _filters.value = _filters.value.copy(isLocating = true, locationStatusMessage = null)
            val resolved = locationService.resolveManualLocation(
                query = trimmed,
                offlineMode = uiState.value.preferences.offlineMode
            )
            if (resolved != null) {
                _locationAnchor.value = resolved
                _filters.value = _filters.value.copy(
                    isLocating = false,
                    locationInputText = resolved.label,
                    locationStatusMessage = "Showing nearest providers to ${resolved.label}"
                )
                announceIfEnabled("Location set to ${resolved.label}")
            } else {
                _filters.value = _filters.value.copy(
                    isLocating = false,
                    locationStatusMessage = "Location \"$trimmed\" not found in offline map. Try Mountain View, Palo Alto, New York, Chicago, Austin, Seattle, or turn off Offline Mode."
                )
            }
        }
    }

    fun selectQuickLocationAnchor(anchor: LocationAnchor) {
        _locationAnchor.value = anchor
        _filters.value = _filters.value.copy(
            locationInputText = anchor.label,
            locationStatusMessage = "Showing nearest providers to ${anchor.label}"
        )
        announceIfEnabled("Location set to ${anchor.label}")
    }

    fun setTextScaleMode(mode: TextScaleMode) {
        viewModelScope.launch {
            preferencesRepo.setTextScaleMode(mode)
            announceIfEnabled("Text size changed to ${mode.label}")
        }
    }

    fun setHighContrast(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepo.setHighContrast(enabled)
            announceIfEnabled(if (enabled) "High contrast mode enabled" else "High contrast mode off")
        }
    }

    fun setOfflineMode(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepo.setOfflineMode(enabled)
            announceIfEnabled(
                if (enabled) "Offline search mode enabled. Searching cached local directory."
                else "Online mode enabled."
            )
        }
    }

    fun setVoiceReadAloud(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepo.setVoiceReadAloud(enabled)
            if (enabled) {
                voiceManager.speak("Voice guidance enabled.")
            } else {
                voiceManager.stopSpeaking()
            }
        }
    }

    fun setAutoDailyUpdate(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepo.setAutoDailyUpdate(enabled)
        }
    }

    fun toggleOfflinePack(pack: OfflineRegionPackEntity) {
        viewModelScope.launch {
            repository.toggleOfflinePack(pack)
            val action = if (!pack.isDownloaded) "Downloaded" else "Removed"
            announceIfEnabled("$action offline pack for ${pack.regionName}")
        }
    }

    fun triggerDailyInsuranceSync() {
        viewModelScope.launch {
            _filters.value = _filters.value.copy(isSyncing = true)
            val outcome = repository.checkAndApplyDailyUpdateIfDue(force = true, offlineMode = false)
            _filters.value = _filters.value.copy(
                isSyncing = false,
                syncStatusBanner = outcome.message
            )
            announceIfEnabled(outcome.message)
        }
    }

    fun dismissSyncBanner() {
        _filters.value = _filters.value.copy(syncStatusBanner = null)
    }

    fun selectProviderForDetail(providerId: String?) {
        _selectedProviderId.value = providerId
    }

    fun submitNewPatientAppointment(
        result: ProviderSearchResult,
        ageGroup: String,
        visitType: String,
        preferredWindow: String,
        patientNotes: String
    ): AppointmentRequestEntity {
        val now = System.currentTimeMillis()
        val planLabel = result.matchedPlan?.let {
            "${it.carrierName} — ${it.planName}"
        } ?: "Self-Verify Insurance at Check-In"
        val request = AppointmentRequestEntity(
            id = "appt_${result.provider.id}_$now",
            providerId = result.provider.id,
            providerName = result.provider.name,
            planName = planLabel,
            ageGroup = ageGroup,
            visitType = visitType,
            preferredWindow = preferredWindow,
            patientNotes = patientNotes.trim(),
            statusLabel = "Request Saved • Call or Open Portal to Confirm Slot",
            createdAtMs = now
        )
        viewModelScope.launch {
            repository.saveAppointmentRequest(request)
            announceIfEnabled("Saved new patient appointment request for ${result.provider.name}. You can call ${result.provider.phone}, open the booking link, or add a reminder to your calendar.")
        }
        return request
    }

    fun cancelAppointmentRequest(requestId: String) {
        viewModelScope.launch {
            repository.cancelAppointmentRequest(requestId)
            announceIfEnabled("Removed saved appointment request")
        }
    }

    fun startVoiceCommandListening() {
        voiceManager.startListening { spoken ->
            executeVoiceCommand(spoken)
        }
    }

    fun stopVoiceListening() {
        voiceManager.stopListening()
    }

    fun executeVoiceCommand(spokenText: String) {
        val actions = VoiceCommandParser.parse(spokenText)
        if (actions.isEmpty()) return

        actions.forEach { action ->
            when (action) {
                is VoiceAction.Navigate -> _navigationEvents.tryEmit(action.route)
                is VoiceAction.SetTextScale -> setTextScaleMode(action.mode)
                is VoiceAction.SetHighContrast -> setHighContrast(action.enabled)
                is VoiceAction.SetOfflineMode -> setOfflineMode(action.enabled)
                is VoiceAction.FilterCarrier -> {
                    selectCarrier(action.carrierName)
                    _navigationEvents.tryEmit("providers")
                }
                is VoiceAction.FilterTier -> {
                    selectNetworkTier(action.tier)
                    _navigationEvents.tryEmit("providers")
                }
                is VoiceAction.FilterProviderType -> {
                    selectProviderType(action.type)
                    _navigationEvents.tryEmit("providers")
                }
                is VoiceAction.FilterAgeGroup -> {
                    selectAgeGroup(action.ageGroup)
                    _navigationEvents.tryEmit("providers")
                }
                is VoiceAction.SearchLocation -> {
                    applyManualLocation(action.locationQuery)
                    _navigationEvents.tryEmit("providers")
                }
                is VoiceAction.SearchQuery -> updateProviderQuery(action.query)
                is VoiceAction.FilterNoPreAuthOnly -> {
                    _filters.value = _filters.value.copy(noPreAuthOnly = action.enabled)
                    _navigationEvents.tryEmit("providers")
                    announceIfEnabled("Filtering to providers with no pre-authorization required")
                }
                VoiceAction.UseCurrentLocation -> detectCurrentLocation()
                VoiceAction.ReadTopResults -> readTopProvidersAloud()
                VoiceAction.StopSpeaking -> voiceManager.stopSpeaking()
                VoiceAction.ClearAllFilters -> clearAllFilters()
                VoiceAction.SyncDailyUpdates -> triggerDailyInsuranceSync()
            }
        }
    }

    fun readTopProvidersAloud() {
        val results = uiState.value.rankedProviders.take(3)
        if (results.isEmpty()) {
            voiceManager.speak("No matching healthcare providers found for your current filters.")
            return
        }
        val summary = buildString {
            append("Found ${uiState.value.rankedProviders.size} providers near ${uiState.value.locationAnchor.label}. ")
            results.forEachIndexed { idx, item ->
                val tierLabel = item.matchedCoverage?.let {
                    NetworkTier.fromKey(it.acceptedTier).badgeLabel
                } ?: "In-Network"
                val preAuthLabel = item.matchedCoverage?.let {
                    PreAuthStatus.fromKey(it.preAuthStatus).badgeLabel
                } ?: ""
                val dist = String.format(Locale.US, "%.1f", item.distanceMiles)
                append("Number ${idx + 1}: ${item.provider.name}, $dist miles away, ${item.provider.specialty}, serves ${item.provider.ageGroupsServed}, $tierLabel, $preAuthLabel. ")
            }
        }
        voiceManager.speak(summary)
    }

    fun readProviderDetailAloud(item: ProviderSearchResult) {
        val p = item.provider
        val dist = String.format(Locale.US, "%.1f", item.distanceMiles)
        val tierInfo = item.matchedCoverage?.let {
            val tier = NetworkTier.fromKey(it.acceptedTier).badgeLabel
            val preAuth = PreAuthStatus.fromKey(it.preAuthStatus).badgeLabel
            "Accepts ${item.matchedPlan?.planName ?: "your plan"} at $tier, estimated copay ${it.copayEstimate}. Pre-authorization: $preAuth. ${it.preAuthNotes}"
        } ?: "Accepts ${item.acceptedCoverages.size} insurance plans."
        val text = "${p.name}. Serves ${p.ageGroupsServed}. $dist miles away at ${p.address}, ${p.city}. Phone ${p.phone}. Hours: ${p.hours}. $tierInfo Accessibility: ${p.accessibilityFeatures}."
        voiceManager.speak(text)
    }

    private fun announceIfEnabled(message: String) {
        if (uiState.value.preferences.voiceReadAloudEnabled) {
            voiceManager.speak(message)
        }
    }

    override fun onCleared() {
        super.onCleared()
        voiceManager.release()
        database.close()
    }
}

private data class BaseCombined(
    val prefs: UserPreferences,
    val filters: SearchFiltersState,
    val anchor: LocationAnchor,
    val plans: List<InsurancePlanEntity>,
    val providers: List<ProviderSearchResult>
)
