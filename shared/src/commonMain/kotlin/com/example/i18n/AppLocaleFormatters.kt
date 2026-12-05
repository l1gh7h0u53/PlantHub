package com.example.i18n

/**
 * Multiplatform locale detection, locale-sensitive alphabetical collation,
 * and native date/time/decimal formatting preserving standard Western 0–9 digits
 * across all writing systems (including Arabic, Persian, Bengali, Hindi, and Thai).
 */
expect fun detectDeviceAppLanguage(): AppLanguage

/**
 * Sorts [languages] alphabetically according to the collation rules of [activeLanguage]
 * using each entry's localized display name from [nameProvider].
 */
expect fun sortLanguagesAlphabetically(
    languages: List<AppLanguage>,
    activeLanguage: AppLanguage,
    nameProvider: (AppLanguage) -> String
): List<AppLanguage>

/** Formats a calendar date in the active locale using standard 0–9 digits (e.g., "Thu, Oct 25, 2026"). */
expect fun formatNativeDate(epochMillis: Long, language: AppLanguage): String

/** Formats a compact month + day date badge in the active locale using standard 0–9 digits. */
expect fun formatNativeShortDate(epochMillis: Long, language: AppLanguage): String

/** Formats a combined date & 12h/24h time stamp in the active locale with 0–9 digits. */
expect fun formatNativeDateTime(epochMillis: Long, language: AppLanguage): String

/** Formats an epoch timestamp to the active locale's 12h or 24h clock format with 0–9 digits. */
expect fun formatNativeTime(epochMillis: Long, language: AppLanguage): String

/** Formats an hour-of-day (0..23) and minute (0..59) in the active locale's 12h or 24h clock with 0–9 digits. */
expect fun formatNativeClockHourMinute(hour24: Int, minute: Int, language: AppLanguage): String

/** Formats a decimal number using the active locale's decimal separator while enforcing 0–9 digits. */
expect fun formatNativeDecimal(value: Double, decimals: Int, language: AppLanguage): String

/** Formats an integer value with 0–9 digits cleanly across all locales. */
expect fun formatNativeInt(value: Long, language: AppLanguage): String

/**
 * Normalizes any Unicode script numeral characters (Arabic-Indic, Eastern Arabic/Persian,
 * Devanagari, Bengali, Thai) into standard Western ASCII `0–9` digits while leaving
 * localized month names, AM/PM tokens, and punctuation untouched.
 */
fun normalizeToAsciiDigits(input: String): String {
    var hasNonAsciiDigit = false
    for (ch in input) {
        if (isNonAsciiScriptDigit(ch)) {
            hasNonAsciiDigit = true
            break
        }
    }
    if (!hasNonAsciiDigit) return input

    val sb = StringBuilder(input.length)
    for (ch in input) {
        sb.append(mapScriptDigitToAscii(ch))
    }
    return sb.toString()
}

private fun isNonAsciiScriptDigit(ch: Char): Boolean {
    return ch in '\u0660'..'\u0669' ||
        ch in '\u06F0'..'\u06F9' ||
        ch in '\u0966'..'\u096F' ||
        ch in '\u09E6'..'\u09EF' ||
        ch in '\u0E50'..'\u0E59'
}

private fun mapScriptDigitToAscii(ch: Char): Char {
    return when (ch) {
        in '\u0660'..'\u0669' -> ('0'.code + (ch.code - 0x0660)).toChar()
        in '\u06F0'..'\u06F9' -> ('0'.code + (ch.code - 0x06F0)).toChar()
        in '\u0966'..'\u096F' -> ('0'.code + (ch.code - 0x0966)).toChar()
        in '\u09E6'..'\u09EF' -> ('0'.code + (ch.code - 0x09E6)).toChar()
        in '\u0E50'..'\u0E59' -> ('0'.code + (ch.code - 0x0E50)).toChar()
        else -> ch
    }
}
