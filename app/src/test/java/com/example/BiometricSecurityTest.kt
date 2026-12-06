/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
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
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStore
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AppDatabase
import com.example.i18n.AppLanguage
import com.example.i18n.AppStringsRegistry
import com.example.i18n.ProvideAppLocalization
import com.example.ui.components.BiometricLockGate
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.PlantHubTheme
import com.example.ui.viewmodel.NavTab
import com.example.ui.viewmodel.PlantViewModel
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Verifies cold-boot locking, independent Vault locking, single-shot permission-dialog suppression,
 * and Compose barrier screens so private grow logs never leak before biometrics clear.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class BiometricSecurityTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private lateinit var context: Context
    private lateinit var application: Application
    private lateinit var database: AppDatabase
    private val viewModelStore = ViewModelStore()

    @Suppress("UNCHECKED_CAST")
    private fun createManagedViewModel(key: String): PlantViewModel {
        val factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return PlantViewModel(application, database) as T
            }
        }
        return ViewModelProvider(viewModelStore, factory)[key, PlantViewModel::class.java]
    }

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        application = context as Application
        context.getSharedPreferences("planthub_prefs", Context.MODE_PRIVATE).edit().clear().commit()
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
    }

    @After
    fun tearDown() {
        viewModelStore.clear()
        database.close()
    }

    /** Ensures cold ViewModel creation always locks enabled gates rather than trusting stale RAM flags. */
    @Test
    fun `biometric lock preferences persist and initialize cold sessions locked`() {
        val vm1 = createManagedViewModel("vm1_${System.nanoTime()}")
        assertFalse(vm1.biometricAppLockEnabled.value)
        assertFalse(vm1.biometricVaultLockEnabled.value)
        assertTrue(vm1.isAppUnlocked.value)
        assertTrue(vm1.isVaultUnlocked.value)

        vm1.setBiometricAppLockEnabled(true)
        vm1.setBiometricVaultLockEnabled(true)
        assertTrue(vm1.biometricAppLockEnabled.value)
        assertTrue(vm1.biometricVaultLockEnabled.value)

        // Fresh ViewModel simulates process restart: both gates must start locked
        val vm2 = createManagedViewModel("vm2_${System.nanoTime()}")
        assertTrue(vm2.biometricAppLockEnabled.value)
        assertTrue(vm2.biometricVaultLockEnabled.value)
        assertFalse(vm2.isAppUnlocked.value)
        assertFalse(vm2.isVaultUnlocked.value)

        vm2.markAppUnlocked()
        vm2.markVaultUnlocked()
        assertTrue(vm2.isAppUnlocked.value)
        assertTrue(vm2.isVaultUnlocked.value)

        // Locking only the Photo Vault leaves app unlocked
        vm2.lockVaultNow()
        assertTrue(vm2.isAppUnlocked.value)
        assertFalse(vm2.isVaultUnlocked.value)

        vm2.markVaultUnlocked()
        vm2.lockAllOnBackground()
        assertFalse(vm2.isAppUnlocked.value)
        assertFalse(vm2.isVaultUnlocked.value)

        // Single-shot background lock suppression guard
        assertFalse(vm2.consumeBackgroundLockSuppression())
        vm2.suppressNextBackgroundLock()
        assertTrue(vm2.consumeBackgroundLockSuppression())
        assertFalse(vm2.consumeBackgroundLockSuppression())
    }

    @Test
    fun `PlantHubApp blocks plant data when App Lock is active and blocks Photo Vault when Vault Lock is active`() {
        val viewModel = createManagedViewModel("vm_app_${System.nanoTime()}")
        viewModel.setAppLanguage(AppLanguage.ENGLISH)
        viewModel.setOnboardingCompleted(true)
        viewModel.setBiometricAppLockEnabled(true)
        viewModel.setBiometricVaultLockEnabled(true)
        viewModel.lockAllOnBackground()

        composeTestRule.setContent {
            PlantHubTheme(darkTheme = true, dynamicColor = false) {
                ProvideAppLocalization(language = AppLanguage.ENGLISH) {
                    PlantHubApp(viewModel = viewModel)
                }
            }
        }
        composeTestRule.waitForIdle()

        // App Lock screen renders; no plant dashboard or navigation bar is exposed
        composeTestRule.onNodeWithTag("biometric_app_lock_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("btn_unlock_biometrics").assertIsDisplayed()
        assertEquals(0, composeTestRule.onAllNodesWithTag("home_screen").fetchSemanticsNodes().size)

        // Unlocking App reveals Home screen, while Photo Vault remains locked independently
        composeTestRule.runOnIdle { viewModel.markAppUnlocked() }
        composeTestRule.waitForIdle()
        assertEquals(0, composeTestRule.onAllNodesWithTag("biometric_app_lock_screen").fetchSemanticsNodes().size)

        // Navigating to Vault shows the Vault biometric gate instead of PhotoVaultScreen
        composeTestRule.runOnIdle { viewModel.selectTab(NavTab.VAULT) }
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("biometric_vault_lock_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("btn_unlock_vault_biometrics").assertIsDisplayed()
        assertEquals(0, composeTestRule.onAllNodesWithTag("photo_vault_screen").fetchSemanticsNodes().size)

        // Unlocking Vault reveals PhotoVaultScreen
        composeTestRule.runOnIdle { viewModel.markVaultUnlocked() }
        composeTestRule.waitForIdle()
        assertEquals(0, composeTestRule.onAllNodesWithTag("biometric_vault_lock_screen").fetchSemanticsNodes().size)
    }

    @Test
    fun `BiometricLockGate renders localized labels, status message, and triggers unlock callback`() {
        val english = AppStringsRegistry.forLanguage(AppLanguage.ENGLISH).security
        var clickedCount = 0
        var errorMsg by mutableStateOf<String?>(english.authCancelledMessage)

        composeTestRule.setContent {
            PlantHubTheme(darkTheme = true, dynamicColor = false) {
                ProvideAppLocalization(language = AppLanguage.ENGLISH) {
                    BiometricLockGate(
                        title = english.lockScreenVaultTitle,
                        body = english.lockScreenVaultBody,
                        badgeText = english.protectedBadge,
                        unlockButtonText = english.unlockWithBiometricsBtn,
                        statusMessage = errorMsg,
                        containerTestTag = "biometric_vault_lock_screen",
                        unlockButtonTestTag = "btn_unlock_vault_biometrics",
                        onUnlockClick = { clickedCount++ }
                    )
                }
            }
        }
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithText(english.lockScreenVaultTitle).assertIsDisplayed()
        composeTestRule.onNodeWithText(english.authCancelledMessage).assertIsDisplayed()
        composeTestRule.onNodeWithTag("btn_unlock_vault_biometrics").performClick()
        assertEquals(1, clickedCount)
    }

    @Test
    fun `SettingsScreen shows Biometric Lock switches and keeps OS A11Y silent`() {
        val viewModel = createManagedViewModel("vm_settings_${System.nanoTime()}")
        viewModel.setAppLanguage(AppLanguage.ENGLISH)

        composeTestRule.setContent {
            PlantHubTheme(darkTheme = true, dynamicColor = false) {
                ProvideAppLocalization(language = AppLanguage.ENGLISH) {
                    SettingsScreen(viewModel = viewModel)
                }
            }
        }
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("settings_screen")
            .performScrollToNode(SemanticsMatcher.expectValue(SemanticsProperties.TestTag, "switch_biometric_vault_lock"))
        composeTestRule.onNodeWithTag("switch_biometric_app_lock").assertIsDisplayed()
        composeTestRule.onNodeWithTag("switch_biometric_vault_lock").assertIsDisplayed()

        assertTrue(composeTestRule.onAllNodesWithText("Daltonizer", substring = true, ignoreCase = true).fetchSemanticsNodes().isEmpty())
    }
}
