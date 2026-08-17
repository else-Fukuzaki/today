package com.reasonf.today.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import kotlinx.coroutines.delay
import java.util.Date
import java.util.Locale

// 分の表示ズレを抑えるため、1分ではなく10秒ごとに時刻を取り直す。
private const val TICK_INTERVAL_MILLIS = 10_000L

// 端末のフォントサイズ設定に関わらず画面幅へ収める（見切れ防止）。
private val DATE_AUTO_SIZE = TextAutoSize.StepBased(minFontSize = 24.sp, maxFontSize = 72.sp)
private val DAY_OF_WEEK_AUTO_SIZE = TextAutoSize.StepBased(minFontSize = 20.sp, maxFontSize = 56.sp)
private val TIME_AUTO_SIZE = TextAutoSize.StepBased(minFontSize = 28.sp, maxFontSize = 96.sp)

@Composable
fun HomeScreen(onSpeak: (String, Locale) -> Unit) {
    var now by remember { mutableStateOf(Date()) }
    var language by remember { mutableStateOf(Language.JAPANESE) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(TICK_INTERVAL_MILLIS)
            now = Date()
        }
    }

    // アプリを閉じている間に日付が変わっても、復帰時に必ず最新化する。
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        now = Date()
    }

    val texts = formatDateTexts(now, language)

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .clickable { onSpeak(texts.speech, language.locale) },
        color = MaterialTheme.colorScheme.background,
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            LanguageSelector(
                selected = language,
                onSelect = { language = it },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 48.dp, end = 16.dp),
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    AutoSizeText(
                        text = texts.date,
                        autoSize = DATE_AUTO_SIZE,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(Modifier.height(8.dp))
                    AutoSizeText(
                        text = texts.dayOfWeek,
                        autoSize = DAY_OF_WEEK_AUTO_SIZE,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(Modifier.height(24.dp))
                    AutoSizeText(
                        text = texts.time,
                        autoSize = TIME_AUTO_SIZE,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
                Text(
                    text = texts.hint,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun LanguageSelector(
    selected: Language,
    onSelect: (Language) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        FilterChip(
            selected = selected == Language.JAPANESE,
            onClick = { onSelect(Language.JAPANESE) },
            label = { Text("日本語") },
        )
        FilterChip(
            selected = selected == Language.ENGLISH,
            onClick = { onSelect(Language.ENGLISH) },
            label = { Text("English") },
        )
    }
}

/** 画面幅に合わせて文字サイズを自動調整する大きな文字。 */
@Composable
private fun AutoSizeText(
    text: String,
    autoSize: TextAutoSize,
    color: Color,
) {
    BasicText(
        text = text,
        modifier = Modifier.fillMaxWidth(),
        style = TextStyle(color = color, textAlign = TextAlign.Center),
        autoSize = autoSize,
        maxLines = 1,
    )
}
