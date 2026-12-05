package com.example.i18n

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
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
 * Central registry mapping each [AppLanguage] to its lazily-initialized [AppStrings] bundle.
 */
object AppStringsRegistry {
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

    fun all(): List<AppStrings> = AppLanguage.entries.map(::forLanguage)
}

val LocalAppLanguage = staticCompositionLocalOf { AppLanguage.ENGLISH }

val LocalAppStrings = staticCompositionLocalOf<AppStrings> { EnglishStrings }

fun layoutDirectionFor(language: AppLanguage): LayoutDirection =
    if (language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

/**
 * Provides [LocalAppLanguage], [LocalAppStrings], and native RTL/LTR [LocalLayoutDirection]
 * to a Compose hierarchy so switching language updates all strings and layout direction immediately.
 */
@Composable
fun ProvideAppLocalization(
    language: AppLanguage,
    content: @Composable () -> Unit
) {
    val strings = AppStringsRegistry.forLanguage(language)
    val layoutDirection = layoutDirectionFor(language)
    CompositionLocalProvider(
        LocalAppLanguage provides language,
        LocalAppStrings provides strings,
        LocalLayoutDirection provides layoutDirection,
        content = content
    )
}
