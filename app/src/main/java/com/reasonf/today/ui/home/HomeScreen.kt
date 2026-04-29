package com.reasonf.today.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

private enum class Language { JAPANESE, ENGLISH }

@Composable
fun HomeScreen(onSpeak: (String, Locale) -> Unit) {
    var now by remember { mutableStateOf(Calendar.getInstance()) }
    var language by remember { mutableStateOf(Language.JAPANESE) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(60_000L)
            now = Calendar.getInstance()
        }
    }

    val locale = if (language == Language.JAPANESE) Locale.JAPANESE else Locale.ENGLISH
    val dateText: String
    val dayOfWeekText: String
    val timeText: String
    val speakText: String
    val hintText: String

    if (language == Language.JAPANESE) {
        dateText = SimpleDateFormat("yyyy年M月d日", Locale.JAPANESE).format(now.time)
        dayOfWeekText = SimpleDateFormat("EEEE", Locale.JAPANESE).format(now.time)
        timeText = SimpleDateFormat("ah時mm分", Locale.JAPANESE).format(now.time)
        speakText = "${dateText}${dayOfWeekText}、${timeText}です"
        hintText = "タップして読み上げ"
    } else {
        dateText = SimpleDateFormat("MMMM d", Locale.ENGLISH).format(now.time)
        dayOfWeekText = SimpleDateFormat("EEEE", Locale.ENGLISH).format(now.time)
        timeText = SimpleDateFormat("h:mm a", Locale.ENGLISH).format(now.time)
        speakText = "Today is $dayOfWeekText, $dateText. The time is $timeText."
        hintText = "Tap to read aloud"
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .clickable { onSpeak(speakText, locale) },
        color = MaterialTheme.colorScheme.background,
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 48.dp, end = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                FilterChip(
                    selected = language == Language.JAPANESE,
                    onClick = { language = Language.JAPANESE },
                    label = { Text("日本語") },
                )
                FilterChip(
                    selected = language == Language.ENGLISH,
                    onClick = { language = Language.ENGLISH },
                    label = { Text("English") },
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Spacer(Modifier.height(0.dp))
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = dateText,
                        style = MaterialTheme.typography.displayMedium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = dayOfWeekText,
                        style = MaterialTheme.typography.displaySmall,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(Modifier.height(24.dp))
                    Text(
                        text = timeText,
                        style = MaterialTheme.typography.displayLarge,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
                Text(
                    text = hintText,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
