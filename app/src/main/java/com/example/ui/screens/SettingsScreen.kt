/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
@file:OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)

package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import android.content.Intent
import android.widget.Toast
import androidx.compose.material.icons.filled.SyncAlt
import androidx.compose.material.icons.filled.Tune
import com.example.ui.components.ConnectedButtonItem
import com.example.ui.components.M3ConnectedButtonGroup
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Backup
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.SettingsBrightness
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.minimumInteractiveComponentSize
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.i18n.fmt
import com.example.i18n.formatNativeDateTime
import com.example.i18n.formatNativeInt
import com.example.ui.components.PrivacyPolicyDialog
import com.example.util.BiometricAuthManager
import com.example.util.BiometricAuthResult
import com.example.util.BiometricAvailability
import com.example.util.PlantBackupManager
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.adaptive.FoldPosture
import com.example.ui.adaptive.LocalAdaptiveWindowSpec
import com.example.ui.viewmodel.PlantViewModel
import com.example.ui.viewmodel.ThemeMode

/**
 * Control room for appearance, localization, notification alarms, biometric gates, encrypted-sandbox
 * exports, release notes, and offline philosophy. Beta test-alert buttons and sample-seed resets
 * are gone because we're pretending to be production software now.
 */
@Composable
fun SettingsScreen(
    viewModel: PlantViewModel,
    onOpenLanguageSelector: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val activeLanguage = LocalAppLanguage.current
    val strings = LocalAppStrings.current
    val currentTheme by viewModel.themeMode.collectAsStateWithLifecycle()
    val dynamicColor by viewModel.dynamicColor.collectAsStateWithLifecycle()
    val plants by viewModel.allPlants.collectAsStateWithLifecycle()
    val logs by viewModel.allCareLogs.collectAsStateWithLifecycle()
    val photos by viewModel.allPhotos.collectAsStateWithLifecycle()
    val isChangelogExpanded by viewModel.settingsChangelogExpanded.collectAsStateWithLifecycle()
    val isPrivacyExpanded by viewModel.settingsPrivacyExpanded.collectAsStateWithLifecycle()

    var showChangelogDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }

    var hasNotificationPermission by remember {
        mutableStateOf(
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
            } else {
                true
            }
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasNotificationPermission = isGranted
    }

    /**
     * Automatically prompts Android 13+ notification permission when the grower turns on
     * Care Alerts or the Live Timer Chip, temporarily suppressing the background biometric lock so
     * the OS permission sheet doesn't lock them out of their own settings page.
     */
    fun ensureNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            hasNotificationPermission = granted
            if (!granted) {
                viewModel.suppressNextBackgroundLock()
                permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    val careRemindersEnabled by viewModel.careRemindersEnabled.collectAsStateWithLifecycle()
    val liveTimerChipEnabled by viewModel.liveTimerChipEnabled.collectAsStateWithLifecycle()
    val weeklyBackupEnabled by viewModel.weeklyBackupEnabled.collectAsStateWithLifecycle()
    val backupFolderUri by viewModel.backupFolderUri.collectAsStateWithLifecycle()
    val backupFolderName by viewModel.backupFolderName.collectAsStateWithLifecycle()
    val lastBackupTimestamp by viewModel.lastBackupTimestamp.collectAsStateWithLifecycle()
    val biometricAppLockEnabled by viewModel.biometricAppLockEnabled.collectAsStateWithLifecycle()
    val biometricVaultLockEnabled by viewModel.biometricVaultLockEnabled.collectAsStateWithLifecycle()

    var showEnrollSecurityDialog by remember { mutableStateOf(false) }
    var biometricNoticeMessage by remember { mutableStateOf<String?>(null) }

    /** Challenges the user's fingerprint/face/PIN before flipping App Lock or Vault Lock. */
    fun requestBiometricToggle(isAppLock: Boolean, targetEnabled: Boolean) {
        when (BiometricAuthManager.checkAvailability(context)) {
            BiometricAvailability.READY -> {
                biometricNoticeMessage = null
                BiometricAuthManager.authenticate(
                    context = context,
                    title = strings.security.promptVerifyTitle,
                    subtitle = strings.security.promptVerifySubtitle,
                    negativeButtonText = strings.security.promptNegativeCancel,
                    onBeforePrompt = { viewModel.suppressNextBackgroundLock() }
                ) { result ->
                    when (result) {
                        BiometricAuthResult.Success -> {
                            biometricNoticeMessage = null
                            if (isAppLock) {
                                viewModel.setBiometricAppLockEnabled(targetEnabled)
                            } else {
                                viewModel.setBiometricVaultLockEnabled(targetEnabled)
                            }
                        }
                        BiometricAuthResult.Cancelled -> {
                            biometricNoticeMessage = strings.security.authCancelledMessage
                        }
                        is BiometricAuthResult.Error -> {
                            biometricNoticeMessage = fmt(strings.security.authFailedFormat, result.message)
                        }
                    }
                }
            }
            BiometricAvailability.NONE_ENROLLED -> {
                if (targetEnabled) {
                    showEnrollSecurityDialog = true
                } else {
                    // Device credentials were removed externally in system settings; clear stale toggle safely
                    if (isAppLock) {
                        viewModel.setBiometricAppLockEnabled(false)
                    } else {
                        viewModel.setBiometricVaultLockEnabled(false)
                    }
                }
            }
            BiometricAvailability.NO_HARDWARE,
            BiometricAvailability.HARDWARE_UNAVAILABLE -> {
                biometricNoticeMessage = strings.security.hardwareUnavailableMessage
            }
        }
    }

    val folderPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocumentTree()
    ) { uri ->
        if (uri != null) {
            try {
                val takeFlags = Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                context.contentResolver.takePersistableUriPermission(uri, takeFlags)
            } catch (_: Exception) {}
            val displayName = PlantBackupManager.getFolderDisplayName(context, uri)
            viewModel.setBackupFolderUri(uri, displayName)
            Toast.makeText(
                context,
                fmt(strings.settings.folderSelectedToastFormat, displayName),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    val zipExportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/zip")
    ) { uri ->
        if (uri != null) {
            viewModel.exportCompleteZipBackup(uri) { success ->
                if (success) {
                    Toast.makeText(context, strings.settings.zipExportSuccessToast, Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(context, strings.settings.zipExportFailToast, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    val jsonExportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            viewModel.exportDatabaseToUri(uri, isJson = true) { success ->
                if (success) {
                    Toast.makeText(context, strings.settings.jsonExportSuccessToast, Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(context, strings.settings.exportFailToast, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    val csvExportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/csv")
    ) { uri ->
        if (uri != null) {
            viewModel.exportDatabaseToUri(uri, isJson = false) { success ->
                if (success) {
                    Toast.makeText(context, strings.settings.csvExportSuccessToast, Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(context, strings.settings.exportFailToast, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    var pendingImportData by remember { mutableStateOf<PlantBackupManager.ImportPreviewData?>(null) }
    var importErrorMessage by remember { mutableStateOf<String?>(null) }
    var isImporting by remember { mutableStateOf(false) }
    var isExportImportExpanded by remember { mutableStateOf(false) }

    val unifiedImportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            isImporting = true
            viewModel.parseImportFile(uri, isJson = true) { data, error ->
                isImporting = false
                if (data != null) {
                    pendingImportData = data
                } else {
                    importErrorMessage = error ?: strings.settings.parseBackupFail
                }
            }
        }
    }

    val csvImportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            isImporting = true
            viewModel.parseImportFile(uri, isJson = false) { data, error ->
                isImporting = false
                if (data != null) {
                    pendingImportData = data
                } else {
                    importErrorMessage = error ?: strings.settings.parseCsvFail
                }
            }
        }
    }

    val adaptiveSpec = LocalAdaptiveWindowSpec.current

    // Section blocks factored cleanly so compact 1-col, tablet 2-col, Book, and Tabletop panes reuse identical state/testTags.
    val settingsHeaderBlock: @Composable () -> Unit = {
        Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface,
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Eco,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = strings.settings.title,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = strings.settings.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

    // Group 1: Appearance & Theme (M3 Expressive Grouped Card)
    val settingsAppearanceBlock: @Composable () -> Unit = {
        ExpressiveSettingsGroup(
                icon = Icons.Filled.Palette,
                title = strings.settings.appearanceTitle,
                subtitle = strings.settings.appearanceSubtitle
            ) {
                // Theme Mode Connected Button Group (M3 Expressive: compact pill shape, shape morphing on selection & press)
                val themeItems = remember(strings) {
                    listOf(
                        ConnectedButtonItem(ThemeMode.DARK, strings.settings.themeDark, Icons.Filled.DarkMode, "theme_dark"),
                        ConnectedButtonItem(ThemeMode.LIGHT, strings.settings.themeLight, Icons.Filled.LightMode, "theme_light"),
                        ConnectedButtonItem(ThemeMode.SYSTEM, strings.settings.themeSystem, Icons.Filled.SettingsBrightness, "theme_system")
                    )
                }
                M3ConnectedButtonGroup(
                    items = themeItems,
                    selectedValue = currentTheme,
                    onItemSelected = { viewModel.setThemeMode(it) }
                )

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = strings.settings.monetTitle,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 2.dp, bottom = 6.dp)
                    )
                    // Monet Connected Button Group: Monet vs Standard with M3 Expressive shape morphing
                    val monetItems = remember(strings) {
                        listOf(
                            ConnectedButtonItem(true, strings.settings.monetOption, Icons.Filled.Palette, "monet_dynamic"),
                            ConnectedButtonItem(false, strings.settings.standardOption, Icons.Filled.Tune, "monet_standard")
                        )
                    }
                    M3ConnectedButtonGroup(
                        items = monetItems,
                        selectedValue = dynamicColor,
                        onItemSelected = { viewModel.setDynamicColor(it) }
                    )
                }
            }
        }

    // Pill-Shaped Language Selector directly above Alerts & Alarms
    val settingsLanguageBlock: @Composable () -> Unit = {
        Surface(
                onClick = onOpenLanguageSelector,
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surface,
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 64.dp)
                    .testTag("btn_open_language_selector")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.Language,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = strings.settings.languageTitle,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = strings.settings.languageSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Text(
                                text = strings.languageName(activeLanguage),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

    // Group 2: Notifications & Local Alerts (M3 Expressive Grouped Card)
    val settingsNotificationsBlock: @Composable () -> Unit = {
        ExpressiveSettingsGroup(
                icon = Icons.Filled.Notifications,
                title = strings.settings.alertsTitle,
                subtitle = strings.settings.alertsSubtitle
            ) {
                // 2-Day Watering Reminder Schedule Connected Button Group (M3 Expressive)
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(36.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.WaterDrop,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = strings.settings.wateringAlertsTitle,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = strings.settings.wateringAlertsSubtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        val careAlertItems = remember(strings) {
                            listOf(
                                ConnectedButtonItem(true, strings.settings.alertsEnabledBtn, Icons.Filled.NotificationsActive, "btn_alerts_enabled"),
                                ConnectedButtonItem(false, strings.settings.alertsDisabledBtn, Icons.Filled.NotificationsOff, "btn_alerts_disabled")
                            )
                        }
                        M3ConnectedButtonGroup(
                            items = careAlertItems,
                            selectedValue = careRemindersEnabled,
                            onItemSelected = { enabled ->
                                if (enabled) ensureNotificationPermissionIfNeeded()
                                viewModel.setCareRemindersEnabled(enabled)
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.weight(1f).padding(end = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(8.dp)
                            ) {}
                            Text(
                                text = strings.settings.maintenanceSystemActive,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                        ) {
                            Text(
                                text = strings.settings.onDeviceBadge,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Live Timer Status Bar Chip Connected Button Group (M3 Expressive)
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("card_live_timer_toggle")
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = if (liveTimerChipEnabled) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.size(36.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.WbSunny,
                                        contentDescription = null,
                                        tint = if (liveTimerChipEnabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = strings.settings.liveChipTitle,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (liveTimerChipEnabled) {
                                        strings.settings.liveChipEnabledDesc
                                    } else {
                                        strings.settings.liveChipDisabledDesc
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        val liveChipItems = remember(strings) {
                            listOf(
                                ConnectedButtonItem(true, strings.settings.liveChipOnBtn, Icons.Filled.WbSunny, "btn_live_chip_on"),
                                ConnectedButtonItem(false, strings.settings.liveChipOffBtn, Icons.Filled.Close, "btn_live_chip_off")
                            )
                        }
                        M3ConnectedButtonGroup(
                            items = liveChipItems,
                            selectedValue = liveTimerChipEnabled,
                            onItemSelected = { enabled ->
                                if (enabled) ensureNotificationPermissionIfNeeded()
                                viewModel.setLiveTimerChipEnabled(enabled)
                            }
                        )
                    }
                }
            }
        }

    // Group 3: Biometric Lock & Privacy (App Lock + Photo Vault Protection)
    val settingsSecurityBlock: @Composable () -> Unit = {
        ExpressiveSettingsGroup(
                icon = Icons.Filled.Fingerprint,
                title = strings.security.settingsTitle,
                subtitle = strings.security.settingsSubtitle
            ) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = if (biometricAppLockEnabled) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                                modifier = Modifier.size(36.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.Fingerprint,
                                        contentDescription = null,
                                        tint = if (biometricAppLockEnabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = strings.security.appLockTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = strings.security.appLockSubtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Switch(
                            checked = biometricAppLockEnabled,
                            onCheckedChange = { target -> requestBiometricToggle(isAppLock = true, targetEnabled = target) },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("switch_biometric_app_lock")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = if (biometricVaultLockEnabled) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                                modifier = Modifier.size(36.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.Lock,
                                        contentDescription = null,
                                        tint = if (biometricVaultLockEnabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = strings.security.vaultLockTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = strings.security.vaultLockSubtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Switch(
                            checked = biometricVaultLockEnabled,
                            onCheckedChange = { target -> requestBiometricToggle(isAppLock = false, targetEnabled = target) },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("switch_biometric_vault_lock")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Shield,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = strings.security.screenPrivacyBadge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }

                AnimatedVisibility(visible = !biometricNoticeMessage.isNullOrBlank()) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                            .testTag("text_biometric_notice")
                    ) {
                        Text(
                            text = biometricNoticeMessage.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }

                if (biometricAppLockEnabled || biometricVaultLockEnabled) {
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = { viewModel.lockAllOnBackground() },
                        shape = CircleShape,
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .testTag("btn_lock_now")
                    ) {
                        Icon(Icons.Filled.Lock, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.security.lockNowBtn, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }
            }
        }

    // Group 4: Local Database & Storage Vault (M3 Expressive Grouped Card)
    val settingsStorageBlock: @Composable () -> Unit = {
        ExpressiveSettingsGroup(
                icon = Icons.Filled.Storage,
                title = strings.settings.storageTitle,
                subtitle = strings.settings.storageSubtitle
            ) {
                // Metric Pills
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MetricPill(
                        label = strings.settings.metricActiveCultivars,
                        count = formatNativeInt(plants.size.toLong(), activeLanguage)
                    )
                    MetricPill(
                        label = strings.settings.metricCareCommits,
                        count = formatNativeInt(logs.size.toLong(), activeLanguage)
                    )
                    MetricPill(
                        label = strings.settings.metricVaultPhotos,
                        count = formatNativeInt(photos.size.toLong(), activeLanguage)
                    )
                    MetricPill(
                        label = strings.settings.metricCloudCalls,
                        count = strings.settings.metricOfflineValue
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Database Export Section (JSON & CSV via Storage Access Framework)
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(36.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.FileDownload,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = strings.settings.databaseBackupTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = strings.settings.databaseBackupSubtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        // Automated Weekly Backups Card (M3 Expressive)
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("card_automated_weekly_backup")
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = strings.settings.weeklyBackupTitle,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = strings.settings.weeklyBackupSubtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Switch(
                                        checked = weeklyBackupEnabled,
                                        onCheckedChange = { isChecked ->
                                            if (isChecked && backupFolderUri == null) {
                                                viewModel.suppressNextBackgroundLock()
                                                folderPickerLauncher.launch(null)
                                            }
                                            viewModel.setWeeklyBackupEnabled(isChecked)
                                        },
                                        modifier = Modifier.testTag("switch_weekly_backup")
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                // Folder Destination Row
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(
                                            modifier = Modifier.weight(1f),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.Folder,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                                                Text(
                                                    text = strings.settings.destinationFolder,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                Text(
                                                    text = backupFolderName ?: strings.settings.noFolderSelected,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = if (backupFolderName != null) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.primary,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }

                                        OutlinedButton(
                                            onClick = {
                                                viewModel.suppressNextBackgroundLock()
                                                folderPickerLauncher.launch(null)
                                            },
                                            shape = CircleShape,
                                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                            modifier = Modifier.testTag("btn_select_backup_folder")
                                        ) {
                                            Text(
                                                text = if (backupFolderUri == null) strings.settings.selectFolder else strings.settings.changeFolder,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }

                                if (lastBackupTimestamp > 0L) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    val lastDate = remember(lastBackupTimestamp, activeLanguage) {
                                        formatNativeDateTime(lastBackupTimestamp, activeLanguage)
                                    }
                                    Text(
                                        text = fmt(strings.settings.lastBackupFormat, lastDate),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Medium
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Button(
                                    onClick = {
                                        if (backupFolderUri == null) {
                                            viewModel.suppressNextBackgroundLock()
                                            folderPickerLauncher.launch(null)
                                        } else {
                                            viewModel.triggerBackupNow { success, fileName ->
                                                if (success) {
                                                    Toast.makeText(
                                                        context,
                                                        fmt(strings.settings.backupSavedToastFormat, fileName.orEmpty()),
                                                        Toast.LENGTH_SHORT
                                                    ).show()
                                                } else {
                                                    Toast.makeText(context, strings.settings.backupFailedToast, Toast.LENGTH_SHORT).show()
                                                }
                                            }
                                        }
                                    },
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("btn_backup_now_folder")
                                ) {
                                    Icon(Icons.Filled.Backup, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(strings.settings.backupNowBtn, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Collapsible Export/Import Section
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { isExportImportExpanded = !isExportImportExpanded }
                                .testTag("btn_toggle_export_import")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(end = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.primaryContainer,
                                        modifier = Modifier.size(36.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Filled.SyncAlt,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = strings.settings.exportImportTitle,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = strings.settings.exportImportSubtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)
                                        )
                                    }
                                }
                                Icon(
                                    imageVector = if (isExportImportExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                    contentDescription = if (isExportImportExpanded) strings.common.collapse else strings.common.expand,
                                    tint = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        AnimatedVisibility(
                            visible = isExportImportExpanded,
                            enter = expandVertically() + fadeIn(),
                            exit = shrinkVertically() + fadeOut()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 10.dp)
                            ) {
                                // Manual File Export Section
                                Text(
                                    text = strings.settings.manualExportHeader,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(6.dp))

                                // Hero Full ZIP Backup Button (Photos + Ledger)
                                Button(
                                    onClick = {
                                        val fmtStamp = zipExportDateFormat.get() ?: SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US)
                                        val timeStamp = fmtStamp.format(Date())
                                        val fileName = "planthub_complete_backup_$timeStamp.zip"
                                        viewModel.suppressNextBackgroundLock()
                                        zipExportLauncher.launch(fileName)
                                    },
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("btn_export_zip")
                                ) {
                                    Icon(Icons.Filled.PhotoLibrary, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(strings.settings.exportZipTitle, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text(strings.settings.exportZipSubtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f))
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = {
                                            val fileName = "planthub_backup_${System.currentTimeMillis()}.json"
                                            viewModel.suppressNextBackgroundLock()
                                            jsonExportLauncher.launch(fileName)
                                        },
                                        shape = CircleShape,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("btn_export_json")
                                    ) {
                                        Icon(Icons.Filled.Description, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(strings.settings.exportJsonBtn, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    }

                                    OutlinedButton(
                                        onClick = {
                                            val fileName = "planthub_backup_${System.currentTimeMillis()}.csv"
                                            viewModel.suppressNextBackgroundLock()
                                            csvExportLauncher.launch(fileName)
                                        },
                                        shape = CircleShape,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("btn_export_csv")
                                    ) {
                                        Icon(Icons.Filled.FileDownload, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(strings.settings.exportCsvBtn, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    }
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                // Manual File Import Section
                                Text(
                                    text = strings.settings.manualImportHeader,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(6.dp))

                                Button(
                                    onClick = {
                                        viewModel.suppressNextBackgroundLock()
                                        unifiedImportLauncher.launch(arrayOf("application/zip", "application/x-zip-compressed", "application/json", "text/*", "*/*"))
                                    },
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("btn_import_bundle")
                                ) {
                                    Icon(Icons.Filled.FileUpload, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(strings.settings.importZipJsonTitle, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text(strings.settings.importZipJsonSubtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f))
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                OutlinedButton(
                                    onClick = {
                                        viewModel.suppressNextBackgroundLock()
                                        csvImportLauncher.launch(arrayOf("text/*", "text/comma-separated-values", "text/csv", "*/*"))
                                    },
                                    shape = CircleShape,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("btn_import_csv")
                                ) {
                                    Icon(Icons.Filled.TableChart, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(strings.settings.importCsvBtn, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Shield,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = strings.settings.hardwareSandboxedLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

    // Group 5: Release Notes & Architectural Changelog (M3 Expressive Grouped Card)
    val settingsChangelogBlock: @Composable () -> Unit = {
        val latestRelease = strings.changelog.releases.firstOrNull()
        ExpressiveSettingsGroup(
                icon = Icons.Filled.AutoAwesome,
                title = strings.settings.changelogSectionTitle,
                subtitle = strings.settings.changelogSectionSubtitle
            ) {
                // Header with version badge and accordion toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = strings.settings.changelogPreviewVersion,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = strings.settings.changelogPreviewBadge,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    IconButton(
                        onClick = { viewModel.setSettingsChangelogExpanded(!isChangelogExpanded) },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = if (isChangelogExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                            contentDescription = if (isChangelogExpanded) strings.common.collapse else strings.common.expand,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Expandable accordion section
                AnimatedVisibility(visible = isChangelogExpanded) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val highlightIcons = remember {
                            listOf(
                                Icons.Filled.Edit,
                                Icons.Filled.Storage,
                                Icons.Filled.Timer,
                                Icons.Filled.PhotoLibrary,
                                Icons.Filled.AutoAwesome,
                                Icons.Filled.Build
                            )
                        }
                        latestRelease?.highlights?.forEachIndexed { index, h ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = highlightIcons.getOrElse(index) { Icons.Filled.AutoAwesome },
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(16.dp).padding(top = 2.dp)
                                    )
                                    Column {
                                        Text(
                                            text = h.title,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = h.description,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = { showChangelogDialog = true },
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("btn_open_full_changelog")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = strings.settings.viewFullReleaseNotesBtn,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedButton(
                    onClick = { viewModel.setOnboardingCompleted(false) },
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("btn_replay_onboarding")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Spa,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = strings.settings.replayTourBtn,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }

    // Group 6: Privacy & Philosophy (Expandable Accordion Menu Point)
    val settingsPrivacyBlock: @Composable () -> Unit = {
        ExpressiveSettingsGroup(
                icon = Icons.Filled.Shield,
                title = strings.settings.privacySectionTitle,
                subtitle = strings.settings.privacySectionSubtitle
            ) {
                // Header with version badge and accordion toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.tertiaryContainer
                        ) {
                            Text(
                                text = strings.settings.privacyBadgeActive,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = strings.settings.privacyHighlightBadge,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    IconButton(
                        onClick = { viewModel.setSettingsPrivacyExpanded(!isPrivacyExpanded) },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = if (isPrivacyExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                            contentDescription = if (isPrivacyExpanded) strings.common.collapse else strings.common.expand,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = strings.settings.privacySummary,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                // Expandable Privacy & Solo Vibecoder Disclosure Highlights Accordion
                AnimatedVisibility(visible = isPrivacyExpanded) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val privacyIcons = remember {
                            listOf(
                                Icons.Filled.Code,
                                Icons.Filled.CloudOff,
                                Icons.Filled.Storage,
                                Icons.Filled.PhotoLibrary
                            )
                        }
                        strings.settings.privacyHighlights.forEachIndexed { index, item ->
                            PrivacyHighlightRow(
                                icon = privacyIcons.getOrElse(index) { Icons.Filled.Shield },
                                title = item.title,
                                description = item.description
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = { showPrivacyDialog = true },
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("btn_open_full_privacy_dialog")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Shield,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = strings.settings.viewFullPrivacyBtn,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }

    when {
        adaptiveSpec.posture == FoldPosture.TABLETOP_HORIZONTAL -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .testTag("settings_screen")
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(adaptiveSpec.hingeTopPaneDp)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp, vertical = 14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(modifier = Modifier.widthIn(max = 880.dp)) {
                        settingsHeaderBlock()
                    }
                }
                Spacer(modifier = Modifier.height(adaptiveSpec.hingeGapDp))
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(start = 24.dp, end = 24.dp, top = 12.dp, bottom = 104.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    if (adaptiveSpec.showTwoColumnSettings) {
                        item(key = "settings_tabletop_two_columns") {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    settingsLanguageBlock()
                                    settingsAppearanceBlock()
                                    settingsNotificationsBlock()
                                    settingsChangelogBlock()
                                }
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    settingsSecurityBlock()
                                    settingsStorageBlock()
                                    settingsPrivacyBlock()
                                }
                            }
                        }
                    } else {
                        item(key = "settings_language") { settingsLanguageBlock() }
                        item(key = "settings_appearance") { settingsAppearanceBlock() }
                        item(key = "settings_notifications") { settingsNotificationsBlock() }
                        item(key = "settings_security") { settingsSecurityBlock() }
                        item(key = "settings_storage") { settingsStorageBlock() }
                        item(key = "settings_changelog") { settingsChangelogBlock() }
                        item(key = "settings_privacy") { settingsPrivacyBlock() }
                    }
                }
            }
        }

        adaptiveSpec.posture == FoldPosture.BOOK_VERTICAL -> {
            Row(
                modifier = modifier
                    .fillMaxSize()
                    .testTag("settings_screen")
            ) {
                LazyColumn(
                    modifier = Modifier
                        .width(adaptiveSpec.hingeStartPaneDp)
                        .fillMaxHeight(),
                    contentPadding = PaddingValues(start = 20.dp, end = 12.dp, top = 16.dp, bottom = 104.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item(key = "settings_header", contentType = "settings_header") { settingsHeaderBlock() }
                    item(key = "settings_language", contentType = "settings_pill") { settingsLanguageBlock() }
                    item(key = "settings_appearance", contentType = "settings_group") { settingsAppearanceBlock() }
                    item(key = "settings_notifications", contentType = "settings_group") { settingsNotificationsBlock() }
                    item(key = "settings_changelog", contentType = "settings_group") { settingsChangelogBlock() }
                }
                Spacer(modifier = Modifier.width(adaptiveSpec.hingeGapDp))
                LazyColumn(
                    modifier = Modifier
                        .width(adaptiveSpec.hingeEndPaneDp)
                        .fillMaxHeight(),
                    contentPadding = PaddingValues(start = 12.dp, end = 20.dp, top = 16.dp, bottom = 104.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item(key = "settings_security", contentType = "settings_group") { settingsSecurityBlock() }
                    item(key = "settings_storage", contentType = "settings_group") { settingsStorageBlock() }
                    item(key = "settings_privacy", contentType = "settings_group") { settingsPrivacyBlock() }
                }
            }
        }

        adaptiveSpec.showTwoColumnSettings -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.TopCenter
            ) {
                LazyColumn(
                    modifier = Modifier
                        .widthIn(max = 1220.dp)
                        .fillMaxSize()
                        .testTag("settings_screen"),
                    contentPadding = PaddingValues(start = 24.dp, end = 24.dp, top = 20.dp, bottom = 108.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item(key = "settings_header", contentType = "settings_header") {
                        settingsHeaderBlock()
                    }
                    item(key = "settings_two_columns", contentType = "settings_two_columns") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                settingsLanguageBlock()
                                settingsAppearanceBlock()
                                settingsNotificationsBlock()
                                settingsChangelogBlock()
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                settingsSecurityBlock()
                                settingsStorageBlock()
                                settingsPrivacyBlock()
                            }
                        }
                    }
                }
            }
        }

        else -> {
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .testTag("settings_screen"),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item(key = "settings_header", contentType = "settings_header") { settingsHeaderBlock() }
                item(key = "settings_appearance", contentType = "settings_group") { settingsAppearanceBlock() }
                item(key = "settings_language", contentType = "settings_pill") { settingsLanguageBlock() }
                item(key = "settings_notifications", contentType = "settings_group") { settingsNotificationsBlock() }
                item(key = "settings_security", contentType = "settings_group") { settingsSecurityBlock() }
                item(key = "settings_storage", contentType = "settings_group") { settingsStorageBlock() }
                item(key = "settings_changelog", contentType = "settings_group") { settingsChangelogBlock() }
                item(key = "settings_privacy", contentType = "settings_group") { settingsPrivacyBlock() }
            }
        }
    }

    if (showChangelogDialog) {
        ChangelogDialog(
            onDismiss = { showChangelogDialog = false }
        )
    }

    if (showPrivacyDialog) {
        PrivacyPolicyDialog(
            onDismiss = { showPrivacyDialog = false }
        )
    }

    pendingImportData?.let { importData ->
        val localizedFormat = when (importData.sourceFormat) {
            "ZIP Bundle" -> strings.settings.formatZipBundle
            "JSON" -> strings.settings.formatJson
            else -> strings.settings.formatCsv
        }
        AlertDialog(
            onDismissRequest = { pendingImportData = null },
            shape = RoundedCornerShape(24.dp),
            icon = {
                Icon(
                    imageVector = Icons.Filled.WarningAmber,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(32.dp)
                )
            },
            title = {
                Text(
                    text = strings.settings.restoreDialogTitle,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = fmt(strings.settings.restoreDialogIntroFormat, importData.fileName, localizedFormat),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = strings.settings.detectedRecords,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = fmt(strings.settings.recordCultivarsFormat, formatNativeInt(importData.plants.size.toLong(), activeLanguage)),
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                text = fmt(strings.settings.recordLogsFormat, formatNativeInt(importData.logs.size.toLong(), activeLanguage)),
                                style = MaterialTheme.typography.bodyMedium
                            )
                            if (importData.bundledImagesCount > 0) {
                                Text(
                                    text = fmt(
                                        strings.settings.recordPhotosBundledFormat,
                                        formatNativeInt(importData.photos.size.toLong(), activeLanguage),
                                        formatNativeInt(importData.bundledImagesCount.toLong(), activeLanguage)
                                    ),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            } else {
                                Text(
                                    text = fmt(strings.settings.recordPhotosSimpleFormat, formatNativeInt(importData.photos.size.toLong(), activeLanguage)),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                            if (importData.reminders.isNotEmpty()) {
                                Text(
                                    text = fmt(strings.settings.recordRemindersFormat, formatNativeInt(importData.reminders.size.toLong(), activeLanguage)),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                    if (importData.bundledImagesCount > 0) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PhotoLibrary,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(20.dp)
                                )
                                Column {
                                    Text(
                                        text = strings.settings.fullResBannerTitle,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    Text(
                                        text = fmt(strings.settings.fullResBannerBodyFormat, formatNativeInt(importData.bundledImagesCount.toLong(), activeLanguage)),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                    )
                                }
                            }
                        }
                    }
                    Text(
                        text = strings.settings.restoreWarning,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val toRestore = importData
                        pendingImportData = null
                        viewModel.restoreDatabaseFromImport(toRestore) { _, message ->
                            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                        }
                    },
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ),
                    modifier = Modifier.testTag("btn_confirm_restore_database")
                ) {
                    Text(strings.settings.replaceAndRestoreBtn, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { pendingImportData = null },
                    shape = CircleShape,
                    modifier = Modifier.testTag("btn_cancel_restore_database")
                ) {
                    Text(strings.common.cancel)
                }
            }
        )
    }

    importErrorMessage?.let { errorMsg ->
        AlertDialog(
            onDismissRequest = { importErrorMessage = null },
            shape = RoundedCornerShape(24.dp),
            icon = {
                Icon(
                    imageVector = Icons.Filled.ErrorOutline,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(32.dp)
                )
            },
            title = {
                Text(
                    text = strings.settings.importFailedTitle,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = errorMsg,
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                Button(
                    onClick = { importErrorMessage = null },
                    shape = CircleShape,
                    modifier = Modifier.testTag("btn_dismiss_import_error")
                ) {
                    Text(strings.common.ok)
                }
            }
        )
    }

    if (showEnrollSecurityDialog) {
        AlertDialog(
            onDismissRequest = { showEnrollSecurityDialog = false },
            shape = RoundedCornerShape(24.dp),
            icon = {
                Icon(
                    imageVector = Icons.Filled.Fingerprint,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp)
                )
            },
            title = { Text(strings.security.enrollRequiredTitle) },
            text = { Text(strings.security.enrollRequiredBody) },
            confirmButton = {
                Button(
                    onClick = {
                        showEnrollSecurityDialog = false
                        viewModel.suppressNextBackgroundLock()
                        try {
                            context.startActivity(BiometricAuthManager.createEnrollIntent())
                        } catch (_: Exception) {
                        }
                    },
                    shape = CircleShape,
                    modifier = Modifier.testTag("btn_open_device_security")
                ) {
                    Text(strings.security.openDeviceSecurityBtn)
                }
            },
            dismissButton = {
                TextButton(onClick = { showEnrollSecurityDialog = false }) {
                    Text(strings.common.cancel)
                }
            }
        )
    }
}

/**
 * Single row highlighting one of the offline-first privacy commitments inside Settings.
 */
@Composable
private fun PrivacyHighlightRow(
    icon: ImageVector,
    title: String,
    description: String
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp).padding(top = 2.dp)
            )
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * Framed Material 3 Expressive settings section container with circular badge header.
 */
@Composable
private fun ExpressiveSettingsGroup(
    icon: ImageVector,
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(42.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            content()
        }
    }
}

/**
 * Small summary pill counting local records (plants, logs, photos, and cloud calls = zero).
 */
@Composable
private fun MetricPill(label: String, count: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
        border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "$label:",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = count,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

private val zipExportDateFormat = object : ThreadLocal<SimpleDateFormat>() {
    override fun initialValue(): SimpleDateFormat = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US)
}
