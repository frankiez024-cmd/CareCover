package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.ui.theme.TextScaleMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "carecover_prefs")

data class UserPreferences(
    val textScaleMode: TextScaleMode = TextScaleMode.LARGE,
    val highContrast: Boolean = false,
    val offlineMode: Boolean = false,
    val voiceReadAloudEnabled: Boolean = true,
    val autoDailyUpdateEnabled: Boolean = true,
    val selectedPlanId: String? = null,
    val selectedCarrier: String? = null,
    val selectedTier: NetworkTier = NetworkTier.ALL,
    val lastDailySyncDate: String = "",
    val lastDailySyncEpochMs: Long = 0L
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val TEXT_SCALE_MODE = stringPreferencesKey("text_scale_mode")
        val HIGH_CONTRAST = booleanPreferencesKey("high_contrast")
        val OFFLINE_MODE = booleanPreferencesKey("offline_mode")
        val VOICE_READ_ALOUD = booleanPreferencesKey("voice_read_aloud")
        val AUTO_DAILY_UPDATE = booleanPreferencesKey("auto_daily_update")
        val SELECTED_PLAN_ID = stringPreferencesKey("selected_plan_id")
        val SELECTED_CARRIER = stringPreferencesKey("selected_carrier")
        val SELECTED_TIER = stringPreferencesKey("selected_tier")
        val LAST_SYNC_DATE = stringPreferencesKey("last_sync_date")
        val LAST_SYNC_EPOCH = longPreferencesKey("last_sync_epoch")
    }

    val preferences: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val scaleName = prefs[Keys.TEXT_SCALE_MODE] ?: TextScaleMode.LARGE.name
        val scaleMode = TextScaleMode.entries.firstOrNull { it.name == scaleName } ?: TextScaleMode.LARGE
        val tierName = prefs[Keys.SELECTED_TIER] ?: NetworkTier.ALL.name
        val tier = NetworkTier.entries.firstOrNull { it.name == tierName } ?: NetworkTier.ALL

        UserPreferences(
            textScaleMode = scaleMode,
            highContrast = prefs[Keys.HIGH_CONTRAST] ?: false,
            offlineMode = prefs[Keys.OFFLINE_MODE] ?: false,
            voiceReadAloudEnabled = prefs[Keys.VOICE_READ_ALOUD] ?: true,
            autoDailyUpdateEnabled = prefs[Keys.AUTO_DAILY_UPDATE] ?: true,
            selectedPlanId = prefs[Keys.SELECTED_PLAN_ID]?.takeIf { it.isNotBlank() },
            selectedCarrier = prefs[Keys.SELECTED_CARRIER]?.takeIf { it.isNotBlank() },
            selectedTier = tier,
            lastDailySyncDate = prefs[Keys.LAST_SYNC_DATE] ?: "",
            lastDailySyncEpochMs = prefs[Keys.LAST_SYNC_EPOCH] ?: 0L
        )
    }

    suspend fun setTextScaleMode(mode: TextScaleMode) {
        context.dataStore.edit { it[Keys.TEXT_SCALE_MODE] = mode.name }
    }

    suspend fun setHighContrast(enabled: Boolean) {
        context.dataStore.edit { it[Keys.HIGH_CONTRAST] = enabled }
    }

    suspend fun setOfflineMode(enabled: Boolean) {
        context.dataStore.edit { it[Keys.OFFLINE_MODE] = enabled }
    }

    suspend fun setVoiceReadAloud(enabled: Boolean) {
        context.dataStore.edit { it[Keys.VOICE_READ_ALOUD] = enabled }
    }

    suspend fun setAutoDailyUpdate(enabled: Boolean) {
        context.dataStore.edit { it[Keys.AUTO_DAILY_UPDATE] = enabled }
    }

    suspend fun setSelectedPlan(planId: String?, carrierName: String?) {
        context.dataStore.edit {
            it[Keys.SELECTED_PLAN_ID] = planId.orEmpty()
            it[Keys.SELECTED_CARRIER] = carrierName.orEmpty()
        }
    }

    suspend fun setSelectedCarrier(carrierName: String?) {
        context.dataStore.edit {
            it[Keys.SELECTED_CARRIER] = carrierName.orEmpty()
            if (carrierName.isNullOrBlank()) {
                it[Keys.SELECTED_PLAN_ID] = ""
            }
        }
    }

    suspend fun setSelectedTier(tier: NetworkTier) {
        context.dataStore.edit { it[Keys.SELECTED_TIER] = tier.name }
    }

    suspend fun setLastDailySyncDate(dateKey: String, epochMs: Long) {
        context.dataStore.edit {
            it[Keys.LAST_SYNC_DATE] = dateKey
            it[Keys.LAST_SYNC_EPOCH] = epochMs
        }
    }

    suspend fun getLastSyncDateSnapshot(): String =
        context.dataStore.data.first()[Keys.LAST_SYNC_DATE] ?: ""

    suspend fun isAutoDailyUpdateEnabledSnapshot(): Boolean =
        context.dataStore.data.first()[Keys.AUTO_DAILY_UPDATE] ?: true

    suspend fun isOfflineModeSnapshot(): Boolean =
        context.dataStore.data.first()[Keys.OFFLINE_MODE] ?: false
}
