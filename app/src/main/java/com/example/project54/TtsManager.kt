package com.example.project54

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.os.Handler
import android.os.Looper
import java.util.Locale

class TtsManager(context: Context) {
    private var tts: TextToSpeech? = null
    private var isInitialized = false
    private val kannada = Locale(Constants.KANNADA_LOCALE_CODE, Constants.KANNADA_COUNTRY_CODE)
    private val mainHandler = Handler(Looper.getMainLooper())
    private var completionListener: (() -> Unit)? = null

    init {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.setSpeechRate(0.88f)
                tts?.setPitch(1.0f)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) = Unit

                    override fun onDone(utteranceId: String?) {
                        notifySpeechFinished(utteranceId)
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        notifySpeechFinished(utteranceId)
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        notifySpeechFinished(utteranceId)
                    }
                })
                isInitialized = true
            }
        }
    }

    fun speak(text: String, isEnglish: Boolean, onComplete: (() -> Unit)? = null): Boolean {
        if (!isInitialized || text.isBlank()) {
            completionListener = null
            return false
        }

        completionListener = onComplete
        val requestedLocale = if (isEnglish) Locale.US else kannada
        val result = tts?.setLanguage(requestedLocale)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            tts?.setLanguage(Locale.US)
        }
        val speakResult = tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, UTTERANCE_ID)
        if (speakResult != TextToSpeech.SUCCESS) {
            completionListener = null
            return false
        }
        return true
    }

    fun stop() {
        completionListener = null
        tts?.stop()
    }

    fun shutdown() {
        completionListener = null
        tts?.stop()
        tts?.shutdown()
    }

    private fun notifySpeechFinished(utteranceId: String?) {
        if (utteranceId != UTTERANCE_ID) return
        mainHandler.post {
            completionListener?.invoke()
            completionListener = null
        }
    }

    private companion object {
        const val UTTERANCE_ID = "emergency_tts"
    }
}
