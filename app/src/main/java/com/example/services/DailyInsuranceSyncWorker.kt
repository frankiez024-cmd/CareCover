package com.example.services

import android.content.Context
import androidx.room.Room
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.example.data.CareCoverDatabase
import com.example.data.CareCoverRepository
import com.example.data.PreferencesRepository
import java.util.concurrent.TimeUnit

class DailyInsuranceSyncWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val prefs = PreferencesRepository(applicationContext)
        if (!prefs.isAutoDailyUpdateEnabledSnapshot() || prefs.isOfflineModeSnapshot()) {
            return Result.success()
        }

        val db = Room.databaseBuilder(
            applicationContext,
            CareCoverDatabase::class.java,
            "carecover_db"
        ).fallbackToDestructiveMigration(true).build()

        return try {
            val repo = CareCoverRepository(db.careCoverDao(), prefs)
            repo.ensureSeeded()
            repo.checkAndApplyDailyUpdateIfDue(force = false, offlineMode = false)
            Result.success()
        } catch (_: Exception) {
            Result.retry()
        } finally {
            db.close()
        }
    }

    companion object {
        private const val UNIQUE_WORK_NAME = "carecover_daily_insurance_sync"

        fun schedule(context: Context) {
            val request = PeriodicWorkRequestBuilder<DailyInsuranceSyncWorker>(24, TimeUnit.HOURS)
                .build()
            WorkManager.getInstance(context.applicationContext).enqueueUniquePeriodicWork(
                UNIQUE_WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                request
            )
        }
    }
}
