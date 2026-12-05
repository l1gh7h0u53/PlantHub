package com.example

import android.app.Application
import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppDatabase
import com.example.i18n.AppLanguage
import com.example.i18n.AppStringsRegistry
import com.example.i18n.LocalAppLanguage
import com.example.i18n.ProvideAppLocalization
import com.example.i18n.formatNativeClockHourMinute
import com.example.i18n.formatNativeDate
import com.example.i18n.formatNativeDateTime
import com.example.i18n.formatNativeDecimal
import com.example.i18n.formatNativeInt
import com.example.i18n.formatNativeShortDate
import com.example.i18n.formatNativeTime
import com.example.i18n.sortLanguagesAlphabetically
import com.example.ui.screens.LanguageSelectorScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.PlantHubTheme
import com.example.ui.viewmodel.PlantViewModel
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.text.Collator
import java.util.Locale

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class I18nLocalizationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private lateinit var context: Context
    private lateinit var database: AppDatabase

    private val flagEmojiRegex = Regex("[\uD83C][\uDDE6-\uDDFF]")
    private val nonAsciiDigitRegex = Regex("[\\u0660-\\u0669\\u06F0-\\u06F9\\u0966-\\u096F\\u09E6-\\u09EF\\u0E50-\\u0E59]")

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        context.getSharedPreferences("planthub_prefs", Context.MODE_PRIVATE).edit().clear().commit()
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun `all 28 language packs are complete and contain zero flag emojis`() {
        val allPacks = AppStringsRegistry.all()
        assertEquals(28, AppLanguage.entries.size)
        assertEquals(28, allPacks.size)

        val expectedVersions = listOf(
            "v1.9.0", "v1.8.0", "v1.7", "v1.6.1", "v1.6", "v1.5",
            "v1.4", "v1.3", "v1.2", "v1.0", "v0.9", "v0.8"
        )

        for (pack in allPacks) {
            val langTag = pack.language.bcp47Tag
            assertTrue("$langTag appName blank", pack.common.appName.isNotBlank())
            assertTrue("$langTag nav.plants blank", pack.nav.plants.isNotBlank())
            assertTrue("$langTag settings.title blank", pack.settings.title.isNotBlank())
            assertTrue("$langTag languageSelector.title blank", pack.languageSelector.title.isNotBlank())
            assertTrue("$langTag notifications.careChannelName blank", pack.notifications.careChannelName.isNotBlank())
            assertTrue("$langTag export.bannerTitle blank", pack.export.bannerTitle.isNotBlank())
            assertTrue("$langTag backupErrors.fileEmpty blank", pack.backupErrors.fileEmpty.isNotBlank())

            assertEquals("$langTag tour steps count", 4, pack.tour.steps.size)
            assertEquals("$langTag privacy cards count", 5, pack.privacy.cards.size)
            assertEquals("$langTag substrates count", 7, pack.domain.substrates.size)
            assertEquals("$langTag release count", 12, pack.changelog.releases.size)
            assertEquals(
                "$langTag release versions mismatch",
                expectedVersions,
                pack.changelog.releases.map { it.version }
            )

            // Every pack must have localized display names for all 28 languages with zero flag emojis
            assertEquals("$langTag languageNames size", 28, pack.languageNames.size)
            for (target in AppLanguage.entries) {
                val localizedName = pack.languageName(target)
                assertTrue("$langTag missing display name for ${target.bcp47Tag}", localizedName.isNotBlank())
                assertFalse(
                    "$langTag contains flag emoji in ${target.bcp47Tag} name: $localizedName",
                    flagEmojiRegex.containsMatchIn(localizedName)
                )
            }

            // Ensure no flag emojis slipped into tours, privacy disclosures, or changelog entries
            pack.tour.steps.forEach { step ->
                assertFalse(flagEmojiRegex.containsMatchIn(step.title))
                assertFalse(flagEmojiRegex.containsMatchIn(step.subtitle))
                assertFalse(flagEmojiRegex.containsMatchIn(step.friendlyIntro))
                assertFalse(flagEmojiRegex.containsMatchIn(step.technicalIntro))
            }
            pack.privacy.cards.forEach { card ->
                assertFalse(flagEmojiRegex.containsMatchIn(card.badge))
                assertFalse(flagEmojiRegex.containsMatchIn(card.title))
                assertFalse(flagEmojiRegex.containsMatchIn(card.description))
            }
            pack.changelog.releases.forEach { rel ->
                assertFalse(flagEmojiRegex.containsMatchIn(rel.releaseTitle))
                assertFalse(flagEmojiRegex.containsMatchIn(rel.architecturalSummary))
                rel.highlights.forEach { h ->
                    assertFalse(flagEmojiRegex.containsMatchIn(h.title))
                    assertFalse(flagEmojiRegex.containsMatchIn(h.description))
                }
            }
        }
    }

    @Test
    fun `RTL flags, 24h defaults, locale tags, and persisted keys resolve accurately`() {
        for (lang in AppLanguage.entries) {
            val expectedRtl = lang == AppLanguage.ARABIC || lang == AppLanguage.PERSIAN
            assertEquals("RTL mismatch for ${lang.bcp47Tag}", expectedRtl, lang.isRtl)
        }
        assertFalse(AppLanguage.ENGLISH.prefers24Hour)
        assertFalse(AppLanguage.ARABIC.prefers24Hour)
        assertTrue(AppLanguage.PERSIAN.prefers24Hour)
        assertTrue(AppLanguage.GERMAN.prefers24Hour)

        assertEquals(AppLanguage.CHINESE_TRADITIONAL, AppLanguage.fromLocaleTag("zh_TW"))
        assertEquals(AppLanguage.CHINESE_TRADITIONAL, AppLanguage.fromLocaleTag("zh-Hant-HK"))
        assertEquals(AppLanguage.CHINESE_SIMPLIFIED, AppLanguage.fromLocaleTag("zh-CN"))
        assertEquals(AppLanguage.FILIPINO, AppLanguage.fromLocaleTag("tl-PH"))
        assertEquals(AppLanguage.FILIPINO, AppLanguage.fromLocaleTag("fil"))
        assertEquals(AppLanguage.NORWEGIAN, AppLanguage.fromLocaleTag("nb-NO"))
        assertEquals(AppLanguage.NORWEGIAN, AppLanguage.fromLocaleTag("nn"))
        assertEquals(AppLanguage.ARABIC, AppLanguage.fromLocaleTag("ar-SA"))
        assertEquals(AppLanguage.PERSIAN, AppLanguage.fromLocaleTag("fa-IR"))
        assertEquals(AppLanguage.ENGLISH, AppLanguage.fromLocaleTag("en-US"))
        assertEquals(AppLanguage.ENGLISH, AppLanguage.fromLocaleTag("zz-UNKNOWN"))

        assertEquals(AppLanguage.PERSIAN, AppLanguage.fromPersistedKey("fa"))
        assertEquals(AppLanguage.CHINESE_TRADITIONAL, AppLanguage.fromPersistedKey("CHINESE_TRADITIONAL"))
        assertNull(AppLanguage.fromPersistedKey(""))
        assertNull(AppLanguage.fromPersistedKey("nonexistent"))
    }

    @Test
    fun `languages sort alphabetically under active locale collation`() {
        val locales = listOf(
            AppLanguage.ENGLISH,
            AppLanguage.ARABIC,
            AppLanguage.JAPANESE,
            AppLanguage.SPANISH,
            AppLanguage.TURKISH
        )
        for (active in locales) {
            val pack = AppStringsRegistry.forLanguage(active)
            val sorted = sortLanguagesAlphabetically(
                languages = AppLanguage.entries,
                activeLanguage = active,
                nameProvider = { pack.languageName(it) }
            )
            assertEquals(28, sorted.size)

            val collator = Collator.getInstance(Locale.forLanguageTag(active.bcp47Tag)).apply {
                strength = Collator.PRIMARY
            }
            val names = sorted.map { pack.languageName(it) }
            for (i in 0 until names.size - 1) {
                assertTrue(
                    "Out of order under ${active.bcp47Tag}: '${names[i]}' > '${names[i + 1]}'",
                    collator.compare(names[i], names[i + 1]) <= 0
                )
            }
        }
    }

    @Test
    fun `native date, time, decimal, and integer formatters enforce ASCII 0-9 digits`() {
        val sampleEpoch = 1_780_000_000_000L
        val targetLanguages = listOf(
            AppLanguage.ARABIC,
            AppLanguage.PERSIAN,
            AppLanguage.BENGALI,
            AppLanguage.HINDI,
            AppLanguage.THAI,
            AppLanguage.GERMAN,
            AppLanguage.ENGLISH
        )

        for (lang in targetLanguages) {
            val outputs = listOf(
                formatNativeDate(sampleEpoch, lang),
                formatNativeShortDate(sampleEpoch, lang),
                formatNativeDateTime(sampleEpoch, lang),
                formatNativeTime(sampleEpoch, lang),
                formatNativeClockHourMinute(18, 5, lang),
                formatNativeDecimal(6.45, 2, lang),
                formatNativeInt(2026L, lang)
            )
            for (out in outputs) {
                assertTrue("Formatter returned blank for ${lang.bcp47Tag}", out.isNotBlank())
                assertFalse(
                    "Non-ASCII script digits leaked for ${lang.bcp47Tag}: '$out'",
                    nonAsciiDigitRegex.containsMatchIn(out)
                )
            }
            assertEquals("42", formatNativeInt(42L, lang))
            assertEquals("2026", formatNativeInt(2026L, lang).filter { it.isDigit() })
        }
        assertTrue(formatNativeDecimal(6.4, 1, AppLanguage.GERMAN).contains(","))
        assertTrue(formatNativeDecimal(6.4, 1, AppLanguage.ENGLISH).contains("."))
    }

    @Test
    fun `Settings pill above Alerts opens selector, switches to Arabic RTL live, and keeps A11Y silent`() {
        val application = ApplicationProvider.getApplicationContext<Application>()
        val viewModel = PlantViewModel(application, database)
        viewModel.setAppLanguage(AppLanguage.ENGLISH)

        var observedLayoutDirection: LayoutDirection? = null
        var observedLanguage: AppLanguage? = null
        var showSelector by mutableStateOf(false)

        composeTestRule.setContent {
            var activeLang by remember { mutableStateOf(AppLanguage.ENGLISH) }
            PlantHubTheme(darkTheme = true, dynamicColor = false) {
                ProvideAppLocalization(language = activeLang) {
                    observedLayoutDirection = LocalLayoutDirection.current
                    observedLanguage = LocalAppLanguage.current

                    Box(modifier = Modifier.size(411.dp, 960.dp)) {
                        SettingsScreen(
                            viewModel = viewModel,
                            onOpenLanguageSelector = { showSelector = true }
                        )

                        if (showSelector) {
                            LanguageSelectorScreen(
                                onSelectLanguage = { selected ->
                                    activeLang = selected
                                    viewModel.setAppLanguage(selected)
                                },
                                onClose = { showSelector = false }
                            )
                        }
                    }
                }
            }
        }

        composeTestRule.waitForIdle()
        assertEquals(LayoutDirection.Ltr, observedLayoutDirection)
        assertEquals(AppLanguage.ENGLISH, observedLanguage)

        // Scroll once so both the Language pill and Alerts & Alarms are in the same viewport
        composeTestRule.onNodeWithTag("settings_screen")
            .performScrollToNode(SemanticsMatcher.expectValue(SemanticsProperties.TestTag, "btn_alerts_enabled"))
        val pillBounds = composeTestRule.onNodeWithTag("btn_open_language_selector")
            .assertIsDisplayed()
            .fetchSemanticsNode()
            .boundsInRoot
        val alertsBounds = composeTestRule.onNodeWithTag("btn_alerts_enabled")
            .assertIsDisplayed()
            .fetchSemanticsNode()
            .boundsInRoot

        assertTrue(
            "Expected Language pill (${pillBounds.bottom}) above Alerts (${alertsBounds.top})",
            pillBounds.bottom <= alertsBounds.top
        )

        // Ensure OS A11Y auto-detection stays silent (no exposed Accessibility/Daltonizer UI toggle)
        assertTrue(composeTestRule.onAllNodesWithText("Daltonizer", substring = true, ignoreCase = true).fetchSemanticsNodes().isEmpty())
        assertTrue(composeTestRule.onAllNodesWithText("Colorblind", substring = true, ignoreCase = true).fetchSemanticsNodes().isEmpty())

        // Open full-screen Language Selector
        composeTestRule.onNodeWithTag("settings_screen")
            .performScrollToNode(SemanticsMatcher.expectValue(SemanticsProperties.TestTag, "btn_open_language_selector"))
        composeTestRule.onNodeWithTag("btn_open_language_selector").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("language_selector_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("input_language_search").assertIsDisplayed()

        // Verify zero exposed Accessibility rows inside Language Selector
        assertTrue(composeTestRule.onAllNodesWithText("Daltonizer", substring = true, ignoreCase = true).fetchSemanticsNodes().isEmpty())

        // Search and select Arabic -> verify instant switch + RTL layout direction with zero restart
        composeTestRule.onNodeWithTag("input_language_search").performTextInput("Arabic")
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("lang_item_ar").assertIsDisplayed().performClick()
        composeTestRule.waitForIdle()

        assertEquals(AppLanguage.ARABIC, observedLanguage)
        assertEquals(LayoutDirection.Rtl, observedLayoutDirection)
        assertEquals(0, composeTestRule.onAllNodesWithTag("language_selector_screen").fetchSemanticsNodes().size)

        // Verify Arabic Settings UI text rendered immediately
        val arabicStrings = AppStringsRegistry.forLanguage(AppLanguage.ARABIC)
        composeTestRule.onNodeWithTag("settings_screen")
            .performScrollToNode(SemanticsMatcher.expectValue(SemanticsProperties.TestTag, "btn_open_language_selector"))
        composeTestRule.onNodeWithText(arabicStrings.settings.languageTitle).assertIsDisplayed()

        // Re-open in Arabic and switch back to English via localized Arabic search
        composeTestRule.onNodeWithTag("btn_open_language_selector").performClick()
        composeTestRule.waitForIdle()
        val englishNameInArabic = arabicStrings.languageName(AppLanguage.ENGLISH)
        composeTestRule.onNodeWithTag("input_language_search").performTextInput(englishNameInArabic)
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("lang_item_en").assertIsDisplayed().performClick()
        composeTestRule.waitForIdle()

        assertEquals(AppLanguage.ENGLISH, observedLanguage)
        assertEquals(LayoutDirection.Ltr, observedLayoutDirection)
        composeTestRule.onNodeWithText("Language").assertIsDisplayed()
    }
}
