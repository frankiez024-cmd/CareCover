package com.example.services

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import com.example.data.AgeGroupFilter
import com.example.data.NetworkTier
import com.example.data.ProviderType
import com.example.ui.theme.TextScaleMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

sealed interface VoiceAction {
    data class Navigate(val route: String) : VoiceAction
    data class SetTextScale(val mode: TextScaleMode) : VoiceAction
    data class SetHighContrast(val enabled: Boolean) : VoiceAction
    data class SetOfflineMode(val enabled: Boolean) : VoiceAction
    data class FilterCarrier(val carrierName: String) : VoiceAction
    data class FilterTier(val tier: NetworkTier) : VoiceAction
    data class FilterProviderType(val type: ProviderType) : VoiceAction
    data class FilterAgeGroup(val ageGroup: AgeGroupFilter) : VoiceAction
    data class SearchLocation(val locationQuery: String) : VoiceAction
    data class SearchQuery(val query: String) : VoiceAction
    data class FilterNoPreAuthOnly(val enabled: Boolean) : VoiceAction
    data object UseCurrentLocation : VoiceAction
    data object ReadTopResults : VoiceAction
    data object StopSpeaking : VoiceAction
    data object ClearAllFilters : VoiceAction
    data object SyncDailyUpdates : VoiceAction
}

data class VoiceUiState(
    val isListening: Boolean = false,
    val isSpeaking: Boolean = false,
    val lastHeardText: String = "",
    val statusMessage: String = "Tap the mic or choose a quick voice command",
    val speechRecognitionAvailable: Boolean = false
)

class VoiceNavigationManager(private val context: Context) {

    private val _state = MutableStateFlow(
        VoiceUiState(
            speechRecognitionAvailable = SpeechRecognizer.isRecognitionAvailable(context)
        )
    )
    val state: StateFlow<VoiceUiState> = _state.asStateFlow()

    private var tts: TextToSpeech? = null
    private var ttsReady: Boolean = false
    private var speechRecognizer: SpeechRecognizer? = null
    private var onCommandRecognized: ((String) -> Unit)? = null

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val res = tts?.setLanguage(Locale.US)
                ttsReady = res != TextToSpeech.LANG_MISSING_DATA &&
                    res != TextToSpeech.LANG_NOT_SUPPORTED
            }
        }
    }

    fun speak(text: String) {
        if (text.isBlank()) return
        if (ttsReady) {
            tts?.setSpeechRate(0.95f)
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "carecover_tts_${System.currentTimeMillis()}")
            _state.value = _state.value.copy(isSpeaking = true, statusMessage = text)
        } else {
            _state.value = _state.value.copy(statusMessage = text)
        }
    }

    fun stopSpeaking() {
        tts?.stop()
        _state.value = _state.value.copy(isSpeaking = false)
    }

    fun startListening(onResult: (String) -> Unit) {
        onCommandRecognized = onResult
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            _state.value = _state.value.copy(
                isListening = false,
                speechRecognitionAvailable = false,
                statusMessage = "On-device speech service unavailable; use quick voice command buttons below."
            )
            return
        }

        stopListening()
        val recognizer = SpeechRecognizer.createSpeechRecognizer(context)
        speechRecognizer = recognizer

        recognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                _state.value = _state.value.copy(
                    isListening = true,
                    statusMessage = "Listening… speak a plan, clinic, city, or command"
                )
            }

            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {
                _state.value = _state.value.copy(isListening = false)
            }

            override fun onError(error: Int) {
                val msg = when (error) {
                    SpeechRecognizer.ERROR_NO_MATCH -> "Didn't catch that. Try again or tap a command."
                    SpeechRecognizer.ERROR_AUDIO -> "Microphone audio error."
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Microphone permission needed."
                    else -> "Voice input paused ($error). Tap a command below or retry."
                }
                _state.value = _state.value.copy(isListening = false, statusMessage = msg)
            }

            override fun onResults(results: Bundle?) {
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                val spoken = matches?.firstOrNull().orEmpty().trim()
                _state.value = _state.value.copy(
                    isListening = false,
                    lastHeardText = spoken,
                    statusMessage = if (spoken.isNotBlank()) "Heard: \"$spoken\"" else "No speech detected."
                )
                if (spoken.isNotBlank()) {
                    onCommandRecognized?.invoke(spoken)
                }
            }

            override fun onPartialResults(partialResults: Bundle?) {
                val partial = partialResults
                    ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    ?.firstOrNull()
                    .orEmpty()
                if (partial.isNotBlank()) {
                    _state.value = _state.value.copy(lastHeardText = partial)
                }
            }

            override fun onEvent(eventType: Int, params: Bundle?) {}
        })

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.US.toLanguageTag())
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
        }
        recognizer.startListening(intent)
    }

    fun stopListening() {
        runCatching {
            speechRecognizer?.stopListening()
            speechRecognizer?.destroy()
        }
        speechRecognizer = null
        _state.value = _state.value.copy(isListening = false)
    }

    fun release() {
        stopListening()
        runCatching {
            tts?.stop()
            tts?.shutdown()
        }
        tts = null
    }
}

object VoiceCommandParser {
    fun parse(rawInput: String): List<VoiceAction> {
        val text = rawInput.trim().lowercase(Locale.US)
        if (text.isEmpty()) return emptyList()

        val actions = mutableListOf<VoiceAction>()

        // Navigation commands
        when {
            text.contains("go to plans") || text.contains("open plans") || text.contains("insurance plans") || text == "plans" ->
                actions += VoiceAction.Navigate("plans")
            text.contains("offline") && (text.contains("open") || text.contains("go") || text.contains("show") || text.contains("mode")) -> {
                if (text.contains("turn on") || text.contains("enable")) {
                    actions += VoiceAction.SetOfflineMode(true)
                } else if (text.contains("turn off") || text.contains("disable")) {
                    actions += VoiceAction.SetOfflineMode(false)
                } else {
                    actions += VoiceAction.Navigate("offline")
                }
            }
            text.contains("settings") || text.contains("accessibility") || text.contains("voice settings") ->
                actions += VoiceAction.Navigate("accessibility")
            text.contains("go home") || text.contains("open providers") || text.contains("find providers") || text == "home" ->
                actions += VoiceAction.Navigate("providers")
        }

        // Accessibility scale & contrast
        when {
            text.contains("extra large") || text.contains("biggest text") || text.contains("huge text") ->
                actions += VoiceAction.SetTextScale(TextScaleMode.EXTRA_LARGE)
            text.contains("large text") || text.contains("big text") ->
                actions += VoiceAction.SetTextScale(TextScaleMode.LARGE)
            text.contains("standard text") || text.contains("normal text") ->
                actions += VoiceAction.SetTextScale(TextScaleMode.STANDARD)
        }
        if (text.contains("high contrast")) {
            actions += VoiceAction.SetHighContrast(!text.contains("off") && !text.contains("disable"))
        }

        // Speech controls
        if (text.contains("stop speaking") || text.contains("be quiet") || text == "stop") {
            actions += VoiceAction.StopSpeaking
        } else if (text.contains("read results") || text.contains("read aloud") || text.contains("speak results")) {
            actions += VoiceAction.ReadTopResults
        }

        // Sync updates
        if (text.contains("update insurance") || text.contains("sync") || text.contains("daily update")) {
            actions += VoiceAction.SyncDailyUpdates
        }

        // Pre-authorization filter
        if (text.contains("no pre auth") || text.contains("no pre-auth") || text.contains("no prior auth") || text.contains("without pre auth")) {
            actions += VoiceAction.FilterNoPreAuthOnly(true)
        }

        // Clear filters
        if (text.contains("clear filter") || text.contains("reset filter") || text.contains("show all")) {
            actions += VoiceAction.ClearAllFilters
        }

        // Location triggers
        if (text.contains("current location") || text.contains("my location") || text.contains("near me") || text.contains("use gps")) {
            actions += VoiceAction.UseCurrentLocation
        } else {
            val locationMatch = Regex("(?:in|near|zip|city)\\s+([a-z0-9 ,]{3,30})").find(text)
            if (locationMatch != null && !text.contains("in network")) {
                val loc = locationMatch.groupValues[1].trim()
                if (loc.isNotBlank()) actions += VoiceAction.SearchLocation(loc)
            }
        }

        // Insurance carriers
        val carriers = listOf(
            "blue cross" to "Blue Cross Blue Shield",
            "blue shield" to "Blue Cross Blue Shield",
            "united" to "UnitedHealthcare",
            "uhc" to "UnitedHealthcare",
            "aetna" to "Aetna",
            "cigna" to "Cigna",
            "kaiser" to "Kaiser Permanente",
            "humana" to "Humana",
            "medicare" to "Medicare",
            "medicaid" to "Medicaid",
            "molina" to "Molina Healthcare",
            "ambetter" to "Ambetter / Centene",
            "superior" to "Superior HealthPlan",
            "delta dental" to "Delta Dental",
            "dentaquest" to "DentaQuest",
            "vsp" to "VSP Vision Care",
            "eyemed" to "EyeMed"
        )
        carriers.firstOrNull { (kw, _) -> text.contains(kw) }?.let { (_, carrier) ->
            actions += VoiceAction.FilterCarrier(carrier)
        }

        // Network tiers
        when {
            text.contains("tier 1") || text.contains("tier one") || text.contains("preferred") ->
                actions += VoiceAction.FilterTier(NetworkTier.TIER_1_PREFERRED)
            text.contains("tier 2") || text.contains("tier two") ->
                actions += VoiceAction.FilterTier(NetworkTier.TIER_2_STANDARD)
            text.contains("ppo") ->
                actions += VoiceAction.FilterTier(NetworkTier.PPO_IN_NETWORK)
            text.contains("hmo") ->
                actions += VoiceAction.FilterTier(NetworkTier.HMO_IN_NETWORK)
            text.contains("epo") ->
                actions += VoiceAction.FilterTier(NetworkTier.EPO_IN_NETWORK)
        }

        // Provider types (Dental and Vision separated)
        when {
            text.contains("urgent care") || text.contains("walk in") ->
                actions += VoiceAction.FilterProviderType(ProviderType.URGENT_CARE)
            text.contains("primary care") || text.contains("family doctor") ->
                actions += VoiceAction.FilterProviderType(ProviderType.PRIMARY_CARE)
            text.contains("hospital") || text.contains("emergency") ->
                actions += VoiceAction.FilterProviderType(ProviderType.HOSPITAL)
            text.contains("dental") || text.contains("dentist") ->
                actions += VoiceAction.FilterProviderType(ProviderType.DENTAL)
            text.contains("vision") || text.contains("optometry") || text.contains("eye care") || text.contains("eye exam") || text.contains("eye doctor") ->
                actions += VoiceAction.FilterProviderType(ProviderType.VISION)
            text.contains("specialist") || text.contains("cardiology") ->
                actions += VoiceAction.FilterProviderType(ProviderType.SPECIALIST)
            text.contains("mental") || text.contains("therapy") || text.contains("counseling") ->
                actions += VoiceAction.FilterProviderType(ProviderType.MENTAL_HEALTH)
            text.contains("pharmacy") || text.contains("minuteclinic") ->
                actions += VoiceAction.FilterProviderType(ProviderType.PHARMACY)
        }

        // Age group eligibility filter (Children, Adults, Seniors)
        when {
            text.contains("children") || text.contains("child") || text.contains("pediatric") || text.contains("kids") ->
                actions += VoiceAction.FilterAgeGroup(AgeGroupFilter.CHILDREN)
            text.contains("senior") || text.contains("elderly") || text.contains("65+") ->
                actions += VoiceAction.FilterAgeGroup(AgeGroupFilter.SENIORS)
            text.contains("adult") ->
                actions += VoiceAction.FilterAgeGroup(AgeGroupFilter.ADULTS)
            text.contains("all ages") ->
                actions += VoiceAction.FilterAgeGroup(AgeGroupFilter.ALL)
        }

        // If nothing specific matched, treat as a provider/plan search query
        if (actions.isEmpty()) {
            val cleaned = rawInput.removePrefix("search").removePrefix("find").trim()
            if (cleaned.isNotBlank()) {
                actions += VoiceAction.Navigate("providers")
                actions += VoiceAction.SearchQuery(cleaned)
            }
        }

        return actions
    }
}
