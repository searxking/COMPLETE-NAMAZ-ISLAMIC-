package com.example.utils

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.runtime.staticCompositionLocalOf
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

enum class SpeechLang(val locale: Locale, val displayName: String, val speechRate: Float) {
    ARABIC(Locale("ar"), "Arabic", 0.78f),
    URDU(Locale("ur", "PK"), "Urdu", 0.88f),
    ENGLISH(Locale.US, "English", 0.94f)
}

/**
 * 100% permission-free, on-device TextToSpeech helper for reading Arabic, Urdu,
 * and English texts aloud. Uses Android's built-in system TTS engine directly—
 * requires ZERO runtime or manifest permissions and ZERO internet access.
 */
class RecitationSpeaker(context: Context) {

    private val appContext = context.applicationContext
    private var tts: TextToSpeech? = null
    private var initialized = false
    private var pendingRequest: Triple<String, String, SpeechLang>? = null

    private val _activeId = MutableStateFlow<String?>(null)
    val activeId: StateFlow<String?> = _activeId.asStateFlow()

    private val _statusMessages = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val statusMessages: SharedFlow<String> = _statusMessages.asSharedFlow()

    init {
        initEngine()
    }

    private fun initEngine() {
        runCatching {
            tts = TextToSpeech(appContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    initialized = true
                    tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {
                            _activeId.value = utteranceId
                        }

                        override fun onDone(utteranceId: String?) {
                            if (_activeId.value == utteranceId) {
                                _activeId.value = null
                            }
                        }

                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            if (_activeId.value == utteranceId) {
                                _activeId.value = null
                            }
                            _statusMessages.tryEmit("Unable to play audio with your device TTS engine.")
                        }

                        override fun onError(utteranceId: String?, errorCode: Int) {
                            if (_activeId.value == utteranceId) {
                                _activeId.value = null
                            }
                            _statusMessages.tryEmit("Unable to play audio. Please check your device Text-to-Speech voice pack.")
                        }
                    })
                    pendingRequest?.let { (id, text, lang) ->
                        pendingRequest = null
                        performSpeak(id, text, lang)
                    }
                } else {
                    initialized = false
                    _statusMessages.tryEmit("Text-to-Speech engine is unavailable on this device.")
                }
            }
        }.onFailure {
            initialized = false
            _statusMessages.tryEmit("Text-to-Speech could not start on this device.")
        }
    }

    fun toggleSpeak(utteranceId: String, text: String, lang: SpeechLang) {
        if (text.isBlank()) return
        if (_activeId.value == utteranceId) {
            stop()
            return
        }
        val cleanText = cleanForSpeech(text)
        if (!initialized) {
            pendingRequest = Triple(utteranceId, cleanText, lang)
            _statusMessages.tryEmit("Preparing device voice...")
            return
        }
        performSpeak(utteranceId, cleanText, lang)
    }

    private fun performSpeak(utteranceId: String, text: String, lang: SpeechLang) {
        val engine = tts ?: return
        val availability = engine.isLanguageAvailable(lang.locale)
        val hasExactVoice = availability == TextToSpeech.LANG_AVAILABLE ||
            availability == TextToSpeech.LANG_COUNTRY_AVAILABLE ||
            availability == TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE

        if (!hasExactVoice && lang != SpeechLang.ENGLISH) {
            // Try base language tag fallback (e.g. "ur" instead of "ur-PK")
            val baseLocale = Locale(lang.locale.language)
            val baseAvailability = engine.isLanguageAvailable(baseLocale)
            val hasBaseVoice = baseAvailability == TextToSpeech.LANG_AVAILABLE ||
                baseAvailability == TextToSpeech.LANG_COUNTRY_AVAILABLE ||
                baseAvailability == TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE

            if (hasBaseVoice) {
                engine.language = baseLocale
            } else {
                _activeId.value = null
                _statusMessages.tryEmit(
                    "${lang.displayName} offline voice is not installed yet. Add it in Phone Settings → Text-to-Speech."
                )
                return
            }
        } else {
            val result = engine.setLanguage(lang.locale)
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                _activeId.value = null
                _statusMessages.tryEmit(
                    "${lang.displayName} voice is not installed on this device. Add it in Phone Settings → Text-to-Speech."
                )
                return
            }
        }

        engine.setSpeechRate(lang.speechRate)
        engine.setPitch(1.0f)
        _activeId.value = utteranceId
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    fun stop() {
        runCatching { tts?.stop() }
        _activeId.value = null
    }

    fun release() {
        pendingRequest = null
        runCatching {
            tts?.stop()
            tts?.shutdown()
        }
        tts = null
        initialized = false
        _activeId.value = null
    }

    /**
     * Strips Quranic decorative ayah numbers/brackets so the TTS voice reads words smoothly.
     */
    private fun cleanForSpeech(raw: String): String {
        return raw
            .replace(Regex("[﴿﴾٠-٩0-9]+"), " ")
            .replace(Regex("[ۖۗۘۙۚۛۜ۞۩]"), " ")
            .replace("ﷺ", " sallallahu alayhi wa sallam ")
            .replace("ؑ", " alayhis salam ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }
}

val LocalRecitationSpeaker = staticCompositionLocalOf<RecitationSpeaker?> { null }
