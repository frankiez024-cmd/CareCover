package com.example.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        InsurancePlanEntity::class,
        ProviderEntity::class,
        ProviderPlanCoverageEntity::class,
        OfflineRegionPackEntity::class,
        InsuranceChangeLogEntity::class,
        AppointmentRequestEntity::class
    ],
    version = 5,
    exportSchema = false
)
abstract class CareCoverDatabase : RoomDatabase() {
    abstract fun careCoverDao(): CareCoverDao
}
