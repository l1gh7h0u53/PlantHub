package com.example.i18n

import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSCalendar
import platform.Foundation.NSCaseInsensitiveSearch
import platform.Foundation.NSDate
import platform.Foundation.NSDateComponents
import platform.Foundation.NSDateFormatter
import platform.Foundation.NSDateFormatterMediumStyle
import platform.Foundation.NSDateFormatterNoStyle
import platform.Foundation.NSDateFormatterShortStyle
import platform.Foundation.NSLocale
import platform.Foundation.NSMakeRange
import platform.Foundation.NSNumber
import platform.Foundation.NSNumberFormatter
import platform.Foundation.NSNumberFormatterDecimalStyle
import platform.Foundation.NSString
import platform.Foundation.compare
import platform.Foundation.currentLocale
import platform.Foundation.dateWithTimeIntervalSince1970
import platform.Foundation.localeIdentifier
import platform.Foundation.numberWithDouble
import platform.Foundation.numberWithLongLong
import platform.Foundation.preferredLanguages

private val iosDateFormatterCache = mutableMapOf<String, NSDateFormatter>()
private val iosNumberFormatterCache = mutableMapOf<String, NSNumberFormatter>()

private fun buildIosLocale(language: AppLanguage): NSLocale {
    return NSLocale("${language.bcp47Tag}-u-nu-latn")
}

actual fun detectDeviceAppLanguage(): AppLanguage {
    val preferred = NSLocale.preferredLanguages.firstOrNull() as? String
    if (!preferred.isNullOrBlank()) {
        return AppLanguage.fromLocaleTag(preferred)
    }
    return AppLanguage.fromLocaleTag(NSLocale.currentLocale.localeIdentifier)
}

@OptIn(ExperimentalForeignApi::class)
actual fun sortLanguagesAlphabetically(
    languages: List<AppLanguage>,
    activeLanguage: AppLanguage,
    nameProvider: (AppLanguage) -> String
): List<AppLanguage> {
    val locale = NSLocale(activeLanguage.bcp47Tag)
    return languages.sortedWith { a, b ->
        val nameA = nameProvider(a)
        val nameB = nameProvider(b)
        val nsA = nameA as NSString
        nsA.compare(
            nameB,
            options = NSCaseInsensitiveSearch,
            range = NSMakeRange(0u, nameA.length.toULong()),
            locale = locale
        ).toInt()
    }
}

actual fun formatNativeDate(epochMillis: Long, language: AppLanguage): String {
    val key = "${language.bcp47Tag}_date_med"
    val fmt = iosDateFormatterCache.getOrPut(key) {
        NSDateFormatter().apply {
            locale = buildIosLocale(language)
            dateStyle = NSDateFormatterMediumStyle
            timeStyle = NSDateFormatterNoStyle
        }
    }
    val date = NSDate.dateWithTimeIntervalSince1970(epochMillis / 1000.0)
    return normalizeToAsciiDigits(fmt.stringFromDate(date))
}

actual fun formatNativeShortDate(epochMillis: Long, language: AppLanguage): String {
    val key = "${language.bcp47Tag}_date_short"
    val fmt = iosDateFormatterCache.getOrPut(key) {
        NSDateFormatter().apply {
            locale = buildIosLocale(language)
            setLocalizedDateFormatFromTemplate("MMMd")
        }
    }
    val date = NSDate.dateWithTimeIntervalSince1970(epochMillis / 1000.0)
    return normalizeToAsciiDigits(fmt.stringFromDate(date))
}

actual fun formatNativeDateTime(epochMillis: Long, language: AppLanguage): String {
    val key = "${language.bcp47Tag}_datetime"
    val fmt = iosDateFormatterCache.getOrPut(key) {
        NSDateFormatter().apply {
            locale = buildIosLocale(language)
            dateStyle = NSDateFormatterMediumStyle
            timeStyle = NSDateFormatterShortStyle
        }
    }
    val date = NSDate.dateWithTimeIntervalSince1970(epochMillis / 1000.0)
    return normalizeToAsciiDigits(fmt.stringFromDate(date))
}

actual fun formatNativeTime(epochMillis: Long, language: AppLanguage): String {
    val key = "${language.bcp47Tag}_time"
    val fmt = iosDateFormatterCache.getOrPut(key) {
        NSDateFormatter().apply {
            locale = buildIosLocale(language)
            setLocalizedDateFormatFromTemplate(if (language.prefers24Hour) "Hm" else "hm")
        }
    }
    val date = NSDate.dateWithTimeIntervalSince1970(epochMillis / 1000.0)
    return normalizeToAsciiDigits(fmt.stringFromDate(date))
}

actual fun formatNativeClockHourMinute(hour24: Int, minute: Int, language: AppLanguage): String {
    val cal = NSCalendar.currentCalendar
    val comps = NSDateComponents().apply {
        year = 2026
        month = 1
        day = 1
        hour = hour24.coerceIn(0, 23).toLong()
        this.minute = minute.coerceIn(0, 59).toLong()
        second = 0
    }
    val date = cal.dateFromComponents(comps) ?: NSDate()
    val millis = (date.timeIntervalSince1970 * 1000.0).toLong()
    return formatNativeTime(millis, language)
}

actual fun formatNativeDecimal(value: Double, decimals: Int, language: AppLanguage): String {
    val key = "${language.bcp47Tag}_dec_$decimals"
    val fmt = iosNumberFormatterCache.getOrPut(key) {
        NSNumberFormatter().apply {
            locale = buildIosLocale(language)
            numberStyle = NSNumberFormatterDecimalStyle
            minimumFractionDigits = decimals.coerceAtLeast(0).toULong()
            maximumFractionDigits = decimals.coerceAtLeast(0).toULong()
        }
    }
    return normalizeToAsciiDigits(fmt.stringFromNumber(NSNumber.numberWithDouble(value)) ?: value.toString())
}

actual fun formatNativeInt(value: Long, language: AppLanguage): String {
    val key = "${language.bcp47Tag}_int"
    val fmt = iosNumberFormatterCache.getOrPut(key) {
        NSNumberFormatter().apply {
            locale = buildIosLocale(language)
            numberStyle = NSNumberFormatterDecimalStyle
            maximumFractionDigits = 0uL
        }
    }
    return normalizeToAsciiDigits(fmt.stringFromNumber(NSNumber.numberWithLongLong(value)) ?: value.toString())
}
