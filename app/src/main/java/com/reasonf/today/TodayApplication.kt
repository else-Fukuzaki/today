package com.reasonf.today

import android.app.Application
import com.reasonf.today.service.TtsManager

class TodayApplication : Application() {

    val ttsManager by lazy { TtsManager(this) }

    override fun onTerminate() {
        super.onTerminate()
        ttsManager.shutdown()
    }
}
