package com.reasonf.today

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.reasonf.today.ui.home.HomeScreen
import com.reasonf.today.ui.theme.ToDayTheme

class MainActivity : ComponentActivity() {

    private val ttsManager get() = (application as TodayApplication).ttsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ToDayTheme {
                HomeScreen(onSpeak = { text, locale -> ttsManager.speak(text, locale) })
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (isFinishing) {
            ttsManager.shutdown()
        }
    }
}
