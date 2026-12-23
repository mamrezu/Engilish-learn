package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.example.data.model.AccentOption
import com.example.data.model.TtsStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

class PronunciationSpeaker(context: Context) {

    private val _status = MutableStateFlow(TtsStatus.INITIALIZING)
    val status: StateFlow<TtsStatus> = _status.asStateFlow()

    private val _activeUtteranceId = MutableStateFlow<String?>(null)
    val activeUtteranceId: StateFlow<String?> = _activeUtteranceId.asStateFlow()

    private val _accentFallbackActive = MutableStateFlow(false)
    val accentFallbackActive: StateFlow<Boolean> = _accentFallbackActive.asStateFlow()

    private var currentAccent: AccentOption = AccentOption.US
    private var tts: TextToSpeech? = null

    init {
        try {
            tts = TextToSpeech(context.applicationContext) { initResult ->
                if (initResult == TextToSpeech.SUCCESS) {
                    applyAccent(currentAccent)
                    tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {
                            _activeUtteranceId.value = utteranceId
                        }

                        override fun onDone(utteranceId: String?) {
                            if (_activeUtteranceId.value == utteranceId) {
                                _activeUtteranceId.value = null
                            }
                        }

                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            if (_activeUtteranceId.value == utteranceId) {
                                _activeUtteranceId.value = null
                            }
                        }

                        override fun onError(utteranceId: String?, errorCode: Int) {
                            if (_activeUtteranceId.value == utteranceId) {
                                _activeUtteranceId.value = null
                            }
                        }
                    })
                    if (_status.value != TtsStatus.UNAVAILABLE) {
                        _status.value = TtsStatus.READY
                    }
                } else {
                    _status.value = TtsStatus.UNAVAILABLE
                }
            }
        } catch (_: Exception) {
            _status.value = TtsStatus.UNAVAILABLE
        }
    }

    fun setAccent(accent: AccentOption) {
        currentAccent = accent
        if (_status.value == TtsStatus.READY) {
            applyAccent(accent)
        }
    }

    private fun applyAccent(accent: AccentOption) {
        val engine = tts ?: return
        try {
            val desired = when (accent) {
                AccentOption.US -> Locale.US
                AccentOption.UK -> Locale.UK
            }
            val result = engine.setLanguage(desired)
            if (result >= TextToSpeech.LANG_AVAILABLE) {
                _accentFallbackActive.value = false
                _status.value = TtsStatus.READY
                return
            }

            // Try the other English accent before generic English
            val alternate = if (accent == AccentOption.UK) Locale.US else Locale.UK
            val altResult = engine.setLanguage(alternate)
            if (altResult >= TextToSpeech.LANG_AVAILABLE) {
                _accentFallbackActive.value = true
                _status.value = TtsStatus.READY
                return
            }

            val fallback = engine.setLanguage(Locale.ENGLISH)
            if (fallback >= TextToSpeech.LANG_AVAILABLE) {
                _accentFallbackActive.value = true
                _status.value = TtsStatus.READY
            } else {
                _accentFallbackActive.value = false
                _status.value = TtsStatus.UNAVAILABLE
            }
        } catch (_: Exception) {
            _status.value = TtsStatus.UNAVAILABLE
        }
    }

    fun speak(text: String, slow: Boolean = false, tag: String = UUID.randomUUID().toString()) {
        val engine = tts ?: return
        if (_status.value != TtsStatus.READY) return
        try {
            engine.setSpeechRate(if (slow) 0.56f else 0.90f)
            engine.setPitch(1.0f)
            engine.stop()
            val utteranceId = "${tag}_${System.currentTimeMillis()}"
            _activeUtteranceId.value = utteranceId
            val result = engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
            if (result != TextToSpeech.SUCCESS) {
                _activeUtteranceId.value = null
            }
        } catch (_: Exception) {
            _activeUtteranceId.value = null
        }
    }

    fun stop() {
        try {
            tts?.stop()
        } catch (_: Exception) {
            // Safe ignore
        }
        _activeUtteranceId.value = null
    }

    fun shutdown() {
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {
            // Safe ignore
        }
        tts = null
    }
}
