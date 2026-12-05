package com.example.i18n

/**
 * Supported PlantHub localization languages covering Latin, Extended Latin, Cyrillic,
 * RTL Arabic/Persian, Indic, Thai, and CJK writing systems.
 *
 * Each entry provides:
 * - [bcp47Tag]: Canonical IETF BCP-47 language tag used for ICU locale formatting & collation.
 * - [isRtl]: Enables right-to-left Compose layout mirroring ([androidx.compose.ui.unit.LayoutDirection.Rtl]).
 * - [prefers24Hour]: Default 12h vs 24h clock preference aligned with native regional conventions.
 */
enum class AppLanguage(
    val bcp47Tag: String,
    val isRtl: Boolean = false,
    val prefers24Hour: Boolean = true
) {
    ARABIC("ar", isRtl = true, prefers24Hour = false),
    BENGALI("bn", isRtl = false, prefers24Hour = false),
    CHINESE_SIMPLIFIED("zh-Hans", isRtl = false, prefers24Hour = true),
    CHINESE_TRADITIONAL("zh-Hant", isRtl = false, prefers24Hour = true),
    CZECH("cs", isRtl = false, prefers24Hour = true),
    DANISH("da", isRtl = false, prefers24Hour = true),
    DUTCH("nl", isRtl = false, prefers24Hour = true),
    ENGLISH("en", isRtl = false, prefers24Hour = false),
    FILIPINO("fil", isRtl = false, prefers24Hour = false),
    FINNISH("fi", isRtl = false, prefers24Hour = true),
    FRENCH("fr", isRtl = false, prefers24Hour = true),
    GERMAN("de", isRtl = false, prefers24Hour = true),
    HINDI("hi", isRtl = false, prefers24Hour = false),
    ICELANDIC("is", isRtl = false, prefers24Hour = true),
    ITALIAN("it", isRtl = false, prefers24Hour = true),
    JAPANESE("ja", isRtl = false, prefers24Hour = true),
    KOREAN("ko", isRtl = false, prefers24Hour = false),
    NORWEGIAN("nb", isRtl = false, prefers24Hour = true),
    PERSIAN("fa", isRtl = true, prefers24Hour = true),
    POLISH("pl", isRtl = false, prefers24Hour = true),
    PORTUGUESE("pt", isRtl = false, prefers24Hour = true),
    RUSSIAN("ru", isRtl = false, prefers24Hour = true),
    SPANISH("es", isRtl = false, prefers24Hour = true),
    SWEDISH("sv", isRtl = false, prefers24Hour = true),
    THAI("th", isRtl = false, prefers24Hour = true),
    TURKISH("tr", isRtl = false, prefers24Hour = true),
    UKRAINIAN("uk", isRtl = false, prefers24Hour = true),
    VIETNAMESE("vi", isRtl = false, prefers24Hour = true);

    companion object {
        /**
         * Resolves a persisted SharedPreferences key (`bcp47Tag` or enum `name`) to [AppLanguage],
         * returning `null` if unset or unrecognized so caller falls back to device locale detection.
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
         * `ar-SA`, `fa-IR`, `en_US`) to the closest supported [AppLanguage], defaulting to [ENGLISH].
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
