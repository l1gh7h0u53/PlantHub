/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.i18n

/**
 * Multiplatform contract for detecting the device locale, sorting languages with real
 * locale-sensitive collation, formatting dates/times/numbers without scrambling non-Latin
 * scripts, and wrapping mixed-direction telemetry so RTL interfaces don't turn "18h / 6h"
 * into abstract art.
 */
expect fun detectDeviceAppLanguage(): AppLanguage

/**
 * Sorts [languages] alphabetically using the collation rules of [activeLanguage] rather than
 * lazy ASCII codepoint order, because sorting "Čeština" or "日本語" by UTF-16 integer value
 * is how you summon angry bug reports.
 */
expect fun sortLanguagesAlphabetically(
    languages: List<AppLanguage>,
    activeLanguage: AppLanguage,
    nameProvider: (AppLanguage) -> String
): List<AppLanguage>

/**
 * Formats a calendar date in the active locale while stubbornly preserving standard 0–9 digits
 * across Arabic, Persian, Bengali, Hindi, and Thai so numbers stay legible everywhere.
 */
expect fun formatNativeDate(epochMillis: Long, language: AppLanguage): String

/**
 * Formats a compact month + day pill label in [language] using Western 0–9 digits.
 */
expect fun formatNativeShortDate(epochMillis: Long, language: AppLanguage): String

/**
 * Formats a combined date and locale-appropriate 12h/24h timestamp with 0–9 digits.
 */
expect fun formatNativeDateTime(epochMillis: Long, language: AppLanguage): String

/**
 * Formats an epoch timestamp to the active locale's 12h or 24h clock format with 0–9 digits.
 */
expect fun formatNativeTime(epochMillis: Long, language: AppLanguage): String

/**
 * Formats a wall-clock hour (`0..23`) and minute (`0..59`) in [language]'s 12h or 24h preference
 * without forcing every caller to build a throwaway `Calendar`.
 */
expect fun formatNativeClockHourMinute(hour24: Int, minute: Int, language: AppLanguage): String

/**
 * Formats a floating-point number with the active locale's decimal separator (comma vs. dot)
 * while enforcing 0–9 digits so pH 6.4 doesn't become unreadable telemetry.
 */
expect fun formatNativeDecimal(value: Double, decimals: Int, language: AppLanguage): String

/**
 * Formats an integer with the active locale's grouping rules and ASCII 0–9 digits.
 */
expect fun formatNativeInt(value: Long, language: AppLanguage): String

private const val LRI = "\u2066"
private const val FSI = "\u2068"
private const val PDI = "\u2069"

/**
 * Wraps an inherently left-to-right numeric/unit token (such as `"18h / 6h"`, `"+3.5d"`, or
 * `"06:15:00"`) inside Unicode Left-to-Right Isolate markers (`U+2066 ... U+2069`) when [language]
 * uses an RTL script.
 *
 * Why? Because the Unicode Bidirectional Algorithm loves flipping slashes, plus signs, and colons
 * around digits inside Arabic or Persian text. Leaving LTR strings completely untouched preserves
 * exact string equality in non-RTL locales.
 */
fun bidiIsolateLtr(text: String, language: AppLanguage): String {
    if (!language.isRtl || text.isEmpty()) return text
    return "$LRI$text$PDI"
}

/**
 * Wraps user-authored text (cultivar names, substrate labels, Latin strain tags) in Unicode
 * First-Strong Isolate markers (`U+2068 ... U+2069`) under RTL languages so mixed Latin/Arabic
 * strings stop stealing punctuation from neighboring RTL tokens.
 */
fun bidiIsolateAuto(text: String, language: AppLanguage): String {
    if (!language.isRtl || text.isEmpty()) return text
    return "$FSI$text$PDI"
}

/**
 * Normalizes any Unicode script numeral characters (Arabic-Indic, Eastern Arabic/Persian,
 * Devanagari, Bengali, Thai) into standard Western ASCII `0–9` digits while leaving
 * localized month names, AM/PM markers, and punctuation intact.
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

/**
 * Returns `true` when [ch] belongs to one of the five non-ASCII numeral blocks Java/Foundation
 * love injecting behind our back when handed an Arabic, Persian, Hindi, Bengali, or Thai locale.
 */
private fun isNonAsciiScriptDigit(ch: Char): Boolean {
    return ch in '\u0660'..'\u0669' ||
        ch in '\u06F0'..'\u06F9' ||
        ch in '\u0966'..'\u096F' ||
        ch in '\u09E6'..'\u09EF' ||
        ch in '\u0E50'..'\u0E59'
}

/**
 * Maps a single non-ASCII script digit back to `'0'..'9'` via direct codepoint offset math.
 */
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
