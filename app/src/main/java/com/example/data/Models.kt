package com.example.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.net.URLEncoder

enum class ProviderType(val displayName: String, val shortLabel: String) {
    ALL("All Provider Types", "All"),
    PRIMARY_CARE("Primary Care", "Primary Care"),
    URGENT_CARE("Urgent Care", "Urgent Care"),
    HOSPITAL("Hospital & ER", "Hospital"),
    SPECIALIST("Specialist", "Specialist"),
    DENTAL("Dental", "Dental"),
    VISION("Vision & Eye Care", "Vision"),
    MENTAL_HEALTH("Mental Health", "Mental Health"),
    PHARMACY("Pharmacy & Lab", "Pharmacy");

    companion object {
        fun fromKey(key: String): ProviderType =
            entries.firstOrNull { it.name == key } ?: PRIMARY_CARE
    }
}

enum class AgeGroupFilter(val displayName: String, val shortLabel: String) {
    ALL("All Ages", "All Ages"),
    CHILDREN("Children & Youth", "Children"),
    ADULTS("Adults", "Adults"),
    SENIORS("Seniors (65+)", "Seniors");

    fun matches(ageGroupsText: String): Boolean = when (this) {
        ALL -> true
        CHILDREN -> ageGroupsText.contains("Children", ignoreCase = true) ||
            ageGroupsText.contains("Pediatric", ignoreCase = true) ||
            ageGroupsText.contains("All Ages", ignoreCase = true)
        ADULTS -> ageGroupsText.contains("Adult", ignoreCase = true) ||
            ageGroupsText.contains("All Ages", ignoreCase = true)
        SENIORS -> ageGroupsText.contains("Senior", ignoreCase = true) ||
            ageGroupsText.contains("All Ages", ignoreCase = true)
    }
}

enum class NetworkTier(val displayName: String, val badgeLabel: String, val description: String) {
    ALL("All Accepted Tiers", "All Tiers", "Show providers accepting any in-network tier"),
    TIER_1_PREFERRED("Tier 1 • Preferred", "Tier 1 Preferred", "Lowest copays and highest network savings"),
    TIER_2_STANDARD("Tier 2 • Standard", "Tier 2 Standard", "Standard in-network coverage and cost-sharing"),
    PPO_IN_NETWORK("PPO In-Network", "PPO Network", "Flexible access with no primary care referral"),
    HMO_IN_NETWORK("HMO In-Network", "HMO Network", "Coordinated care through your primary doctor"),
    EPO_IN_NETWORK("EPO In-Network", "EPO Network", "Exclusive network without out-of-network coverage"),
    MEDICARE_ADVANTAGE("Medicare / Advantage", "Medicare", "Part A/B & Medicare Advantage contracted"),
    MEDICAID_MANAGED("Medicaid Managed", "Medicaid", "State Medicaid & managed care accepted");

    companion object {
        fun fromKey(key: String): NetworkTier =
            entries.firstOrNull { it.name == key } ?: TIER_2_STANDARD
    }
}

enum class InsuranceChangeType(val label: String) {
    TIER_UPGRADED("Tier Upgraded"),
    NEWLY_ACCEPTED("Newly In-Network"),
    COPAY_UPDATED("Copay Updated"),
    REFERRAL_UPDATED("Referral Rule Updated"),
    NETWORK_ALERT("Network Notice")
}

enum class PreAuthStatus(val badgeLabel: String, val detailLabel: String) {
    NONE_REQUIRED(
        badgeLabel = "No Pre-Auth Needed",
        detailLabel = "No prior authorization needed for office visits"
    ),
    CONDITIONAL_PROCEDURES(
        badgeLabel = "Pre-Auth for Procedures",
        detailLabel = "Office visits covered; imaging or surgery requires prior authorization"
    ),
    REQUIRED_BEFORE_VISIT(
        badgeLabel = "Pre-Auth Required",
        detailLabel = "Insurer prior authorization required before scheduling visit"
    );

    companion object {
        fun fromKey(key: String): PreAuthStatus =
            entries.firstOrNull { it.name == key } ?: NONE_REQUIRED
    }
}

@Entity(tableName = "insurance_plans")
data class InsurancePlanEntity(
    @PrimaryKey val id: String,
    val carrierName: String,
    val planName: String,
    val planCode: String,
    val planType: String,
    val metalLevel: String,
    val networkTier: String,
    val networkTierLabel: String,
    val typicalPrimaryCopay: String,
    val typicalUrgentCopay: String,
    val deductibleSummary: String,
    val memberSupportPhone: String,
    val ageGroupEligibility: String = "Children, Adults & Seniors",
    val notes: String
)

@Entity(tableName = "providers")
data class ProviderEntity(
    @PrimaryKey val id: String,
    val name: String,
    val providerType: String,
    val specialty: String,
    val address: String,
    val city: String,
    val state: String,
    val zipCode: String,
    val latitude: Double,
    val longitude: Double,
    val phone: String,
    val hours: String,
    val acceptingNewPatients: Boolean,
    val accessibilityFeatures: String,
    val languages: String,
    val rating: Double,
    val regionPackId: String,
    val ageGroupsServed: String = "Children, Adults & Seniors",
    val bookingUrl: String = ""
) {
    fun resolvedBookingUrl(): String {
        if (bookingUrl.isNotBlank()) return bookingUrl
        val q = URLEncoder.encode("$name $city $state new patient appointment", "UTF-8")
        return "https://www.google.com/search?q=$q"
    }
}

@Entity(
    tableName = "provider_plan_coverage",
    primaryKeys = ["providerId", "planId"],
    indices = [Index("providerId"), Index("planId")]
)
data class ProviderPlanCoverageEntity(
    val providerId: String,
    val planId: String,
    val acceptedTier: String,
    val copayEstimate: String,
    val referralRequired: Boolean,
    val preAuthStatus: String,
    val preAuthNotes: String,
    val verifiedDate: String,
    val notes: String
)

@Entity(tableName = "offline_region_packs")
data class OfflineRegionPackEntity(
    @PrimaryKey val id: String,
    val regionName: String,
    val zipPrefixes: String,
    val centerLat: Double,
    val centerLng: Double,
    val providerCount: Int,
    val planCount: Int,
    val sizeLabel: String,
    val isDownloaded: Boolean,
    val lastSyncedLabel: String
)

@Entity(tableName = "insurance_change_logs")
data class InsuranceChangeLogEntity(
    @PrimaryKey val id: String,
    val dateLabel: String,
    val carrierName: String,
    val planName: String,
    val providerName: String,
    val changeType: String,
    val summary: String,
    val timestampMs: Long
)

@Entity(tableName = "appointment_requests")
data class AppointmentRequestEntity(
    @PrimaryKey val id: String,
    val providerId: String,
    val providerName: String,
    val planName: String,
    val ageGroup: String,
    val visitType: String,
    val preferredWindow: String,
    val patientNotes: String,
    val statusLabel: String,
    val createdAtMs: Long
)

data class ProviderCoverageDetail(
    val plan: InsurancePlanEntity,
    val coverage: ProviderPlanCoverageEntity
)

data class ProviderSearchResult(
    val provider: ProviderEntity,
    val distanceMiles: Double,
    val matchedCoverage: ProviderPlanCoverageEntity?,
    val matchedPlan: InsurancePlanEntity?,
    val acceptedCoverages: List<ProviderCoverageDetail>
)

data class LocationAnchor(
    val label: String,
    val latitude: Double,
    val longitude: Double,
    val source: LocationSource
)

enum class LocationSource(val label: String) {
    GPS("Current GPS"),
    MANUAL_CITY_OR_ZIP("Manual Location"),
    DEFAULT_FALLBACK("Default Area")
}
