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

    private var currentAccent: AccentOption = AccentOption.US
    private var tts: TextToSpeech? = null

    init {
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
                _status.value = TtsStatus.READY
            } else {
                _status.value = TtsStatus.UNAVAILABLE
            }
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
        val desired = when (accent) {
            AccentOption.US -> Locale.US
            AccentOption.UK -> Locale.UK
        }
        val result = engine.setLanguage(desired)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            val fallback = engine.setLanguage(Locale.ENGLISH)
            if (fallback == TextToSpeech.LANG_MISSING_DATA || fallback == TextToSpeech.LANG_NOT_SUPPORTED) {
                _status.value = TtsStatus.UNAVAILABLE
            }
        }
    }

    fun speak(text: String, slow: Boolean = false, tag: String = UUID.randomUUID().toString()) {
        val engine = tts ?: return
        if (_status.value != TtsStatus.READY) return

        engine.setSpeechRate(if (slow) 0.56f else 0.90f)
        engine.setPitch(1.0f)
        engine.stop()
        val utteranceId = "${tag}_${System.currentTimeMillis()}"
        _activeUtteranceId.value = utteranceId
        val result = engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        if (result != TextToSpeech.SUCCESS) {
            _activeUtteranceId.value = null
        }
    }

    fun stop() {
        tts?.stop()
        _activeUtteranceId.value = null
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
