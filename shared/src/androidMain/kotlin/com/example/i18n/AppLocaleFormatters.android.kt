/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example.i18n

import android.text.format.DateFormat as AndroidDateFormat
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

private val androidDateFormats = ConcurrentHashMap<String, ThreadLocal<SimpleDateFormat>>()
private val androidReusableDate = object : ThreadLocal<Date>() {
    override fun initialValue(): Date = Date()
}
private val androidReusableCalendar = object : ThreadLocal<Calendar>() {
    override fun initialValue(): Calendar = Calendar.getInstance()
}

/** Builds a JVM [Locale] pinned to `-u-nu-latn` so Arabic/Persian dates keep readable ASCII digits. */
private fun buildAndroidLocale(language: AppLanguage): Locale {
    return Locale.forLanguageTag("${language.bcp47Tag}-u-nu-latn")
}

/** Returns a cached [ThreadLocal] formatter (because `SimpleDateFormat` is famously not thread-safe). */
private fun getCachedPatternFormat(
    cacheKey: String,
    factory: () -> SimpleDateFormat
): SimpleDateFormat {
    val threadLocal = androidDateFormats.getOrPut(cacheKey) {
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

/** Reads `Locale.getDefault()` and maps it to our closest supported [AppLanguage]. */
actual fun detectDeviceAppLanguage(): AppLanguage {
    return AppLanguage.fromLocaleTag(Locale.getDefault().toLanguageTag())
}

/** Sorts languages using Android's locale-aware [Collator] so accented letters land where natives expect them. */
actual fun sortLanguagesAlphabetically(
    languages: List<AppLanguage>,
    activeLanguage: AppLanguage,
    nameProvider: (AppLanguage) -> String
): List<AppLanguage> {
    val collator = Collator.getInstance(buildAndroidLocale(activeLanguage)).apply {
        strength = Collator.PRIMARY
    }
    return languages.sortedWith { a, b ->
        val nameA = nameProvider(a)
        val nameB = nameProvider(b)
        val cmp = collator.compare(nameA, nameB)
        if (cmp != 0) cmp else nameA.compareTo(nameB, ignoreCase = true)
    }
}

/** Formats a medium date with weekday via Android's best-pattern resolver plus a fallback for quirky ROMs. */
actual fun formatNativeDate(epochMillis: Long, language: AppLanguage): String {
    val locale = buildAndroidLocale(language)
    val fmt = getCachedPatternFormat("${language.bcp47Tag}_date_med") {
        val pattern = try {
            AndroidDateFormat.getBestDateTimePattern(locale, "yMMMdEEE")
        } catch (_: Throwable) {
            (DateFormat.getDateInstance(DateFormat.MEDIUM, locale) as? SimpleDateFormat)?.toPattern()
                ?: "EEE, MMM d, yyyy"
        }
        SimpleDateFormat(pattern, locale)
    }
    val date = androidReusableDate.get()!!.apply { time = epochMillis }
    return normalizeToAsciiDigits(fmt.format(date))
}

/** Formats a compact month+day label for heatmap tooltips and dense timeline axes. */
actual fun formatNativeShortDate(epochMillis: Long, language: AppLanguage): String {
    val locale = buildAndroidLocale(language)
    val fmt = getCachedPatternFormat("${language.bcp47Tag}_date_short") {
        val pattern = try {
            AndroidDateFormat.getBestDateTimePattern(locale, "MMMd")
        } catch (_: Throwable) {
            "MMM d"
        }
        SimpleDateFormat(pattern, locale)
    }
    val date = androidReusableDate.get()!!.apply { time = epochMillis }
    return normalizeToAsciiDigits(fmt.format(date))
}

/** Formats date + short time honoring [AppLanguage.prefers24Hour]. */
actual fun formatNativeDateTime(epochMillis: Long, language: AppLanguage): String {
    val locale = buildAndroidLocale(language)
    val fmt = getCachedPatternFormat("${language.bcp47Tag}_datetime") {
        val timeSkeleton = if (language.prefers24Hour) "Hm" else "hm"
        val pattern = try {
            AndroidDateFormat.getBestDateTimePattern(locale, "yMMMd$timeSkeleton")
        } catch (_: Throwable) {
            (DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT, locale) as? SimpleDateFormat)?.toPattern()
                ?: if (language.prefers24Hour) "MMM d, yyyy HH:mm" else "MMM d, yyyy h:mm a"
        }
        SimpleDateFormat(pattern, locale)
    }
    val date = androidReusableDate.get()!!.apply { time = epochMillis }
    return normalizeToAsciiDigits(fmt.format(date))
}

/** Formats time-of-day only using the target language's 12h or 24h skeleton. */
actual fun formatNativeTime(epochMillis: Long, language: AppLanguage): String {
    val locale = buildAndroidLocale(language)
    val fmt = getCachedPatternFormat("${language.bcp47Tag}_time") {
        val skeleton = if (language.prefers24Hour) "Hm" else "hm"
        val pattern = try {
            AndroidDateFormat.getBestDateTimePattern(locale, skeleton)
        } catch (_: Throwable) {
            (DateFormat.getTimeInstance(DateFormat.SHORT, locale) as? SimpleDateFormat)?.toPattern()
                ?: if (language.prefers24Hour) "HH:mm" else "h:mm a"
        }
        SimpleDateFormat(pattern, locale)
    }
    val date = androidReusableDate.get()!!.apply { time = epochMillis }
    return normalizeToAsciiDigits(fmt.format(date))
}

/** Synthesizes a clock instant for today at [hour24]:[minute] and formats it cleanly. */
actual fun formatNativeClockHourMinute(hour24: Int, minute: Int, language: AppLanguage): String {
    val cal = androidReusableCalendar.get()!!.apply {
        timeZone = TimeZone.getDefault()
        set(Calendar.HOUR_OF_DAY, hour24.coerceIn(0, 23))
        set(Calendar.MINUTE, minute.coerceIn(0, 59))
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
    return formatNativeTime(cal.timeInMillis, language)
}

/** Formats floating-point numbers with localized decimal separators while keeping Western numerals. */
actual fun formatNativeDecimal(value: Double, decimals: Int, language: AppLanguage): String {
    val locale = buildAndroidLocale(language)
    val symbols = DecimalFormatSymbols.getInstance(locale).apply {
        zeroDigit = '0'
    }
    val pattern = if (decimals <= 0) "0" else "0." + "0".repeat(decimals)
    val df = DecimalFormat(pattern, symbols)
    return normalizeToAsciiDigits(df.format(value))
}

/** Formats grouped integers cleanly with locale-appropriate thousands separators. */
actual fun formatNativeInt(value: Long, language: AppLanguage): String {
    val locale = buildAndroidLocale(language)
    val symbols = DecimalFormatSymbols.getInstance(locale).apply {
        zeroDigit = '0'
    }
    val df = DecimalFormat("#,##0", symbols)
    return normalizeToAsciiDigits(df.format(value))
}
