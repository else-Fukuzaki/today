package com.reasonf.today.ui.home

import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Calendar
import java.util.Date

/**
 * 表示・読み上げ文字列の生成が言語ごとに正しいことを検証する。
 *
 * 端末のタイムゾーンに依存しないよう、Calendar も SimpleDateFormat も
 * 既定タイムゾーンで動かして往復させている。
 */
class DateTextsTest {

    private fun dateOf(
        year: Int,
        month: Int,
        day: Int,
        hour: Int,
        minute: Int,
    ): Date = Calendar.getInstance().apply {
        clear()
        set(year, month - 1, day, hour, minute, 0)
    }.time

    // 2026-08-17 は月曜日
    private val mondayAfternoon = dateOf(2026, 8, 17, 14, 5)
    private val mondayMorning = dateOf(2026, 8, 17, 9, 0)

    @Test
    fun `日本語では和暦表記の日付と曜日と12時間制の時刻を返す`() {
        val texts = formatDateTexts(mondayAfternoon, Language.JAPANESE)

        assertEquals("2026年8月17日", texts.date)
        assertEquals("月曜日", texts.dayOfWeek)
        assertEquals("午後2時05分", texts.time)
    }

    @Test
    fun `日本語の読み上げ文は日付と曜日と時刻をつないだ一文になる`() {
        val texts = formatDateTexts(mondayAfternoon, Language.JAPANESE)

        assertEquals("2026年8月17日月曜日、午後2時05分です", texts.speech)
    }

    @Test
    fun `英語では月名表記の日付と曜日と12時間制の時刻を返す`() {
        val texts = formatDateTexts(mondayAfternoon, Language.ENGLISH)

        assertEquals("August 17", texts.date)
        assertEquals("Monday", texts.dayOfWeek)
        assertEquals("2:05 PM", texts.time)
    }

    @Test
    fun `英語の読み上げ文は曜日から始まる二文になる`() {
        val texts = formatDateTexts(mondayAfternoon, Language.ENGLISH)

        assertEquals("Today is Monday, August 17. The time is 2:05 PM.", texts.speech)
    }

    @Test
    fun `午前の時刻も12時間制で表示される`() {
        assertEquals("午前9時00分", formatDateTexts(mondayMorning, Language.JAPANESE).time)
        assertEquals("9:00 AM", formatDateTexts(mondayMorning, Language.ENGLISH).time)
    }

    @Test
    fun `ヒント文は言語ごとに切り替わる`() {
        assertEquals("タップして読み上げ", formatDateTexts(mondayAfternoon, Language.JAPANESE).hint)
        assertEquals("Tap to read aloud", formatDateTexts(mondayAfternoon, Language.ENGLISH).hint)
    }

    @Test
    fun `日付が変わると表示も変わる`() {
        val monday = formatDateTexts(mondayAfternoon, Language.JAPANESE)
        val tuesday = formatDateTexts(dateOf(2026, 8, 18, 14, 5), Language.JAPANESE)

        assertEquals("2026年8月17日", monday.date)
        assertEquals("2026年8月18日", tuesday.date)
        assertEquals("火曜日", tuesday.dayOfWeek)
    }
}
