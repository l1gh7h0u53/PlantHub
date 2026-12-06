/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example.i18n

/**
 * Supported PlantHub localization languages covering Latin, Extended Latin, Cyrillic,
 * RTL Arabic/Persian, Indic, Thai, and CJK writing systems.
 *
 * Yes, a home-grown plant tracker apparently needed 28 full languages instead of stopping at
 * English like a sensible side project. Yet here we are, maintaining script directionality and
 * regional clock habits for all of them.
 *
 * Each entry provides:
 * - [bcp47Tag]: Canonical IETF BCP-47 language tag used for ICU locale formatting & collation.
 * - [nativeName]: Native autonym written in the language's own script (zero flag emojis, because flags are countries, not languages).
 * - [isRtl]: Enables right-to-left Compose layout mirroring ([androidx.compose.ui.unit.LayoutDirection.Rtl]).
 * - [prefers24Hour]: Default 12h vs 24h clock preference aligned with regional reality.
 */
enum class AppLanguage(
    val bcp47Tag: String,
    val nativeName: String,
    val isRtl: Boolean = false,
    val prefers24Hour: Boolean = true
) {
    ARABIC("ar", "العربية", isRtl = true, prefers24Hour = false),
    BENGALI("bn", "বাংলা", isRtl = false, prefers24Hour = false),
    CHINESE_SIMPLIFIED("zh-Hans", "简体中文", isRtl = false, prefers24Hour = true),
    CHINESE_TRADITIONAL("zh-Hant", "繁體中文", isRtl = false, prefers24Hour = true),
    CZECH("cs", "Čeština", isRtl = false, prefers24Hour = true),
    DANISH("da", "Dansk", isRtl = false, prefers24Hour = true),
    DUTCH("nl", "Nederlands", isRtl = false, prefers24Hour = true),
    ENGLISH("en", "English", isRtl = false, prefers24Hour = false),
    FILIPINO("fil", "Filipino (Tagalog)", isRtl = false, prefers24Hour = false),
    FINNISH("fi", "Suomi", isRtl = false, prefers24Hour = true),
    FRENCH("fr", "Français", isRtl = false, prefers24Hour = true),
    GERMAN("de", "Deutsch", isRtl = false, prefers24Hour = true),
    HINDI("hi", "हिन्दी", isRtl = false, prefers24Hour = false),
    ICELANDIC("is", "Íslenska", isRtl = false, prefers24Hour = true),
    ITALIAN("it", "Italiano", isRtl = false, prefers24Hour = true),
    JAPANESE("ja", "日本語", isRtl = false, prefers24Hour = true),
    KOREAN("ko", "한국어", isRtl = false, prefers24Hour = false),
    NORWEGIAN("nb", "Norsk (Bokmål)", isRtl = false, prefers24Hour = true),
    PERSIAN("fa", "فارسی", isRtl = true, prefers24Hour = true),
    POLISH("pl", "Polski", isRtl = false, prefers24Hour = true),
    PORTUGUESE("pt", "Português", isRtl = false, prefers24Hour = true),
    RUSSIAN("ru", "Русский", isRtl = false, prefers24Hour = true),
    SPANISH("es", "Español", isRtl = false, prefers24Hour = true),
    SWEDISH("sv", "Svenska", isRtl = false, prefers24Hour = true),
    THAI("th", "ไทย", isRtl = false, prefers24Hour = true),
    TURKISH("tr", "Türkçe", isRtl = false, prefers24Hour = true),
    UKRAINIAN("uk", "Українська", isRtl = false, prefers24Hour = true),
    VIETNAMESE("vi", "Tiếng Việt", isRtl = false, prefers24Hour = true);

    companion object {
        /**
         * Resolves a persisted SharedPreferences key (`bcp47Tag` or enum `name`) to [AppLanguage],
         * returning `null` if unset or corrupted so the caller can fall back to whatever locale the OS claims it is in.
         */
        fun fromPersistedKey(key: String?): AppLanguage? {
            if (key.isNullOrBlank()) return null
            val trimmed = key.trim()
            return entries.firstOrNull {
                it.name.equals(trimmed, ignoreCase = true) ||
                    it.bcp47Tag.equals(trimmed, ignoreCase = true)
            }
        }

        /**
         * Matches a host OS BCP-47 locale tag or POSIX locale identifier (e.g. `zh_TW`, `tl-PH`, `nb-NO`,
         * `ar-SA`, `fa-IR`, `en_US`) to the closest supported [AppLanguage], shrugging and defaulting
         * to [ENGLISH] when an exotic subtag shows up uninvited.
         */
        fun fromLocaleTag(rawTag: String?): AppLanguage {
            if (rawTag.isNullOrBlank()) return ENGLISH
            val normalized = rawTag.trim().replace('_', '-').lowercase()
            val subtags = normalized.split('-').filter { it.isNotBlank() }
            if (subtags.isEmpty()) return ENGLISH

            val baseLang = subtags[0]
            if (baseLang == "zh") {
                val hasTraditionalHint = subtags.any { tag ->
                    tag == "hant" || tag == "tw" || tag == "hk" || tag == "mo"
                }
                return if (hasTraditionalHint) CHINESE_TRADITIONAL else CHINESE_SIMPLIFIED
            }

            return when (baseLang) {
                "ar" -> ARABIC
                "bn" -> BENGALI
                "cs" -> CZECH
                "da" -> DANISH
                "nl" -> DUTCH
                "en" -> ENGLISH
                "fil", "tl" -> FILIPINO
                "fi" -> FINNISH
                "fr" -> FRENCH
                "de" -> GERMAN
                "hi" -> HINDI
                "is" -> ICELANDIC
                "it" -> ITALIAN
                "ja" -> JAPANESE
                "ko" -> KOREAN
                "nb", "nn", "no" -> NORWEGIAN
                "fa" -> PERSIAN
                "pl" -> POLISH
                "pt" -> PORTUGUESE
                "ru" -> RUSSIAN
                "es" -> SPANISH
                "sv" -> SWEDISH
                "th" -> THAI
                "tr" -> TURKISH
                "uk" -> UKRAINIAN
                "vi" -> VIETNAMESE
                else -> ENGLISH
            }
        }
    }
}
