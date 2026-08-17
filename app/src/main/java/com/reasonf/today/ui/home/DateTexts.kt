package com.reasonf.today.ui.home

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** 画面に表示できる言語。 */
enum class Language(val locale: Locale) {
    JAPANESE(Locale.JAPANESE),
    ENGLISH(Locale.ENGLISH),
}

/**
 * 画面表示と読み上げに必要な文字列一式。
 *
 * UI や TTS に依存しない値だけを持つため、そのまま単体テストできる。
 */
data class DateTexts(
    val date: String,
    val dayOfWeek: String,
    val time: String,
    val speech: String,
    val hint: String,
)

// 認知症ケア用途のため、時刻は「午前/午後」を明示する12時間制で読ませる。
private const val PATTERN_DATE_JA = "yyyy年M月d日"
private const val PATTERN_DATE_EN = "MMMM d"
private const val PATTERN_DAY_OF_WEEK = "EEEE"
private const val PATTERN_TIME_JA = "ah時mm分"
private const val PATTERN_TIME_EN = "h:mm a"

private const val HINT_JA = "タップして読み上げ"
private const val HINT_EN = "Tap to read aloud"

private fun format(pattern: String, date: Date, locale: Locale): String =
    SimpleDateFormat(pattern, locale).format(date)

/** [date] を [language] の表記に整えた表示・読み上げ文字列を返す。 */
fun formatDateTexts(date: Date, language: Language): DateTexts {
    val locale = language.locale
    val dayOfWeek = format(PATTERN_DAY_OF_WEEK, date, locale)

    return when (language) {
        Language.JAPANESE -> {
            val dateText = format(PATTERN_DATE_JA, date, locale)
            val timeText = format(PATTERN_TIME_JA, date, locale)
            DateTexts(
                date = dateText,
                dayOfWeek = dayOfWeek,
                time = timeText,
                speech = "$dateText$dayOfWeek、${timeText}です",
                hint = HINT_JA,
            )
        }

        Language.ENGLISH -> {
            val dateText = format(PATTERN_DATE_EN, date, locale)
            val timeText = format(PATTERN_TIME_EN, date, locale)
            DateTexts(
                date = dateText,
                dayOfWeek = dayOfWeek,
                time = timeText,
                speech = "Today is $dayOfWeek, $dateText. The time is $timeText.",
                hint = HINT_EN,
            )
        }
    }
}
