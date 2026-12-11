/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.i18n.LocalAppStrings
import com.example.i18n.ProvideAppLocalization
import com.example.i18n.fmt
import com.example.ui.adaptive.LocalAdaptiveWindowSpec
import com.example.ui.adaptive.ProvideAndroidAdaptiveWindowSpec
import com.example.ui.components.BiometricLockGate
import com.example.ui.components.FloatingBottomBar
import com.example.ui.screens.AdaptiveFleetTrackerWorkspace
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LanguageSelectorScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.PhotoVaultScreen
import com.example.ui.screens.PlantDetailScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.PlantHubTheme
import com.example.ui.viewmodel.NavTab
import com.example.ui.viewmodel.PlantViewModel
import com.example.ui.viewmodel.ThemeMode
import com.example.util.AndroidLocaleStore
import com.example.util.BiometricAuthManager
import com.example.util.BiometricAuthResult
import com.example.util.BiometricAvailability
import com.example.util.NotificationHelper

/**
 * Single-activity host for PlantHub.
 *
 * Subclasses [FragmentActivity] instead of `ComponentActivity` solely because AndroidX
 * `BiometricPrompt` stubbornly refuses to bind to anything less. Manages edge-to-edge chrome,
 * notification channels, OS-level RTL/LTR synchronization, and incoming notification deep links.
 */
class MainActivity : FragmentActivity() {

    /**
     * Initializes channels, pushes the persisted/detected locale into the Activity window before
     * first frame draw, and mounts the Compose UI root.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Push the active language into Locale.setDefault + decorView before any frame or Toast draws
        AndroidLocaleStore.applyLocaleToActivity(this, AndroidLocaleStore.loadLanguage(this))

        // Let the UI breathe behind system bars instead of boxing it in like it's 2016
        enableEdgeToEdge()

        // Ensure high-priority care alerts and Android 16 ongoing live channels exist on cold boot
        NotificationHelper.createNotificationChannel(this)
        NotificationHelper.createLiveUpdateChannel(this)

        // Arm the daily care reminder infrastructure right after channel registration
        NotificationHelper.scheduleDailyCareAlerts(this)

        // Check whether the user tapped the live photoperiod chip in the status bar
        val openGauge = intent?.getBooleanExtra("extra_open_light_gauge", false) == true

        setContent {
            val viewModel: PlantViewModel = viewModel()
            val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
            val dynamicColor by viewModel.dynamicColor.collectAsStateWithLifecycle()
            val selectedLanguage by viewModel.selectedLanguage.collectAsStateWithLifecycle()

            // Synchronize Android's native window direction and resource config without clobbering
            // LocalContext (if we swap LocalContext for a ContextThemeWrapper, BiometricPrompt dies).
            val baseConfig = LocalConfiguration.current
            val localizedConfig = remember(baseConfig, selectedLanguage) {
                AndroidLocaleStore.buildLocalizedConfiguration(baseConfig, selectedLanguage)
            }
            LaunchedEffect(selectedLanguage) {
                AndroidLocaleStore.applyLocaleToActivity(this@MainActivity, selectedLanguage)
            }

            // Deep-link straight to the light tracker when woken from the ongoing live timer chip
            LaunchedEffect(openGauge) {
                if (openGauge) {
                    viewModel.selectTab(NavTab.DETAIL)
                }
            }

            val isDark = when (themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.DARK -> true
                ThemeMode.LIGHT -> false
            }

            PlantHubTheme(
                darkTheme = isDark,
                dynamicColor = dynamicColor
            ) {
                CompositionLocalProvider(LocalConfiguration provides localizedConfig) {
                    ProvideAppLocalization(language = selectedLanguage) {
                        ProvideAndroidAdaptiveWindowSpec {
                            PlantHubApp(viewModel = viewModel)
                        }
                    }
                }
            }
        }
    }

    /**
     * Updates the stored intent on `SINGLE_TOP` launches so tapping notifications doesn't leave
     * stale extras hanging around like uncollected dishes.
     */
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
    }
}

/**
 * Root Compose coordinator for PlantHub.
 *
 * Enforces App Lock and Photo Vault biometric gates, toggles `FLAG_SECURE` so the OS Recents
 * switcher doesn't screenshot private botanical photos, re-locks protected surfaces when leaving
 * the foreground (unless a legitimate system picker/prompt was explicitly exempted), and routes tabs.
 */
@Composable
fun PlantHubApp(viewModel: PlantViewModel) {
    val strings = LocalAppStrings.current
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val adaptiveSpec = LocalAdaptiveWindowSpec.current

    val hasSeenOnboarding by viewModel.hasSeenOnboarding.collectAsStateWithLifecycle()
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val plants by viewModel.allPlants.collectAsStateWithLifecycle()
    val selectedPlant by viewModel.selectedPlant.collectAsStateWithLifecycle()

    val biometricAppLockEnabled by viewModel.biometricAppLockEnabled.collectAsStateWithLifecycle()
    val biometricVaultLockEnabled by viewModel.biometricVaultLockEnabled.collectAsStateWithLifecycle()
    val isAppUnlocked by viewModel.isAppUnlocked.collectAsStateWithLifecycle()
    val isVaultUnlocked by viewModel.isVaultUnlocked.collectAsStateWithLifecycle()

    var showLanguageSelector by rememberSaveable { mutableStateOf(false) }
    var appLockStatusMessage by remember { mutableStateOf<String?>(null) }
    var vaultLockStatusMessage by remember { mutableStateOf<String?>(null) }

    // Block screenshots & Recents thumbnail previews while App Lock is armed or inside a locked Vault
    val shouldSecureScreen = biometricAppLockEnabled || (biometricVaultLockEnabled && currentTab == NavTab.VAULT)
    DisposableEffect(shouldSecureScreen, context) {
        val window = (context as? Activity)?.window
        if (window != null) {
            if (shouldSecureScreen) {
                window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
            } else {
                window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
            }
        }
        onDispose { }
    }

    // Refresh photoperiod timers on resume and lock protected surfaces on true background transitions
    DisposableEffect(lifecycleOwner, context) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> viewModel.refreshTimerState()
                Lifecycle.Event.ON_STOP -> {
                    val activity = context as? Activity
                    if (activity?.isChangingConfigurations != true && !viewModel.consumeBackgroundLockSuppression()) {
                        viewModel.lockAllOnBackground()
                    }
                }
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    /** Launches the OS biometric/credential challenge gating the entire app shell. */
    fun launchAppUnlockPrompt() {
        when (BiometricAuthManager.checkAvailability(context)) {
            BiometricAvailability.READY -> {
                appLockStatusMessage = null
                BiometricAuthManager.authenticate(
                    context = context,
                    title = strings.security.promptAppTitle,
                    subtitle = strings.security.promptAppSubtitle,
                    negativeButtonText = strings.security.promptNegativeCancel,
                    onBeforePrompt = { viewModel.suppressNextBackgroundLock() }
                ) { result ->
                    when (result) {
                        BiometricAuthResult.Success -> {
                            appLockStatusMessage = null
                            viewModel.markAppUnlocked()
                        }
                        BiometricAuthResult.Cancelled -> {
                            appLockStatusMessage = strings.security.authCancelledMessage
                        }
                        is BiometricAuthResult.Error -> {
                            appLockStatusMessage = fmt(strings.security.authFailedFormat, result.message)
                        }
                    }
                }
            }
            BiometricAvailability.NONE_ENROLLED -> {
                appLockStatusMessage = strings.security.enrollRequiredBody
                viewModel.suppressNextBackgroundLock()
                try {
                    context.startActivity(BiometricAuthManager.createEnrollIntent())
                } catch (_: Exception) {
                }
            }
            BiometricAvailability.NO_HARDWARE,
            BiometricAvailability.HARDWARE_UNAVAILABLE -> {
                appLockStatusMessage = strings.security.hardwareUnavailableMessage
            }
        }
    }

    /** Launches the OS biometric/credential challenge gating the private Photo Vault tab. */
    fun launchVaultUnlockPrompt() {
        when (BiometricAuthManager.checkAvailability(context)) {
            BiometricAvailability.READY -> {
                vaultLockStatusMessage = null
                BiometricAuthManager.authenticate(
                    context = context,
                    title = strings.security.promptVaultTitle,
                    subtitle = strings.security.promptVaultSubtitle,
                    negativeButtonText = strings.security.promptNegativeCancel,
                    onBeforePrompt = { viewModel.suppressNextBackgroundLock() }
                ) { result ->
                    when (result) {
                        BiometricAuthResult.Success -> {
                            vaultLockStatusMessage = null
                            viewModel.markVaultUnlocked()
                        }
                        BiometricAuthResult.Cancelled -> {
                            vaultLockStatusMessage = strings.security.authCancelledMessage
                        }
                        is BiometricAuthResult.Error -> {
                            vaultLockStatusMessage = fmt(strings.security.authFailedFormat, result.message)
                        }
                    }
                }
            }
            BiometricAvailability.NONE_ENROLLED -> {
                vaultLockStatusMessage = strings.security.enrollRequiredBody
                viewModel.suppressNextBackgroundLock()
                try {
                    context.startActivity(BiometricAuthManager.createEnrollIntent())
                } catch (_: Exception) {
                }
            }
            BiometricAvailability.NO_HARDWARE,
            BiometricAvailability.HARDWARE_UNAVAILABLE -> {
                vaultLockStatusMessage = strings.security.hardwareUnavailableMessage
            }
        }
    }

    // Gate the entire app before any plant data, onboarding, or navigation renders when App Lock is enabled
    if (biometricAppLockEnabled && !isAppUnlocked) {
        LaunchedEffect(biometricAppLockEnabled, isAppUnlocked) {
            if (BiometricAuthManager.checkAvailability(context) == BiometricAvailability.READY) {
                launchAppUnlockPrompt()
            } else if (BiometricAuthManager.checkAvailability(context) == BiometricAvailability.NONE_ENROLLED) {
                appLockStatusMessage = strings.security.enrollRequiredBody
            } else {
                appLockStatusMessage = strings.security.hardwareUnavailableMessage
            }
        }

        BiometricLockGate(
            title = strings.security.lockScreenAppTitle,
            body = strings.security.lockScreenAppBody,
            badgeText = strings.security.protectedBadge,
            unlockButtonText = strings.security.unlockWithBiometricsBtn,
            statusMessage = appLockStatusMessage,
            containerTestTag = "biometric_app_lock_screen",
            unlockButtonTestTag = "btn_unlock_biometrics",
            onUnlockClick = { launchAppUnlockPrompt() }
        )
        return
    }

    if (!hasSeenOnboarding) {
        // Display full-screen interactive onboarding carousel
        OnboardingScreen(
            onComplete = { openAddPlant ->
                viewModel.setOnboardingCompleted(true)
                if (openAddPlant) {
                    // Seamlessly launch the Add Plant dialog if user tapped "Add First Plant"
                    viewModel.triggerAddPlantDialog()
                }
            }
        )
        return
    }

    val notificationLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { /* Permission response handled by system */ }

    // Request POST_NOTIFICATIONS permission for Android 13+ devices
    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                viewModel.suppressNextBackgroundLock()
                notificationLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    // Auto-trigger biometric prompt once when navigating into a locked Photo Vault
    LaunchedEffect(currentTab, biometricVaultLockEnabled, isVaultUnlocked) {
        if (currentTab == NavTab.VAULT && biometricVaultLockEnabled && !isVaultUnlocked) {
            if (BiometricAuthManager.checkAvailability(context) == BiometricAvailability.READY) {
                launchVaultUnlockPrompt()
            } else if (BiometricAuthManager.checkAvailability(context) == BiometricAvailability.NONE_ENROLLED) {
                vaultLockStatusMessage = strings.security.enrollRequiredBody
            } else {
                vaultLockStatusMessage = strings.security.hardwareUnavailableMessage
            }
        }
    }

    // Android system Back button handler: return to Home tab if on any sub-screen (Detail, Vault, Settings)
    BackHandler(enabled = currentTab != NavTab.HOME) {
        viewModel.selectTab(NavTab.HOME)
    }

    // Core application structure with floating bottom navigation bar
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.statusBars,
        bottomBar = {
            FloatingBottomBar(
                currentTab = currentTab,
                onTabSelected = { tab -> viewModel.selectTab(tab) }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding())
        ) {
            // Screen router driven by the active NavTab state + automatic wide/foldable dual-pane mode
            when (currentTab) {
                NavTab.HOME,
                NavTab.DETAIL -> {
                    if (adaptiveSpec.showDualPaneFleetTracker) {
                        AdaptiveFleetTrackerWorkspace(
                            viewModel = viewModel,
                            plants = plants,
                            selectedPlant = selectedPlant
                        )
                    } else if (currentTab == NavTab.HOME) {
                        HomeScreen(
                            viewModel = viewModel,
                            plants = plants,
                            onSelectPlant = { plant ->
                                viewModel.selectPlant(plant.id)
                                viewModel.selectTab(NavTab.DETAIL)
                            }
                        )
                    } else {
                        PlantDetailScreen(
                            viewModel = viewModel,
                            plants = plants,
                            selectedPlant = selectedPlant
                        )
                    }
                }
                NavTab.VAULT -> {
                    if (biometricVaultLockEnabled && !isVaultUnlocked) {
                        BiometricLockGate(
                            title = strings.security.lockScreenVaultTitle,
                            body = strings.security.lockScreenVaultBody,
                            badgeText = strings.security.protectedBadge,
                            unlockButtonText = strings.security.unlockWithBiometricsBtn,
                            statusMessage = vaultLockStatusMessage,
                            containerTestTag = "biometric_vault_lock_screen",
                            unlockButtonTestTag = "btn_unlock_vault_biometrics",
                            onUnlockClick = { launchVaultUnlockPrompt() }
                        )
                    } else {
                        PhotoVaultScreen(
                            viewModel = viewModel,
                            plants = plants,
                            selectedPlant = selectedPlant
                        )
                    }
                }
                NavTab.SETTINGS -> {
                    SettingsScreen(
                        viewModel = viewModel,
                        onOpenLanguageSelector = { showLanguageSelector = true }
                    )
                }
            }
        }
    }

    if (showLanguageSelector) {
        LanguageSelectorScreen(
            onSelectLanguage = { language ->
                viewModel.setAppLanguage(language)
            },
            onClose = { showLanguageSelector = false }
        )
    }
}
