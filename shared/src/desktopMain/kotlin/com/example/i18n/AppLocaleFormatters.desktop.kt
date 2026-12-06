/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example.i18n

import java.text.Collator
import java.text.DateFormat
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.concurrent.ConcurrentHashMap

private val desktopDateFormats = ConcurrentHashMap<String, ThreadLocal<SimpleDateFormat>>()
private val desktopReusableDate = object : ThreadLocal<Date>() {
    override fun initialValue(): Date = Date()
}
private val desktopReusableCalendar = object : ThreadLocal<Calendar>() {
    override fun initialValue(): Calendar = Calendar.getInstance()
}

/** Builds a JVM [Locale] pinned to Western ASCII digits via `-u-nu-latn` for Desktop targets. */
private fun buildDesktopLocale(language: AppLanguage): Locale {
    return Locale.forLanguageTag("${language.bcp47Tag}-u-nu-latn")
}

/** Retrieves or initializes a [ThreadLocal] date formatter so Swing/Compose threads don't clash. */
private fun getCachedDesktopFormat(
    cacheKey: String,
    factory: () -> SimpleDateFormat
): SimpleDateFormat {
    val threadLocal = desktopDateFormats.getOrPut(cacheKey) {
        object : ThreadLocal<SimpleDateFormat>() {
            override fun initialValue(): SimpleDateFormat = factory()
        }
    }
    val fmt = threadLocal.get()!!
    val tz = TimeZone.getDefault()
    if (fmt.timeZone != tz) {
        fmt.timeZone = tz
    }
    return fmt
}

/** Maps the host Desktop JVM's default locale to the nearest supported [AppLanguage]. */
actual fun detectDeviceAppLanguage(): AppLanguage {
    return AppLanguage.fromLocaleTag(Locale.getDefault().toLanguageTag())
}

/** Locale-aware alphabetical sorting on Desktop via `java.text.Collator`. */
actual fun sortLanguagesAlphabetically(
    languages: List<AppLanguage>,
    activeLanguage: AppLanguage,
    nameProvider: (AppLanguage) -> String
): List<AppLanguage> {
    val collator = Collator.getInstance(buildDesktopLocale(activeLanguage)).apply {
        strength = Collator.PRIMARY
    }
    return languages.sortedWith { a, b ->
        val nameA = nameProvider(a)
        val nameB = nameProvider(b)
        val cmp = collator.compare(nameA, nameB)
        if (cmp != 0) cmp else nameA.compareTo(nameB, ignoreCase = true)
    }
}

/** Formats a medium localized date string using Desktop JVM `DateFormat`. */
actual fun formatNativeDate(epochMillis: Long, language: AppLanguage): String {
    val locale = buildDesktopLocale(language)
    val fmt = getCachedDesktopFormat("${language.bcp47Tag}_date_med") {
        (DateFormat.getDateInstance(DateFormat.MEDIUM, locale) as? SimpleDateFormat)
            ?: SimpleDateFormat("EEE, MMM d, yyyy", locale)
    }
    val date = desktopReusableDate.get()!!.apply { time = epochMillis }
    return normalizeToAsciiDigits(fmt.format(date))
}

/** Formats a short month+day label on Desktop. */
actual fun formatNativeShortDate(epochMillis: Long, language: AppLanguage): String {
    val locale = buildDesktopLocale(language)
    val fmt = getCachedDesktopFormat("${language.bcp47Tag}_date_short") {
        SimpleDateFormat("MMM d", locale)
    }
    val date = desktopReusableDate.get()!!.apply { time = epochMillis }
    return normalizeToAsciiDigits(fmt.format(date))
}

/** Formats date + short time on Desktop respecting [AppLanguage.prefers24Hour]. */
actual fun formatNativeDateTime(epochMillis: Long, language: AppLanguage): String {
    val locale = buildDesktopLocale(language)
    val fmt = getCachedDesktopFormat("${language.bcp47Tag}_datetime") {
        (DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT, locale) as? SimpleDateFormat)
            ?: SimpleDateFormat(if (language.prefers24Hour) "MMM d, yyyy HH:mm" else "MMM d, yyyy h:mm a", locale)
    }
    val date = desktopReusableDate.get()!!.apply { time = epochMillis }
    return normalizeToAsciiDigits(fmt.format(date))
}

/** Formats clock time on Desktop using 12h or 24h convention. */
actual fun formatNativeTime(epochMillis: Long, language: AppLanguage): String {
    val locale = buildDesktopLocale(language)
    val fmt = getCachedDesktopFormat("${language.bcp47Tag}_time") {
        val pattern = if (language.prefers24Hour) "HH:mm" else "h:mm a"
        SimpleDateFormat(pattern, locale)
    }
    val date = desktopReusableDate.get()!!.apply { time = epochMillis }
    return normalizeToAsciiDigits(fmt.format(date))
}

/** Formats a standalone hour+minute clock value on Desktop. */
actual fun formatNativeClockHourMinute(hour24: Int, minute: Int, language: AppLanguage): String {
    val cal = desktopReusableCalendar.get()!!.apply {
        timeZone = TimeZone.getDefault()
        set(Calendar.HOUR_OF_DAY, hour24.coerceIn(0, 23))
        set(Calendar.MINUTE, minute.coerceIn(0, 59))
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
    return formatNativeTime(cal.timeInMillis, language)
}

/** Formats decimal numbers on Desktop with localized radix symbols and ASCII digits. */
actual fun formatNativeDecimal(value: Double, decimals: Int, language: AppLanguage): String {
    val locale = buildDesktopLocale(language)
    val symbols = DecimalFormatSymbols.getInstance(locale).apply {
        zeroDigit = '0'
    }
    val pattern = if (decimals <= 0) "0" else "0." + "0".repeat(decimals)
    val df = DecimalFormat(pattern, symbols)
    return normalizeToAsciiDigits(df.format(value))
}

/** Formats integers on Desktop with locale-appropriate grouping separators. */
actual fun formatNativeInt(value: Long, language: AppLanguage): String {
    val locale = buildDesktopLocale(language)
    val symbols = DecimalFormatSymbols.getInstance(locale).apply {
        zeroDigit = '0'
    }
    val df = DecimalFormat("#,##0", symbols)
    return normalizeToAsciiDigits(df.format(value))
}
