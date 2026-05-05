package com.reasonf.today.service

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class TtsManager(context: Context) {

    private var tts: TextToSpeech? = null
    @Volatile private var pending: Pair<String, Locale>? = null
    @Volatile private var isReady = false

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.setSpeechRate(0.85f)
                isReady = true
                pending?.let { (text, locale) -> speak(text, locale) }
                pending = null
            }
        }
    }

    fun speak(text: String, locale: Locale = Locale.JAPANESE) {
        if (!isReady) {
            pending = text to locale
            return
        }
        val result = tts?.setLanguage(locale)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            tts?.setLanguage(Locale.getDefault())
        }
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        isReady = false
    }
}
