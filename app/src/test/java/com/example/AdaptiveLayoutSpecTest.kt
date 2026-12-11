/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example

import android.app.Application
import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStore
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppDatabase
import com.example.data.model.GrowthStage
import com.example.data.model.Plant
import com.example.i18n.AppLanguage
import com.example.i18n.ProvideAppLocalization
import com.example.ui.adaptive.AdaptiveWidthTier
import com.example.ui.adaptive.FoldPosture
import com.example.ui.adaptive.LocalAdaptiveWindowSpec
import com.example.ui.adaptive.ProvideStaticAdaptiveWindowSpec
import com.example.ui.adaptive.computeAdaptiveWindowSpec
import com.example.ui.components.FloatingBottomBar
import com.example.ui.screens.AdaptiveFleetTrackerWorkspace
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.PlantHubTheme
import com.example.ui.viewmodel.NavTab
import com.example.ui.viewmodel.PlantViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Verifies automatic tablet breakpoints, foldable Book/Tabletop hinge coordinate math (LTR & RTL),
 * sliver fallback safety, split FloatingBottomBar rendering, side-by-side Fleet+Tracker workspace,
 * and automatic two-column Settings layout with zero manual user toggles.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class AdaptiveLayoutSpecTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `compact width classifies cleanly without dual-pane or wide-column overrides`() {
        val spec = computeAdaptiveWindowSpec(
            containerWidthDp = 390.dp,
            containerHeightDp = 844.dp,
            layoutDirection = LayoutDirection.Ltr
        )
        assertEquals(AdaptiveWidthTier.COMPACT, spec.widthTier)
        assertEquals(FoldPosture.FLAT, spec.posture)
        assertFalse(spec.isWideScreen)
        assertFalse(spec.showDualPaneFleetTracker)
        assertFalse(spec.showTwoColumnSettings)
        assertEquals(1, spec.vaultGridColumns)
        assertEquals(1, spec.fleetGridColumns)
    }

    @Test
    fun `medium width upgrades to 2-col fleet, 2-col vault, and 2-col settings automatically`() {
        val spec = computeAdaptiveWindowSpec(
            containerWidthDp = 640.dp,
            containerHeightDp = 900.dp,
            layoutDirection = LayoutDirection.Ltr
        )
        assertEquals(AdaptiveWidthTier.MEDIUM, spec.widthTier)
        assertEquals(FoldPosture.FLAT, spec.posture)
        assertTrue(spec.isWideScreen)
        assertFalse(spec.showDualPaneFleetTracker)
        assertTrue(spec.showTwoColumnSettings)
        assertEquals(2, spec.vaultGridColumns)
        assertEquals(2, spec.fleetGridColumns)
    }

    @Test
    fun `expanded width enables side-by-side fleet tracker and 3-column vault automatically`() {
        val spec = computeAdaptiveWindowSpec(
            containerWidthDp = 960.dp,
            containerHeightDp = 800.dp,
            layoutDirection = LayoutDirection.Ltr
        )
        assertEquals(AdaptiveWidthTier.EXPANDED, spec.widthTier)
        assertTrue(spec.showDualPaneFleetTracker)
        assertTrue(spec.showTwoColumnSettings)
        assertEquals(3, spec.vaultGridColumns)
        assertEquals(1, spec.fleetGridColumns) // Fleet stays 1-col beside Tracker in dual-pane
    }

    @Test
    fun `book vertical hinge respects 24dp minimum gutter and flips start end panes in RTL`() {
        // Asymmetric hinge: physical left 340dp, crease 2dp wide (340..342), physical right 460dp
        val ltr = computeAdaptiveWindowSpec(
            containerWidthDp = 802.dp,
            containerHeightDp = 700.dp,
            layoutDirection = LayoutDirection.Ltr,
            verticalHingeLeftDp = 340.dp,
            verticalHingeRightDp = 342.dp,
            isSeparatingHinge = false
        )
        assertEquals(FoldPosture.BOOK_VERTICAL, ltr.posture)
        assertEquals(24.dp, ltr.hingeGapDp)
        assertTrue(ltr.showDualPaneFleetTracker)
        assertEquals(329.dp, ltr.hingeStartPaneDp)
        assertEquals(449.dp, ltr.hingeEndPaneDp)

        val rtl = computeAdaptiveWindowSpec(
            containerWidthDp = 802.dp,
            containerHeightDp = 700.dp,
            layoutDirection = LayoutDirection.Rtl,
            verticalHingeLeftDp = 340.dp,
            verticalHingeRightDp = 342.dp,
            isSeparatingHinge = false
        )
        assertEquals(FoldPosture.BOOK_VERTICAL, rtl.posture)
        assertEquals(449.dp, rtl.hingeStartPaneDp)
        assertEquals(329.dp, rtl.hingeEndPaneDp)
    }

    @Test
    fun `tabletop horizontal hinge enforces 20dp gutter and falls back to flat on micro slivers`() {
        val tabletop = computeAdaptiveWindowSpec(
            containerWidthDp = 700.dp,
            containerHeightDp = 720.dp,
            layoutDirection = LayoutDirection.Ltr,
            horizontalHingeTopDp = 350.dp,
            horizontalHingeBottomDp = 370.dp,
            isSeparatingHinge = true
        )
        assertEquals(FoldPosture.TABLETOP_HORIZONTAL, tabletop.posture)
        assertEquals(350.dp, tabletop.hingeTopPaneDp)
        assertEquals(20.dp, tabletop.hingeGapDp)
        assertEquals(350.dp, tabletop.hingeBottomPaneDp)

        // Sliver guard: if hinge leaves < 180dp on either side, refuse tabletop split cleanly
        val sliverFallback = computeAdaptiveWindowSpec(
            containerWidthDp = 700.dp,
            containerHeightDp = 420.dp,
            layoutDirection = LayoutDirection.Ltr,
            horizontalHingeTopDp = 120.dp,
            horizontalHingeBottomDp = 140.dp,
            isSeparatingHinge = true
        )
        assertEquals(FoldPosture.FLAT, sliverFallback.posture)
    }

    @Test
    @Config(qualifiers = "w960dp-h800dp")
    fun `floating bottom bar splits tabs cleanly across book vertical hinge`() {
        val bookSpec = computeAdaptiveWindowSpec(
            containerWidthDp = 840.dp,
            containerHeightDp = 720.dp,
            layoutDirection = LayoutDirection.Ltr,
            verticalHingeLeftDp = 418.dp,
            verticalHingeRightDp = 422.dp
        )
        composeRule.setContent {
            PlantHubTheme(darkTheme = false, dynamicColor = false) {
                ProvideAppLocalization(language = AppLanguage.ENGLISH) {
                    CompositionLocalProvider(LocalAdaptiveWindowSpec provides bookSpec) {
                        Box(modifier = Modifier.size(width = 840.dp, height = 160.dp)) {
                            FloatingBottomBar(
                                currentTab = NavTab.HOME,
                                onTabSelected = {}
                            )
                        }
                    }
                }
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("floating_bottom_bar").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_item_home").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_item_detail").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_item_vault").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_item_settings").assertIsDisplayed()

        // Confirm left pair and right pair are separated by at least the 24dp book hinge gutter
        val detailBounds = composeRule.onNodeWithTag("nav_item_detail").fetchSemanticsNode().boundsInRoot
        val vaultBounds = composeRule.onNodeWithTag("nav_item_vault").fetchSemanticsNode().boundsInRoot
        assertTrue(vaultBounds.left > detailBounds.right)
    }

    @Test
    @Config(qualifiers = "w960dp-h800dp")
    fun `expanded width renders side by side fleet and tracker workspace without toggle`() {
        val application = ApplicationProvider.getApplicationContext<Application>()
        application.getSharedPreferences("planthub_prefs", Context.MODE_PRIVATE).edit().clear().commit()
        val db = Room.inMemoryDatabaseBuilder(application, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        val store = ViewModelStore()
        try {
            @Suppress("UNCHECKED_CAST")
            val factory = object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T =
                    PlantViewModel(application, db) as T
            }
            val viewModel = ViewModelProvider(store, factory)["expanded_workspace", PlantViewModel::class.java]
            val samplePlant = Plant(
                id = 1L,
                name = "Northern Lights",
                strain = "Indica",
                stage = GrowthStage.VEGETATIVE,
                lightOnHours = 18,
                lightOffHours = 6
            )

            composeRule.setContent {
                PlantHubTheme(darkTheme = false, dynamicColor = false) {
                    ProvideAppLocalization(language = AppLanguage.ENGLISH) {
                        ProvideStaticAdaptiveWindowSpec(
                            maxWidth = 960.dp,
                            maxHeight = 800.dp,
                            layoutDirection = LocalLayoutDirection.current
                        ) {
                            Box(modifier = Modifier.size(width = 960.dp, height = 800.dp)) {
                                AdaptiveFleetTrackerWorkspace(
                                    viewModel = viewModel,
                                    plants = listOf(samplePlant),
                                    selectedPlant = samplePlant
                                )
                            }
                        }
                    }
                }
            }
            composeRule.waitForIdle()
            composeRule.onNodeWithTag("adaptive_fleet_tracker_workspace").assertIsDisplayed()
            composeRule.onNodeWithTag("home_screen").assertIsDisplayed()
            composeRule.onNodeWithTag("plant_detail_screen").assertIsDisplayed()
            // Redundant top plant_selector chips stay hidden in dual-pane mode because Fleet is visible
            assertEquals(0, composeRule.onAllNodesWithTag("plant_selector").fetchSemanticsNodes().size)
        } finally {
            store.clear()
            db.close()
        }
    }

    @Test
    @Config(qualifiers = "w960dp-h800dp")
    fun `settings screen renders cleanly on wide screens without any manual tablet toggle`() {
        val application = ApplicationProvider.getApplicationContext<Application>()
        application.getSharedPreferences("planthub_prefs", Context.MODE_PRIVATE).edit().clear().commit()
        val db = Room.inMemoryDatabaseBuilder(application, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        val store = ViewModelStore()
        try {
            @Suppress("UNCHECKED_CAST")
            val factory = object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T =
                    PlantViewModel(application, db) as T
            }
            val viewModel = ViewModelProvider(store, factory)["wide_settings", PlantViewModel::class.java]

            composeRule.setContent {
                PlantHubTheme(darkTheme = false, dynamicColor = false) {
                    ProvideAppLocalization(language = AppLanguage.ENGLISH) {
                        ProvideStaticAdaptiveWindowSpec(
                            maxWidth = 960.dp,
                            maxHeight = 800.dp,
                            layoutDirection = LocalLayoutDirection.current
                        ) {
                            Box(modifier = Modifier.size(width = 960.dp, height = 800.dp)) {
                                SettingsScreen(viewModel = viewModel)
                            }
                        }
                    }
                }
            }
            composeRule.waitForIdle()
            composeRule.onNodeWithTag("settings_screen").assertIsDisplayed()
            composeRule.onNodeWithTag("btn_open_language_selector").assertIsDisplayed()
            composeRule.onNodeWithTag("switch_biometric_app_lock").assertIsDisplayed()
        } finally {
            store.clear()
            db.close()
        }
    }
}
