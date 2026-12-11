/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
@file:OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)

package com.example.ui.screens

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.ui.draw.rotate
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Compare
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import com.example.ui.components.PlantIconHelper
import com.example.ui.components.VaultElapsedDaysAnalyticsCard
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.data.model.GrowthStage
import com.example.data.model.PhotoEntry
import com.example.data.model.Plant
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.i18n.bidiIsolateAuto
import com.example.i18n.bidiIsolateLtr
import com.example.i18n.fmt
import com.example.i18n.formatNativeDate
import com.example.i18n.formatNativeDecimal
import com.example.i18n.formatNativeInt
import com.example.ui.adaptive.AdaptiveWidthTier
import com.example.ui.adaptive.FoldPosture
import com.example.ui.adaptive.LocalAdaptiveWindowSpec
import com.example.ui.theme.LocalAccessibilitySuite
import com.example.ui.viewmodel.PlantViewModel
import com.example.util.BiometricAuthManager
import com.example.util.BiometricAuthResult
import com.example.util.BiometricAvailability
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

/**
 * The private Progression Vault: locks away intermediate daily vanity shots behind a 7-day
 * milestone gate so you actually look at weekly growth trends instead of obsessively zooming
 * into the same leaf every four hours. Automatically reflows into a 2- or 3-column grid on
 * tablets and splits analytics vs. gallery cleanly around Book and Tabletop foldable hinges.
 */
@Composable
fun PhotoVaultScreen(
    viewModel: PlantViewModel,
    plants: List<Plant>,
    selectedPlant: Plant?,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val a11y = LocalAccessibilitySuite.current
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    val adaptiveSpec = LocalAdaptiveWindowSpec.current
    val photos by viewModel.selectedPlantPhotos.collectAsStateWithLifecycle()
    val isAnalyticsExpanded by viewModel.vaultAnalyticsExpanded.collectAsStateWithLifecycle()
    val vaultLockEnabled by viewModel.biometricVaultLockEnabled.collectAsStateWithLifecycle()
    var showCaptureModal by remember { mutableStateOf(false) }
    var lightboxPhoto by remember { mutableStateOf<PhotoEntry?>(null) }
    var photoToDelete by remember { mutableStateOf<PhotoEntry?>(null) }
    var photoToEdit by remember { mutableStateOf<PhotoEntry?>(null) }
    var isSpeedDialOpen by remember { mutableStateOf(false) }

    BackHandler(enabled = isSpeedDialOpen) {
        isSpeedDialOpen = false
    }

    if (selectedPlant == null) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface,
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.padding(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.Eco,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = strings.vault.noCultivarSelected,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = strings.vault.noCultivarHint,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)
                    )
                }
            }
        }
        return
    }

    val allPhotosSorted = remember(photos) { photos.sortedBy { it.dayNumber } }
    val maxLoggedDay = remember(allPhotosSorted) { allPhotosSorted.maxOfOrNull { it.dayNumber } ?: 0 }
    val isInitialWeek = maxLoggedDay < 7

    // 7-Day Milestone Logic:
    // If during the initial 7 days (maxLoggedDay < 7), show all pictures.
    // Once Day 7 is reached (maxLoggedDay >= 7), lock intermediate daily photos
    // and display strictly the 7-day milestone pictures (Day 1 Baseline, Day 7, Day 14, Day 21...).
    val milestonePhotos = remember(allPhotosSorted, isInitialWeek, maxLoggedDay) {
        if (isInitialWeek) {
            allPhotosSorted
        } else {
            val list = mutableListOf<PhotoEntry>()
            // 1. Day 1 Baseline milestone (or earliest photo)
            val baseline = allPhotosSorted.firstOrNull { it.dayNumber == 1 } ?: allPhotosSorted.firstOrNull()
            if (baseline != null) {
                list.add(baseline)
            }
            // 2. Weekly 7-day milestones (Day 7, 14, 21, 28, 35...)
            val maxWeek = (maxLoggedDay / 7) + 1
            for (w in 1..maxWeek) {
                val targetDay = w * 7
                if (targetDay > maxLoggedDay + 3) break
                // Match exact day first, otherwise closest day within weekly window
                val exact = allPhotosSorted.lastOrNull { it.dayNumber == targetDay }
                val closest = exact ?: allPhotosSorted
                    .filter { it.dayNumber in (targetDay - 3)..(targetDay + 3) && it.id != baseline?.id }
                    .minByOrNull { kotlin.math.abs(it.dayNumber - targetDay) }

                if (closest != null && !list.any { it.id == closest.id }) {
                    list.add(closest)
                }
            }
            list.sortedBy { it.dayNumber }
        }
    }

    val lockedIntermediateCount = remember(allPhotosSorted, milestonePhotos) {
        (allPhotosSorted.size - milestonePhotos.size).coerceAtLeast(0)
    }

    // Photo picker launcher (importing existing photos to private storage off the main thread)
    var selectedImageUriString by remember { mutableStateOf<String?>(null) }
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            coroutineScope.launch {
                val savedPath = withContext(Dispatchers.IO) { saveImageLocally(context, uri) }
                selectedImageUriString = savedPath
                showCaptureModal = true
            }
        }
    }

    // Camera capture launcher (direct daily progress photos stored strictly in private app sandbox)
    var pendingCameraPhotoPath by remember { mutableStateOf<String?>(null) }
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success: Boolean ->
        if (success && pendingCameraPhotoPath != null) {
            val savedPath = pendingCameraPhotoPath!!
            selectedImageUriString = savedPath
            showCaptureModal = true
            pendingCameraPhotoPath = null
        }
    }

    /** Fires the system camera pointed strictly at our private app sandbox so photos never leak to the public gallery. */
    fun launchDailyCamera() {
        val folder = File(context.filesDir, "growth_photos")
        if (!folder.exists()) folder.mkdirs()
        val photoFile = File(folder, "daily_cultivar_${selectedPlant.id}_${System.currentTimeMillis()}.jpg")
        try {
            val photoUri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                photoFile
            )
            pendingCameraPhotoPath = photoFile.absolutePath
            viewModel.suppressNextBackgroundLock()
            cameraLauncher.launch(photoUri)
        } catch (e: Exception) {
            Toast.makeText(
                context,
                fmt(strings.vault.unableToLaunchCameraFormat, e.message.orEmpty()),
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    val plantSelectorBlock: @Composable () -> Unit = {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            plants.forEach { p ->
                FilterChip(
                    selected = p.id == selectedPlant.id,
                    onClick = { viewModel.selectPlant(p.id) },
                    shape = RoundedCornerShape(14.dp),
                    label = { Text(p.name, fontSize = 12.sp, fontWeight = FontWeight.SemiBold) },
                    leadingIcon = {
                        Icon(
                            imageVector = PlantIconHelper.getPlantIcon(p.iconKey),
                            contentDescription = null,
                            modifier = Modifier.size(14.dp)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        }
    }

    val vaultHeaderBlock: @Composable () -> Unit = {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(46.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.PhotoLibrary,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = strings.vault.progressionVaultTitle,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        val countText = formatNativeInt(milestonePhotos.size.toLong(), activeLanguage)
                        val safePlantName = bidiIsolateAuto(selectedPlant.name, activeLanguage)
                        Text(
                            text = if (isInitialWeek) {
                                fmt(strings.vault.headerSubtitleWeek1Format, safePlantName, countText)
                            } else {
                                fmt(strings.vault.headerSubtitleMilestonesFormat, safePlantName, countText)
                            },
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)
                        )
                    }

                    Surface(
                        shape = CircleShape,
                        color = if (vaultLockEnabled) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                        }
                    ) {
                        IconButton(
                            onClick = {
                                if (vaultLockEnabled) {
                                    viewModel.lockVaultNow()
                                } else {
                                    when (BiometricAuthManager.checkAvailability(context)) {
                                        BiometricAvailability.READY -> {
                                            BiometricAuthManager.authenticate(
                                                context = context,
                                                title = strings.security.promptVerifyTitle,
                                                subtitle = strings.security.promptVerifySubtitle,
                                                negativeButtonText = strings.security.promptNegativeCancel,
                                                onBeforePrompt = { viewModel.suppressNextBackgroundLock() }
                                            ) { result ->
                                                if (result is BiometricAuthResult.Success) {
                                                    viewModel.setBiometricVaultLockEnabled(true)
                                                } else if (result is BiometricAuthResult.Error) {
                                                    Toast.makeText(
                                                        context,
                                                        fmt(strings.security.authFailedFormat, result.message),
                                                        Toast.LENGTH_SHORT
                                                    ).show()
                                                }
                                            }
                                        }
                                        BiometricAvailability.NONE_ENROLLED -> {
                                            Toast.makeText(
                                                context,
                                                strings.security.enrollRequiredBody,
                                                Toast.LENGTH_LONG
                                            ).show()
                                            viewModel.suppressNextBackgroundLock()
                                            try {
                                                context.startActivity(BiometricAuthManager.createEnrollIntent())
                                            } catch (_: Exception) {
                                            }
                                        }
                                        BiometricAvailability.NO_HARDWARE,
                                        BiometricAvailability.HARDWARE_UNAVAILABLE -> {
                                            Toast.makeText(
                                                context,
                                                strings.security.hardwareUnavailableMessage,
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }
                                }
                            },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("btn_vault_lock_action")
                        ) {
                            Icon(
                                imageVector = if (vaultLockEnabled) Icons.Filled.Lock else Icons.Filled.LockOpen,
                                contentDescription = if (vaultLockEnabled) strings.security.lockVaultDesc else strings.security.vaultLockTitle,
                                tint = if (vaultLockEnabled) {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                    border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CameraAlt,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = strings.vault.mandatoryBannerText,
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.88f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Lock,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = strings.vault.privateSandboxText,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
        }
    }

    val timelineHeaderBlock: @Composable () -> Unit = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val milestoneCountText = formatNativeInt(milestonePhotos.size.toLong(), activeLanguage)
                Text(
                    text = if (isInitialWeek) {
                        fmt(strings.vault.earlyTimelineHeaderFormat, milestoneCountText)
                    } else {
                        fmt(strings.vault.weeklyTimelineHeaderFormat, milestoneCountText)
                    },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                        .semantics { heading() }
                )
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (isInitialWeek) MaterialTheme.colorScheme.secondaryContainer else a11y.milestoneBadgeBg,
                    border = if (a11y.isColorCorrectionActive || a11y.state.highContrastText) {
                        androidx.compose.foundation.BorderStroke(
                            a11y.borderStrokeWidthDp,
                            if (isInitialWeek) MaterialTheme.colorScheme.outline else a11y.milestoneBorderColor
                        )
                    } else null
                ) {
                    Text(
                        text = if (isInitialWeek) strings.vault.week1OpenBadge else strings.vault.sevenDayLockBadge,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isInitialWeek) MaterialTheme.colorScheme.onSecondaryContainer else a11y.milestoneBadgeContent,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            val bannerTitle = if (isInitialWeek) strings.vault.week1BannerTitle else strings.vault.lockBannerTitle
            val bannerBody = if (isInitialWeek) {
                strings.vault.week1BannerBody
            } else {
                fmt(
                    strings.vault.lockBannerBodyFormat,
                    formatNativeInt(lockedIntermediateCount.toLong(), activeLanguage)
                )
            }
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (isInitialWeek) {
                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                } else {
                    a11y.milestoneBadgeBg
                },
                border = androidx.compose.foundation.BorderStroke(
                    a11y.borderStrokeWidthDp,
                    if (isInitialWeek) MaterialTheme.colorScheme.outlineVariant else a11y.milestoneBorderColor
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics(mergeDescendants = true) {
                        contentDescription = "$bannerTitle. $bannerBody"
                    }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = if (isInitialWeek) MaterialTheme.colorScheme.primaryContainer else a11y.milestoneBadgeContent,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isInitialWeek) Icons.Filled.LockOpen else Icons.Filled.Lock,
                                contentDescription = null,
                                tint = if (isInitialWeek) MaterialTheme.colorScheme.onPrimaryContainer else a11y.milestoneBadgeBg,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = bannerTitle,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (isInitialWeek) MaterialTheme.colorScheme.onSurface else a11y.milestoneBadgeContent
                        )
                        Text(
                            text = bannerBody,
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 11.sp,
                            color = if (isInitialWeek) MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f) else a11y.milestoneBadgeContent.copy(alpha = 0.92f)
                        )
                    }
                }
            }
        }
    }

    val emptyVaultBlock: @Composable () -> Unit = {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    modifier = Modifier.size(56.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.CameraAlt,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = strings.vault.emptyTitle,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.vault.emptyBody,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        when (adaptiveSpec.posture) {
            FoldPosture.TABLETOP_HORIZONTAL -> {
                val tabletopCols = if (adaptiveSpec.isWideScreen) 2 else 1
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("photo_vault_screen")
                ) {
                    // Upper upright display: Header, Analytics & Weekly Compare preview
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(adaptiveSpec.hingeTopPaneDp)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (plants.size > 1) plantSelectorBlock()
                        vaultHeaderBlock()
                        InteractiveWeeklyReviewModule(
                            photos = milestonePhotos,
                            onPhotoClick = { lightboxPhoto = it }
                        )
                    }

                    Spacer(modifier = Modifier.height(adaptiveSpec.hingeGapDp))

                    // Lower horizontal display: Analytics + Milestone photo grid + FAB
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 220.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item(key = "vault_analytics_${selectedPlant.id}", contentType = "vault_analytics") {
                            VaultElapsedDaysAnalyticsCard(
                                photos = allPhotosSorted,
                                onPhotoClick = { lightboxPhoto = it },
                                isExpanded = isAnalyticsExpanded,
                                onExpandedChange = { viewModel.setVaultAnalyticsExpanded(it) }
                            )
                        }
                        item(key = "vault_timeline_header", contentType = "vault_timeline_header") {
                            timelineHeaderBlock()
                        }
                        if (milestonePhotos.isEmpty()) {
                            item(key = "vault_empty", contentType = "vault_empty") { emptyVaultBlock() }
                        } else if (tabletopCols <= 1) {
                            items(
                                items = milestonePhotos,
                                key = { it.id },
                                contentType = { "milestone_photo_card" }
                            ) { photo ->
                                ExpressiveMilestoneCard(
                                    entry = photo,
                                    onPhotoClick = { lightboxPhoto = photo },
                                    onEdit = { photoToEdit = photo },
                                    onDelete = { photoToDelete = photo }
                                )
                            }
                        } else {
                            val chunked = milestonePhotos.chunked(tabletopCols)
                            items(
                                items = chunked,
                                key = { row -> row.joinToString("_") { it.id.toString() } },
                                contentType = { "milestone_photo_row" }
                            ) { rowPhotos ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    rowPhotos.forEach { photo ->
                                        Box(modifier = Modifier.weight(1f)) {
                                            ExpressiveMilestoneCard(
                                                entry = photo,
                                                onPhotoClick = { lightboxPhoto = photo },
                                                onEdit = { photoToEdit = photo },
                                                onDelete = { photoToDelete = photo }
                                            )
                                        }
                                    }
                                    if (rowPhotos.size == 1) Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }

            FoldPosture.BOOK_VERTICAL -> {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("photo_vault_screen")
                ) {
                    // Start Pane: Plant Switcher, Vault Summary, Analytics, and Weekly Compare
                    LazyColumn(
                        modifier = Modifier
                            .width(adaptiveSpec.hingeStartPaneDp)
                            .fillMaxHeight(),
                        contentPadding = PaddingValues(start = 16.dp, end = 12.dp, top = 16.dp, bottom = 120.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        if (plants.size > 1) {
                            item(key = "vault_plant_selector", contentType = "plant_selector") { plantSelectorBlock() }
                        }
                        item(key = "vault_header_${selectedPlant.id}", contentType = "vault_header") { vaultHeaderBlock() }
                        item(key = "vault_analytics_${selectedPlant.id}", contentType = "vault_analytics") {
                            VaultElapsedDaysAnalyticsCard(
                                photos = allPhotosSorted,
                                onPhotoClick = { lightboxPhoto = it },
                                isExpanded = isAnalyticsExpanded,
                                onExpandedChange = { viewModel.setVaultAnalyticsExpanded(it) }
                            )
                        }
                        item(key = "vault_weekly_review_${selectedPlant.id}", contentType = "vault_weekly_review") {
                            InteractiveWeeklyReviewModule(
                                photos = milestonePhotos,
                                onPhotoClick = { lightboxPhoto = it }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(adaptiveSpec.hingeGapDp))

                    // End Pane: Milestone Timeline Banner + Milestone Cards cleanly clear of the vertical fold
                    LazyColumn(
                        modifier = Modifier
                            .width(adaptiveSpec.hingeEndPaneDp)
                            .fillMaxHeight(),
                        contentPadding = PaddingValues(start = 12.dp, end = 16.dp, top = 16.dp, bottom = 220.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item(key = "vault_timeline_header", contentType = "vault_timeline_header") { timelineHeaderBlock() }
                        if (milestonePhotos.isEmpty()) {
                            item(key = "vault_empty", contentType = "vault_empty") { emptyVaultBlock() }
                        } else {
                            items(
                                items = milestonePhotos,
                                key = { it.id },
                                contentType = { "milestone_photo_card" }
                            ) { photo ->
                                ExpressiveMilestoneCard(
                                    entry = photo,
                                    onPhotoClick = { lightboxPhoto = photo },
                                    onEdit = { photoToEdit = photo },
                                    onDelete = { photoToDelete = photo }
                                )
                            }
                        }
                    }
                }
            }

            FoldPosture.FLAT -> {
                val gridCols = adaptiveSpec.vaultGridColumns
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .then(if (adaptiveSpec.isWideScreen) Modifier.widthIn(max = 1220.dp) else Modifier)
                            .fillMaxSize()
                            .testTag("photo_vault_screen"),
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 220.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        if (plants.size > 1) {
                            item(key = "vault_plant_selector", contentType = "plant_selector") {
                                plantSelectorBlock()
                            }
                        }

                        item(key = "vault_header_${selectedPlant.id}", contentType = "vault_header") {
                            vaultHeaderBlock()
                        }

                        if (adaptiveSpec.widthTier == AdaptiveWidthTier.EXPANDED) {
                            // Expanded tablets pair Analytics and Weekly Comparison side-by-side cleanly
                            item(key = "vault_wide_overview_${selectedPlant.id}", contentType = "vault_wide_overview") {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Box(modifier = Modifier.weight(1f)) {
                                        VaultElapsedDaysAnalyticsCard(
                                            photos = allPhotosSorted,
                                            onPhotoClick = { lightboxPhoto = it },
                                            isExpanded = isAnalyticsExpanded,
                                            onExpandedChange = { viewModel.setVaultAnalyticsExpanded(it) }
                                        )
                                    }
                                    Box(modifier = Modifier.weight(1f)) {
                                        InteractiveWeeklyReviewModule(
                                            photos = milestonePhotos,
                                            onPhotoClick = { lightboxPhoto = it }
                                        )
                                    }
                                }
                            }
                        } else {
                            item(key = "vault_analytics_${selectedPlant.id}", contentType = "vault_analytics") {
                                VaultElapsedDaysAnalyticsCard(
                                    photos = allPhotosSorted,
                                    onPhotoClick = { lightboxPhoto = it },
                                    isExpanded = isAnalyticsExpanded,
                                    onExpandedChange = { viewModel.setVaultAnalyticsExpanded(it) }
                                )
                            }

                            item(key = "vault_weekly_review_${selectedPlant.id}", contentType = "vault_weekly_review") {
                                InteractiveWeeklyReviewModule(
                                    photos = milestonePhotos,
                                    onPhotoClick = { lightboxPhoto = it }
                                )
                            }
                        }

                        item(key = "vault_timeline_header", contentType = "vault_timeline_header") {
                            timelineHeaderBlock()
                        }

                        if (milestonePhotos.isEmpty()) {
                            item(key = "vault_empty", contentType = "vault_empty") {
                                emptyVaultBlock()
                            }
                        } else if (gridCols <= 1) {
                            items(
                                items = milestonePhotos,
                                key = { it.id },
                                contentType = { "milestone_photo_card" }
                            ) { photo ->
                                ExpressiveMilestoneCard(
                                    entry = photo,
                                    onPhotoClick = { lightboxPhoto = photo },
                                    onEdit = { photoToEdit = photo },
                                    onDelete = { photoToDelete = photo }
                                )
                            }
                        } else {
                            val chunked = milestonePhotos.chunked(gridCols)
                            items(
                                items = chunked,
                                key = { row -> row.joinToString("_") { it.id.toString() } },
                                contentType = { "milestone_photo_row" }
                            ) { rowPhotos ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    rowPhotos.forEach { photo ->
                                        Box(modifier = Modifier.weight(1f)) {
                                            ExpressiveMilestoneCard(
                                                entry = photo,
                                                onPhotoClick = { lightboxPhoto = photo },
                                                onEdit = { photoToEdit = photo },
                                                onDelete = { photoToDelete = photo }
                                            )
                                        }
                                    }
                                    repeat(gridCols - rowPhotos.size) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Scrim overlay to dismiss speed dial when tapping anywhere in the Vault
        if (isSpeedDialOpen) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.32f))
                    .clickable(
                        interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                        indication = null
                    ) {
                        isSpeedDialOpen = false
                    }
            )
        }

        // Elevated M3 Expressive Camera Speed Dial FAB above the floating bottom menu bar
        val fabRotation by animateFloatAsState(
            targetValue = if (isSpeedDialOpen) 90f else 0f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            ),
            label = "fab_rotation"
        )
        val fabCornerRadius by animateDpAsState(
            targetValue = if (isSpeedDialOpen) 26.dp else 16.dp,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            ),
            label = "fab_corner_radius"
        )
        val fabContainerColor by animateColorAsState(
            targetValue = if (isSpeedDialOpen) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.primary,
            animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
            label = "fab_container_color"
        )
        val fabContentColor by animateColorAsState(
            targetValue = if (isSpeedDialOpen) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onPrimary,
            animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
            label = "fab_content_color"
        )

        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(end = 20.dp, bottom = 100.dp)
        ) {
            // Vertically expanding speed dial options
            AnimatedVisibility(
                visible = isSpeedDialOpen,
                enter = fadeIn(spring(stiffness = Spring.StiffnessMediumLow)) +
                        slideInVertically(
                            animationSpec = spring(
                                dampingRatio = Spring.DampingRatioMediumBouncy,
                                stiffness = Spring.StiffnessMediumLow
                            )
                        ) { it / 3 },
                exit = fadeOut(spring(stiffness = Spring.StiffnessHigh)) +
                       slideOutVertically { it / 3 }
            ) {
                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // 1. Attach Photo Option
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier
                            .clickable(
                                interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                                indication = null
                            ) {
                                isSpeedDialOpen = false
                                viewModel.suppressNextBackgroundLock()
                                photoPickerLauncher.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            }
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 3.dp,
                            border = androidx.compose.foundation.BorderStroke(
                                0.8.dp,
                                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                            )
                        ) {
                            Text(
                                text = strings.vault.attachPhoto,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                        SmallFloatingActionButton(
                            onClick = {
                                isSpeedDialOpen = false
                                viewModel.suppressNextBackgroundLock()
                                photoPickerLauncher.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            },
                            shape = CircleShape,
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 4.dp),
                            modifier = Modifier.testTag("fab_attach_photo")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AddAPhoto,
                                contentDescription = strings.vault.attachPhoto,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    // 2. Take Daily Photo Option
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier
                            .clickable(
                                interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() },
                                indication = null
                            ) {
                                isSpeedDialOpen = false
                                launchDailyCamera()
                            }
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shadowElevation = 3.dp,
                            border = androidx.compose.foundation.BorderStroke(
                                0.8.dp,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
                            )
                        ) {
                            Text(
                                text = strings.vault.takeDailyPhoto,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                        SmallFloatingActionButton(
                            onClick = {
                                isSpeedDialOpen = false
                                launchDailyCamera()
                            },
                            shape = CircleShape,
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                            elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 5.dp),
                            modifier = Modifier.testTag("fab_take_photo")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CameraAlt,
                                contentDescription = strings.vault.takeDailyPhoto,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                    }
                }
            }

            // Main Compact Camera FAB with shape morphing and spring rotation into Close icon
            FloatingActionButton(
                onClick = { isSpeedDialOpen = !isSpeedDialOpen },
                shape = RoundedCornerShape(fabCornerRadius),
                containerColor = fabContainerColor,
                contentColor = fabContentColor,
                elevation = FloatingActionButtonDefaults.elevation(
                    defaultElevation = if (isSpeedDialOpen) 8.dp else 6.dp,
                    pressedElevation = 10.dp
                ),
                modifier = Modifier
                    .size(54.dp)
                    .testTag("fab_vault_camera_toggle")
            ) {
                Icon(
                    imageVector = if (isSpeedDialOpen) Icons.Filled.Close else Icons.Filled.CameraAlt,
                    contentDescription = if (isSpeedDialOpen) strings.vault.closePhotoActionsDesc else strings.vault.addOrTakePhotoDesc,
                    modifier = Modifier
                        .size(26.dp)
                        .rotate(fabRotation)
                )
            }
        }
    }

    // Fullscreen Image Lightbox Dialog
    lightboxPhoto?.let { photo ->
        Dialog(onDismissRequest = { lightboxPhoto = null }) {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                            Text(
                                text = fmt(
                                    strings.vault.lightboxTitleFormat,
                                    formatNativeInt(photo.dayNumber.toLong(), activeLanguage),
                                    bidiIsolateAuto(photo.title, activeLanguage)
                                ),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            photo.canopyHeightCm?.let {
                                Text(
                                    text = fmt(
                                        strings.vault.canopyHeightFormat,
                                        formatNativeDecimal(it, 1, activeLanguage)
                                    ),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                        IconButton(onClick = { lightboxPhoto = null }) {
                            Icon(Icons.Filled.Close, contentDescription = strings.common.close)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    VaultPhotoMedia(
                        photo = photo,
                        contentScale = ContentScale.Fit,
                        targetSizePx = 1600,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(320.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )

                    if (photo.observation.isNotBlank()) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = bidiIsolateAuto(photo.observation, activeLanguage),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = {
                                photoToEdit = photo
                                lightboxPhoto = null
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.testTag("btn_edit_checkpoint_lightbox")
                        ) {
                            Icon(Icons.Filled.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(strings.vault.editDayNotes, fontWeight = FontWeight.Bold)
                        }

                        TextButton(
                            onClick = {
                                photoToDelete = photo
                                lightboxPhoto = null
                            },
                            colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                        ) {
                            Icon(Icons.Filled.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(strings.common.delete)
                        }
                    }
                }
            }
        }
    }

    // Delete Confirmation Dialog
    photoToDelete?.let { photo ->
        AlertDialog(
            onDismissRequest = { photoToDelete = null },
            title = { Text(strings.vault.deleteDialogTitle) },
            text = {
                Text(
                    fmt(
                        strings.vault.deleteDialogBodyFormat,
                        formatNativeInt(photo.dayNumber.toLong(), activeLanguage),
                        bidiIsolateAuto(photo.title, activeLanguage)
                    )
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deletePhotoEntry(photo)
                        photoToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(strings.common.delete)
                }
            },
            dismissButton = {
                TextButton(onClick = { photoToDelete = null }) {
                    Text(strings.common.cancel)
                }
            }
        )
    }

    // Edit Milestone Checkpoint Dialog (Allows fixing Day 3 back to Day 2, editing titles & observations)
    photoToEdit?.let { photo ->
        EditPhotoCheckpointDialog(
            photo = photo,
            onDismiss = { photoToEdit = null },
            onSave = { updated ->
                viewModel.updatePhotoEntry(updated)
                Toast.makeText(
                    context,
                    fmt(
                        strings.vault.updatedCheckpointToastFormat,
                        formatNativeInt(updated.dayNumber.toLong(), activeLanguage)
                    ),
                    Toast.LENGTH_SHORT
                ).show()
                photoToEdit = null
            }
        )
    }

    // Mandatory Photo Entry Form Modal
    if (showCaptureModal && selectedImageUriString != null) {
        val defaultDay = viewModel.calculateCalendarDay(selectedPlant.plantedDate)
        CapturePhotoDialog(
            imageUri = selectedImageUriString!!,
            defaultStage = selectedPlant.stage,
            defaultDayNumber = defaultDay,
            onDismiss = {
                showCaptureModal = false
                selectedImageUriString = null
            },
            onSave = { day, title, stage, obs, height ->
                viewModel.addPhotoEntry(
                    plantId = selectedPlant.id,
                    imageUri = selectedImageUriString!!,
                    stage = stage,
                    title = title,
                    observation = obs,
                    canopyHeightCm = height,
                    customDayNumber = day
                )
                showCaptureModal = false
                selectedImageUriString = null
            }
        )
    }
}

/** Display mode for the weekly progress comparison card (both photos at once vs. before/after toggle). */
enum class CompareMode {
    SIDE_BY_SIDE, FLIP_TOGGLE
}

/**
 * Pairs milestones separated by at least 6 days to prove the plant actually grew instead of
 * staying identical while you stared at it all week.
 */
@Composable
private fun InteractiveWeeklyReviewModule(
    photos: List<PhotoEntry>,
    onPhotoClick: (PhotoEntry) -> Unit
) {
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    val eligiblePairs = remember(photos) {
        val sorted = photos.sortedBy { it.dayNumber }
        buildList {
            for (i in 0 until sorted.size - 1) {
                val p1 = sorted[i]
                val p2 = sorted[i + 1]
                if (p2.dayNumber - p1.dayNumber >= 6) {
                    add(Pair(p1, p2))
                }
            }
        }
    }

    var compareMode by remember { mutableStateOf(CompareMode.SIDE_BY_SIDE) }
    var isShowingAfterInFlip by remember { mutableStateOf(false) }

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(1.2.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (eligiblePairs.isNotEmpty()) Icons.Filled.LockOpen else Icons.Filled.Lock,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = strings.vault.weeklyComparisonTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = strings.vault.weeklyComparisonSubtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (eligiblePairs.isNotEmpty()) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Text(
                        text = if (eligiblePairs.isNotEmpty()) strings.vault.unlockedBadge else strings.vault.lockedBadge,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (eligiblePairs.isNotEmpty()) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (eligiblePairs.isEmpty()) {
                Text(
                    text = strings.vault.weeklyLockedExplain,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                val latestPair = eligiblePairs.last()
                val dayDiff = latestPair.second.dayNumber - latestPair.first.dayNumber
                val firstDayStr = formatNativeInt(latestPair.first.dayNumber.toLong(), activeLanguage)
                val secondDayStr = formatNativeInt(latestPair.second.dayNumber.toLong(), activeLanguage)
                val diffStr = formatNativeInt(dayDiff.toLong(), activeLanguage)
                val heightDiff = if (latestPair.first.canopyHeightCm != null && latestPair.second.canopyHeightCm != null) {
                    latestPair.second.canopyHeightCm!! - latestPair.first.canopyHeightCm!!
                } else null

                // View Mode Selector (Side-by-side vs Interactive A/B Flip)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = compareMode == CompareMode.SIDE_BY_SIDE,
                        onClick = { compareMode = CompareMode.SIDE_BY_SIDE },
                        label = { Text(strings.vault.sideBySideCards, fontWeight = FontWeight.SemiBold) },
                        leadingIcon = { Icon(Icons.Filled.Compare, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        shape = RoundedCornerShape(12.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    )
                    FilterChip(
                        selected = compareMode == CompareMode.FLIP_TOGGLE,
                        onClick = { compareMode = CompareMode.FLIP_TOGGLE },
                        label = { Text(strings.vault.abInstantFlip, fontWeight = FontWeight.SemiBold) },
                        leadingIcon = { Icon(Icons.Filled.SwapHoriz, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        shape = RoundedCornerShape(12.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (compareMode == CompareMode.SIDE_BY_SIDE) {
                    // Side-by-side swipe cards
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = fmt(strings.vault.baselineDayFormat, firstDayStr),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            VaultPhotoMedia(
                                photo = latestPair.first,
                                contentScale = ContentScale.Crop,
                                targetSizePx = 600,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(1f)
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable { onPhotoClick(latestPair.first) }
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = fmt(strings.vault.afterDayFormat, secondDayStr, diffStr),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            VaultPhotoMedia(
                                photo = latestPair.second,
                                contentScale = ContentScale.Crop,
                                targetSizePx = 600,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(1f)
                                    .clip(RoundedCornerShape(16.dp))
                                    .border(1.5.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(16.dp))
                                    .clickable { onPhotoClick(latestPair.second) }
                            )
                        }
                    }
                } else {
                    // Interactive A/B Flip Toggle: tap button to toggle between Before & After
                    val activePhoto = if (isShowingAfterInFlip) latestPair.second else latestPair.first

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isShowingAfterInFlip) {
                                    fmt(strings.vault.showingAfterFormat, secondDayStr, diffStr)
                                } else {
                                    fmt(strings.vault.showingBeforeFormat, firstDayStr)
                                },
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isShowingAfterInFlip) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                            )

                            OutlinedButton(
                                onClick = { isShowingAfterInFlip = !isShowingAfterInFlip },
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Filled.SwapHoriz, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    if (isShowingAfterInFlip) strings.vault.flipToBefore else strings.vault.flipToAfter,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        VaultPhotoMedia(
                            photo = activePhoto,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .border(1.5.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(18.dp))
                                .clickable { onPhotoClick(activePhoto) }
                        )
                    }
                }

                if (heightDiff != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = strings.vault.verticalStretchLabel,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                val sign = if (heightDiff >= 0.0) "+" else ""
                                Text(
                                    text = bidiIsolateLtr(
                                        "$sign${formatNativeDecimal(heightDiff, 1, activeLanguage)} ${strings.common.cmUnit}",
                                        activeLanguage
                                    ),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Renders a single weekly milestone card with day/stage badges, photo preview, canopy delta,
 * and quick edit/delete controls in case you logged Tuesday's shot as Day 14 again.
 */
@Composable
private fun ExpressiveMilestoneCard(
    entry: PhotoEntry,
    onPhotoClick: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    val dateString = remember(entry.timestamp, activeLanguage) {
        formatNativeDate(entry.timestamp, activeLanguage)
    }
    val a11y = LocalAccessibilitySuite.current

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(a11y.borderStrokeWidthDp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            // Header Row: Day pill, title, edit and delete
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                val dayStr = formatNativeInt(entry.dayNumber.toLong(), activeLanguage)
                val stageText = strings.stageLabel(entry.stage)
                val milestoneTag = remember(entry.dayNumber, strings, activeLanguage) {
                    when {
                        entry.dayNumber == 1 -> strings.vault.milestoneBaseline
                        entry.dayNumber % 7 == 0 -> fmt(
                            strings.vault.milestoneWeekFormat,
                            formatNativeInt((entry.dayNumber / 7).toLong(), activeLanguage)
                        )
                        else -> strings.vault.milestoneGeneric
                    }
                }
                FlowRow(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                        .semantics(mergeDescendants = true) {
                            contentDescription = fmt(
                                strings.vault.milestoneCardDescFormat,
                                dayStr,
                                stageText,
                                milestoneTag,
                                entry.title,
                                dateString
                            )
                        },
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = a11y.dayBadgeBg,
                        border = if (a11y.isColorCorrectionActive || a11y.state.highContrastText) {
                            androidx.compose.foundation.BorderStroke(a11y.borderStrokeWidthDp, a11y.dayBadgeContent.copy(alpha = 0.55f))
                        } else null
                    ) {
                        Text(
                            text = fmt(strings.common.dayUpperFormat, dayStr),
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            color = a11y.dayBadgeContent,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = a11y.stageBadgeBg,
                        border = if (a11y.isColorCorrectionActive || a11y.state.highContrastText) {
                            androidx.compose.foundation.BorderStroke(a11y.borderStrokeWidthDp, a11y.stageBadgeContent.copy(alpha = 0.55f))
                        } else null
                    ) {
                        Text(
                            text = stageText,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = a11y.stageBadgeContent,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = a11y.milestoneBadgeBg,
                        border = if (a11y.isColorCorrectionActive || a11y.state.highContrastText) {
                            androidx.compose.foundation.BorderStroke(a11y.borderStrokeWidthDp, a11y.milestoneBorderColor)
                        } else null
                    ) {
                        Text(
                            text = milestoneTag,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = a11y.milestoneBadgeContent,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                    Text(
                        text = bidiIsolateAuto(entry.title, activeLanguage),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onEdit, modifier = Modifier.size(32.dp).testTag("btn_edit_checkpoint_${entry.id}")) {
                        Icon(
                            imageVector = Icons.Filled.Edit,
                            contentDescription = strings.vault.editCheckpointDesc,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    IconButton(onClick = onDelete, modifier = Modifier.size(32.dp).testTag("btn_delete_checkpoint_${entry.id}")) {
                        Icon(
                            imageVector = Icons.Filled.Delete,
                            contentDescription = strings.vault.deleteEntryDesc,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Attached Photo Image (Full-bleed card with zoom indicator)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .clickable(onClick = onPhotoClick)
            ) {
                VaultPhotoMedia(
                    photo = entry,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Zoom Pill Overlay
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color.Black.copy(alpha = 0.65f),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ZoomIn,
                            contentDescription = strings.common.zoom,
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = strings.common.inspect,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontSize = 10.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Stats row: Canopy Height badge & Date
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                entry.canopyHeightCm?.let {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = fmt(
                                    strings.vault.canopyShortFormat,
                                    formatNativeDecimal(it, 1, activeLanguage)
                                ),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }

                Text(
                    text = dateString,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)
                )
            }

            if (entry.observation.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = bidiIsolateAuto(entry.observation, activeLanguage),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

/**
 * Forces the grower to attach at least minimal context (day, title, optional height & notes)
 * so six months later the Vault isn't full of mysterious unlabeled green blobs.
 */
@Composable
private fun CapturePhotoDialog(
    imageUri: String,
    defaultStage: GrowthStage,
    defaultDayNumber: Int,
    onDismiss: () -> Unit,
    onSave: (dayNumber: Int, title: String, stage: GrowthStage, obs: String, height: Double?) -> Unit
) {
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    var dayInput by remember { mutableStateOf(defaultDayNumber.toString()) }
    var title by remember { mutableStateOf("") }
    var selectedStage by remember { mutableStateOf(defaultStage) }
    var heightInput by remember { mutableStateOf("") }
    var observation by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = strings.vault.saveCheckpointTitle,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Image Preview confirming attachment
                val previewContext = LocalContext.current
                val previewModel = remember(imageUri) {
                    val source = if (imageUri.startsWith("/")) File(imageUri) else imageUri
                    ImageRequest.Builder(previewContext)
                        .data(source)
                        .size(800)
                        .crossfade(true)
                        .build()
                }
                AsyncImage(
                    model = previewModel,
                    contentDescription = strings.vault.selectedPhotoDesc,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.5.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(16.dp))
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = dayInput,
                        onValueChange = { dayInput = it.filter { ch -> ch.isDigit() } },
                        label = { Text(strings.vault.dayNumberLabel) },
                        singleLine = true,
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .weight(0.35f)
                            .testTag("input_photo_day_number")
                    )

                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text(strings.vault.logTitleLabel) },
                        singleLine = true,
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .weight(0.65f)
                            .testTag("input_photo_title")
                    )
                }

                OutlinedTextField(
                    value = heightInput,
                    onValueChange = { heightInput = it },
                    label = { Text(strings.vault.heightInputLabel) },
                    singleLine = true,
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_photo_height")
                )

                OutlinedTextField(
                    value = observation,
                    onValueChange = { observation = it },
                    label = { Text(strings.vault.observationsInputLabel) },
                    minLines = 2,
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_photo_obs")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val parsedDay = dayInput.trim().toIntOrNull()?.coerceAtLeast(1) ?: defaultDayNumber
                    val h = heightInput.trim().replace(',', '.').toDoubleOrNull()
                    onSave(
                        parsedDay,
                        title.ifBlank {
                            fmt(
                                strings.vault.defaultProgressTitleFormat,
                                formatNativeInt(parsedDay.toLong(), activeLanguage)
                            )
                        },
                        selectedStage,
                        observation,
                        h
                    )
                },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = CircleShape,
                modifier = Modifier.testTag("btn_save_photo_entry")
            ) {
                Text(strings.vault.saveCheckpointBtn, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                shape = CircleShape
            ) {
                Text(strings.common.cancel)
            }
        }
    )
}

/** Dialog for retroactively fixing the day number, canopy height, or notes on a saved milestone. */
@Composable
private fun EditPhotoCheckpointDialog(
    photo: PhotoEntry,
    onDismiss: () -> Unit,
    onSave: (PhotoEntry) -> Unit
) {
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    var dayInput by remember { mutableStateOf(photo.dayNumber.toString()) }
    var title by remember { mutableStateOf(photo.title) }
    var heightInput by remember(photo.id, activeLanguage) {
        mutableStateOf(photo.canopyHeightCm?.let { formatNativeDecimal(it, 1, activeLanguage) } ?: "")
    }
    var observation by remember { mutableStateOf(photo.observation) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = strings.vault.editCheckpointTitle,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = dayInput,
                        onValueChange = { dayInput = it.filter { ch -> ch.isDigit() } },
                        label = { Text(strings.vault.dayNumberLabel) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(0.35f)
                            .testTag("edit_photo_day_number")
                    )

                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text(strings.vault.checkpointTitleLabel) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(0.65f)
                            .testTag("edit_photo_title")
                    )
                }

                OutlinedTextField(
                    value = heightInput,
                    onValueChange = { heightInput = it },
                    label = { Text(strings.vault.editHeightLabel) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("edit_photo_height")
                )

                OutlinedTextField(
                    value = observation,
                    onValueChange = { observation = it },
                    label = { Text(strings.vault.editObsLabel) },
                    minLines = 2,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("edit_photo_obs")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val d = dayInput.trim().toIntOrNull()?.coerceAtLeast(1) ?: photo.dayNumber
                    val h = heightInput.trim().replace(',', '.').toDoubleOrNull()
                    val updated = photo.copy(
                        dayNumber = d,
                        title = title.ifBlank {
                            fmt(
                                strings.vault.defaultProgressTitleFormat,
                                formatNativeInt(d.toLong(), activeLanguage)
                            )
                        },
                        observation = observation,
                        canopyHeightCm = h
                    )
                    onSave(updated)
                },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.testTag("btn_save_edited_checkpoint")
            ) {
                Text(strings.common.update, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.common.cancel)
            }
        }
    )
}

/** Copies a picked gallery URI into private app storage so OS gallery cleanups don't nuke our history. */
private fun saveImageLocally(context: Context, uri: Uri): String {
    return try {
        val folder = File(context.filesDir, "growth_photos")
        if (!folder.exists()) folder.mkdirs()
        val destFile = File(folder, "photo_${System.currentTimeMillis()}.jpg")
        context.contentResolver.openInputStream(uri)?.use { input ->
            FileOutputStream(destFile).use { output ->
                input.copyTo(output)
            }
        }
        destFile.absolutePath
    } catch (_: Exception) {
        uri.toString()
    }
}

/** Verifies whether a stored file, content, or resource URI is still readable without throwing in the UI layer. */
fun isPhotoFileAvailable(context: Context, rawUri: String): Boolean {
    val trimmed = rawUri.trim()
    if (trimmed.isBlank() || trimmed.equals("null", ignoreCase = true)) return false
    return when {
        trimmed.startsWith("/") -> File(trimmed).exists()
        trimmed.startsWith("file://") -> {
            try {
                val path = Uri.parse(trimmed).path
                path != null && File(path).exists()
            } catch (_: Exception) {
                false
            }
        }
        trimmed.startsWith("android.resource://") -> true
        trimmed.startsWith("content://") -> {
            try {
                context.contentResolver.openInputStream(Uri.parse(trimmed))?.use { true } ?: false
            } catch (_: Exception) {
                false
            }
        }
        trimmed.startsWith("http://") || trimmed.startsWith("https://") -> true
        else -> false
    }
}

/** Styled fallback card shown when an imported backup references a photo binary that didn't survive the trip. */
@Composable
fun BotanicalMilestonePlaceholder(
    entry: PhotoEntry,
    modifier: Modifier = Modifier
) {
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
        ),
        modifier = modifier
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Icon(
                imageVector = Icons.Filled.Eco,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                modifier = Modifier
                    .size(130.dp)
                    .align(Alignment.CenterEnd)
                    .rotate(-15f)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primary
                        ) {
                            Text(
                                text = fmt(
                                    strings.common.dayUpperFormat,
                                    formatNativeInt(entry.dayNumber.toLong(), activeLanguage)
                                ),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Text(
                                text = strings.stageLabel(entry.stage),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Lock,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(12.dp)
                            )
                            Text(
                                text = strings.vault.archivedBadge,
                                style = MaterialTheme.typography.labelSmall,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                Column(modifier = Modifier.padding(vertical = 4.dp)) {
                    Text(
                        text = bidiIsolateAuto(entry.title.ifBlank { strings.vault.fallbackTitle }, activeLanguage),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    entry.canopyHeightCm?.let {
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = fmt(
                                    strings.vault.canopyShortFormat,
                                    formatNativeDecimal(it, 1, activeLanguage)
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    if (entry.observation.isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "\"${bidiIsolateAuto(entry.observation, activeLanguage)}\"",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Eco,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = strings.vault.archivedNote,
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 10.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

/**
 * Checks image readability on Dispatchers.IO before handing off to Coil, falling back to
 * [BotanicalMilestonePlaceholder] instead of showing a sad broken-image icon.
 */
@Composable
fun VaultPhotoMedia(
    photo: PhotoEntry,
    contentScale: ContentScale = ContentScale.Crop,
    modifier: Modifier = Modifier,
    targetSizePx: Int = 900
) {
    val context = LocalContext.current
    val trimmedUri = remember(photo.imageUri) { photo.imageUri.trim() }
    val instantState: Boolean? = remember(trimmedUri) {
        when {
            trimmedUri.isBlank() || trimmedUri.equals("null", ignoreCase = true) -> false
            trimmedUri.startsWith("android.resource://") ||
                trimmedUri.startsWith("http://") ||
                trimmedUri.startsWith("https://") -> true
            else -> null
        }
    }
    val imageAvailable by produceState(initialValue = instantState, key1 = trimmedUri) {
        if (instantState == null) {
            value = withContext(Dispatchers.IO) { isPhotoFileAvailable(context, trimmedUri) }
        } else {
            value = instantState
        }
    }
    var loadFailed by remember(trimmedUri) { mutableStateOf(false) }

    val imageRequest = remember(trimmedUri, targetSizePx) {
        val dataModel: Any = if (trimmedUri.startsWith("/")) File(trimmedUri) else trimmedUri
        ImageRequest.Builder(context)
            .data(dataModel)
            .size(targetSizePx)
            .crossfade(true)
            .build()
    }

    when {
        imageAvailable == false || loadFailed -> {
            BotanicalMilestonePlaceholder(entry = photo, modifier = modifier)
        }
        imageAvailable == null -> {
            Box(modifier = modifier.background(MaterialTheme.colorScheme.surfaceVariant))
        }
        else -> {
            AsyncImage(
                model = imageRequest,
                contentDescription = photo.title,
                contentScale = contentScale,
                onError = { loadFailed = true },
                modifier = modifier
            )
        }
    }
}
