package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CareCoverDao {
    @Query("SELECT * FROM insurance_plans ORDER BY carrierName ASC, planName ASC")
    fun observeAllPlans(): Flow<List<InsurancePlanEntity>>

    @Query("SELECT * FROM providers")
    fun observeAllProviders(): Flow<List<ProviderEntity>>

    @Query("SELECT * FROM provider_plan_coverage")
    fun observeAllCoverages(): Flow<List<ProviderPlanCoverageEntity>>

    @Query("SELECT * FROM offline_region_packs ORDER BY isDownloaded DESC, regionName ASC")
    fun observeOfflinePacks(): Flow<List<OfflineRegionPackEntity>>

    @Query("SELECT * FROM insurance_change_logs ORDER BY timestampMs DESC")
    fun observeChangeLogs(): Flow<List<InsuranceChangeLogEntity>>

    @Query("SELECT COUNT(*) FROM insurance_plans")
    suspend fun getPlanCount(): Int

    @Query("SELECT COUNT(*) FROM providers")
    suspend fun getProviderCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlans(plans: List<InsurancePlanEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProviders(providers: List<ProviderEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCoverages(coverages: List<ProviderPlanCoverageEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOfflinePacks(packs: List<OfflineRegionPackEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChangeLogs(logs: List<InsuranceChangeLogEntity>)

    @Query("UPDATE offline_region_packs SET isDownloaded = :downloaded, lastSyncedLabel = :syncedLabel WHERE id = :packId")
    suspend fun updatePackDownloadState(packId: String, downloaded: Boolean, syncedLabel: String)

    @Query("UPDATE offline_region_packs SET lastSyncedLabel = :syncedLabel WHERE isDownloaded = 1")
    suspend fun markDownloadedPacksSynced(syncedLabel: String)

    @Query("SELECT * FROM appointment_requests ORDER BY createdAtMs DESC")
    fun observeAppointmentRequests(): Flow<List<AppointmentRequestEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppointmentRequest(request: AppointmentRequestEntity)

    @Query("DELETE FROM appointment_requests WHERE id = :requestId")
    suspend fun deleteAppointmentRequest(requestId: String)
}
