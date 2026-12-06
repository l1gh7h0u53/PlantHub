/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.i18n

import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import com.example.i18n.locales.ArabicStrings
import com.example.i18n.locales.BengaliStrings
import com.example.i18n.locales.ChineseSimplifiedStrings
import com.example.i18n.locales.ChineseTraditionalStrings
import com.example.i18n.locales.CzechStrings
import com.example.i18n.locales.DanishStrings
import com.example.i18n.locales.DutchStrings
import com.example.i18n.locales.EnglishStrings
import com.example.i18n.locales.FilipinoStrings
import com.example.i18n.locales.FinnishStrings
import com.example.i18n.locales.FrenchStrings
import com.example.i18n.locales.GermanStrings
import com.example.i18n.locales.HindiStrings
import com.example.i18n.locales.IcelandicStrings
import com.example.i18n.locales.ItalianStrings
import com.example.i18n.locales.JapaneseStrings
import com.example.i18n.locales.KoreanStrings
import com.example.i18n.locales.NorwegianStrings
import com.example.i18n.locales.PersianStrings
import com.example.i18n.locales.PolishStrings
import com.example.i18n.locales.PortugueseStrings
import com.example.i18n.locales.RussianStrings
import com.example.i18n.locales.SpanishStrings
import com.example.i18n.locales.SwedishStrings
import com.example.i18n.locales.ThaiStrings
import com.example.i18n.locales.TurkishStrings
import com.example.i18n.locales.UkrainianStrings
import com.example.i18n.locales.VietnameseStrings

/**
 * Exhaustive registry mapping all 28 [AppLanguage] entries to their concrete [AppStrings] pack.
 * Every missing enum branch fails at compile time, which is about the only reliable safeguard
 * against forgetting a translation bundle at 2 AM.
 */
object AppStringsRegistry {
    /** Returns the strongly typed string table for [language]. */
    fun forLanguage(language: AppLanguage): AppStrings = when (language) {
        AppLanguage.ARABIC -> ArabicStrings
        AppLanguage.BENGALI -> BengaliStrings
        AppLanguage.CHINESE_SIMPLIFIED -> ChineseSimplifiedStrings
        AppLanguage.CHINESE_TRADITIONAL -> ChineseTraditionalStrings
        AppLanguage.CZECH -> CzechStrings
        AppLanguage.DANISH -> DanishStrings
        AppLanguage.DUTCH -> DutchStrings
        AppLanguage.ENGLISH -> EnglishStrings
        AppLanguage.FILIPINO -> FilipinoStrings
        AppLanguage.FINNISH -> FinnishStrings
        AppLanguage.FRENCH -> FrenchStrings
        AppLanguage.GERMAN -> GermanStrings
        AppLanguage.HINDI -> HindiStrings
        AppLanguage.ICELANDIC -> IcelandicStrings
        AppLanguage.ITALIAN -> ItalianStrings
        AppLanguage.JAPANESE -> JapaneseStrings
        AppLanguage.KOREAN -> KoreanStrings
        AppLanguage.NORWEGIAN -> NorwegianStrings
        AppLanguage.PERSIAN -> PersianStrings
        AppLanguage.POLISH -> PolishStrings
        AppLanguage.PORTUGUESE -> PortugueseStrings
        AppLanguage.RUSSIAN -> RussianStrings
        AppLanguage.SPANISH -> SpanishStrings
        AppLanguage.SWEDISH -> SwedishStrings
        AppLanguage.THAI -> ThaiStrings
        AppLanguage.TURKISH -> TurkishStrings
        AppLanguage.UKRAINIAN -> UkrainianStrings
        AppLanguage.VIETNAMESE -> VietnameseStrings
    }

    /** Materializes every supported language pack, mostly so unit tests can audit them all at once. */
    fun all(): List<AppStrings> = AppLanguage.entries.map(::forLanguage)
}

/** Active [AppLanguage] propagated down the Compose tree without restarting Activities. */
val LocalAppLanguage = staticCompositionLocalOf { AppLanguage.ENGLISH }

/** Active localized string tree defaulting to [EnglishStrings] for preview/test sanity. */
val LocalAppStrings = staticCompositionLocalOf<AppStrings> { EnglishStrings }

/** Resolves Compose [LayoutDirection] (`Rtl` for Arabic/Persian, `Ltr` otherwise). */
fun layoutDirectionFor(language: AppLanguage): LayoutDirection =
    if (language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

/**
 * Adjusts a [Typography] instance for genuine RTL typography:
 * - Resets positive/negative `letterSpacing` to `0.sp` because non-zero tracking breaks Arabic
 *   and Persian cursive ligatures on Skia/Android text renderers.
 * - Sets [TextDirection.ContentOrRtl] so paragraphs starting with digits or cultivar names still
 *   base-align and resolve weak punctuation properly in RTL mode.
 */
private fun Typography.toDirectionAwareTypography(isRtl: Boolean): Typography {
    if (!isRtl) return this
    fun TextStyle.rtlSafe(): TextStyle = copy(
        letterSpacing = 0.sp,
        textDirection = TextDirection.ContentOrRtl
    )
    return copy(
        displayLarge = displayLarge.rtlSafe(),
        displayMedium = displayMedium.rtlSafe(),
        displaySmall = displaySmall.rtlSafe(),
        headlineLarge = headlineLarge.rtlSafe(),
        headlineMedium = headlineMedium.rtlSafe(),
        headlineSmall = headlineSmall.rtlSafe(),
        titleLarge = titleLarge.rtlSafe(),
        titleMedium = titleMedium.rtlSafe(),
        titleSmall = titleSmall.rtlSafe(),
        bodyLarge = bodyLarge.rtlSafe(),
        bodyMedium = bodyMedium.rtlSafe(),
        bodySmall = bodySmall.rtlSafe(),
        labelLarge = labelLarge.rtlSafe(),
        labelMedium = labelMedium.rtlSafe(),
        labelSmall = labelSmall.rtlSafe()
    )
}

/**
 * Provides [LocalAppLanguage], [LocalAppStrings], native RTL/LTR [LocalLayoutDirection],
 * and cursive-safe RTL typography overrides to the entire Compose hierarchy so language switches
 * feel native rather than looking like someone blindly flipped left and right margins.
 */
@Composable
fun ProvideAppLocalization(
    language: AppLanguage,
    content: @Composable () -> Unit
) {
    val strings = AppStringsRegistry.forLanguage(language)
    val layoutDirection = layoutDirectionFor(language)
    val baseTypography = MaterialTheme.typography
    val adjustedTypography = remember(baseTypography, language.isRtl) {
        baseTypography.toDirectionAwareTypography(language.isRtl)
    }
    val baseTextStyle = LocalTextStyle.current
    val adjustedTextStyle = remember(baseTextStyle, language.isRtl) {
        if (language.isRtl) {
            baseTextStyle.copy(letterSpacing = 0.sp, textDirection = TextDirection.ContentOrRtl)
        } else {
            baseTextStyle
        }
    }

    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme,
        shapes = MaterialTheme.shapes,
        typography = adjustedTypography
    ) {
        CompositionLocalProvider(
            LocalAppLanguage provides language,
            LocalAppStrings provides strings,
            LocalLayoutDirection provides layoutDirection,
            LocalTextStyle provides adjustedTextStyle,
            content = content
        )
    }
}
