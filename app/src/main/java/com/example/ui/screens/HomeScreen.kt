/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
@file:OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)

package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.PauseCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.GrowthStage
import com.example.data.model.Plant
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.i18n.bidiIsolateAuto
import com.example.i18n.bidiIsolateLtr
import com.example.i18n.fmt
import com.example.i18n.formatNativeInt
import com.example.ui.adaptive.LocalAdaptiveWindowSpec
import com.example.ui.components.AddCareLogDialog
import com.example.ui.components.AddPlantDialog
import com.example.ui.components.GithubHeatmapGrid
import com.example.ui.components.PlantIconHelper
import com.example.ui.components.QuickCareBottomSheet
import com.example.ui.theme.LocalAccessibilitySuite
import com.example.ui.viewmodel.HeatmapViewMode
import com.example.ui.viewmodel.PlantViewModel
import com.example.util.LightCycleEngine

/**
 * Main garden overview screen.
 *
 * Shows a deliberately calm collapsible fleet activity heatmap, either an honest empty-garden
 * onboarding prompt (because clean installs no longer conjure fake plants) or spacious cultivar
 * cards with live photoperiod HUD pills and quick-care sheets. Automatically expands to 2 columns
 * on Medium tablets and highlights the active cultivar in Expanded/Book dual-pane mode.
 */
@Composable
fun HomeScreen(
    viewModel: PlantViewModel,
    plants: List<Plant>,
    onSelectPlant: (Plant) -> Unit,
    modifier: Modifier = Modifier,
    selectedPlantId: Long? = null,
    isDualPaneMode: Boolean = false
) {
    val fleetHeatmap by viewModel.fleetHeatmapData.collectAsStateWithLifecycle()
    val viewMode by viewModel.heatmapViewMode.collectAsStateWithLifecycle()
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    val adaptiveSpec = LocalAdaptiveWindowSpec.current

    var showAddDialog by remember { mutableStateOf(false) }
    var bottomSheetPlant by remember { mutableStateOf<Plant?>(null) }
    var customLogPlant by remember { mutableStateOf<Plant?>(null) }

    val requestOpenAddPlant by viewModel.requestOpenAddPlant.collectAsStateWithLifecycle()
    androidx.compose.runtime.LaunchedEffect(requestOpenAddPlant) {
        if (requestOpenAddPlant) {
            showAddDialog = true
            viewModel.consumeAddPlantDialog()
        }
    }

    val lazyListState = rememberLazyListState()
    val isFabExpanded by remember {
        derivedStateOf {
            lazyListState.firstVisibleItemIndex == 0 && !lazyListState.isScrollInProgress
        }
    }

    // Dynamic banner icon: uses cannabis icon by default, or active growing plant's botanical icon
    val activeCultivarIcon = remember(plants) {
        val activePlant = plants.firstOrNull()
        if (activePlant != null) {
            PlantIconHelper.getPlantIcon(activePlant.iconKey)
        } else {
            PlantIconHelper.OfficialCannabisIcon
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            state = lazyListState,
            modifier = Modifier
                .fillMaxSize()
                .testTag("home_screen"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 200.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
        // App Header Banner
        item(key = "home_header", contentType = "home_header") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(42.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = activeCultivarIcon,
                                    contentDescription = strings.home.activeCultivarIconDesc,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                        Text(
                            text = strings.common.appName,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = strings.home.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Fleet Heatmap Matrix (Collapsible Accordion: Collapsed by default so screen is calm and clean)
        item(key = "fleet_heatmap", contentType = "fleet_heatmap") {
            GithubHeatmapGrid(
                gridData = fleetHeatmap,
                currentViewMode = viewMode,
                onViewModeChange = { viewModel.setHeatmapViewMode(it) },
                title = strings.home.fleetCareActivityTitle,
                isCollapsible = true,
                initiallyExpanded = false
            )
        }

        // Section Title: Active Plants
        item(key = "active_plants_title", contentType = "section_title") {
            Text(
                text = fmt(strings.home.activePlantsTitleFormat, formatNativeInt(plants.size.toLong(), activeLanguage)),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Plant Cards List
        if (plants.isEmpty()) {
            item(key = "empty_garden", contentType = "empty_garden") {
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
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(60.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.Spa,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(32.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = strings.home.emptyTitle,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = strings.home.emptyBody,
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        Button(
                            onClick = { showAddDialog = true },
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier.testTag("btn_add_first_plant")
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(strings.home.addFirstPlant, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        } else if (!isDualPaneMode && adaptiveSpec.fleetGridColumns >= 2) {
            val pairedPlants = plants.chunked(2)
            items(
                items = pairedPlants,
                key = { row -> row.joinToString("_") { it.id.toString() } },
                contentType = { "plant_card_row" }
            ) { rowPlants ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    rowPlants.forEach { plant ->
                        Box(modifier = Modifier.weight(1f)) {
                            SpaciousPlantCard(
                                plant = plant,
                                isSelectedInDualPane = false,
                                onOpenTracker = { onSelectPlant(plant) },
                                onOpenCareSheet = { bottomSheetPlant = plant },
                                onStartTimer = { viewModel.startLightTimer(plant.id) },
                                onStageChange = { stage -> viewModel.updatePlantStage(plant.id, stage) },
                                onResumeMaintenance = { viewModel.resumeFromMaintenance(plant.id) }
                            )
                        }
                    }
                    if (rowPlants.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        } else {
            items(
                items = plants,
                key = { it.id },
                contentType = { "plant_card" }
            ) { plant ->
                SpaciousPlantCard(
                    plant = plant,
                    isSelectedInDualPane = isDualPaneMode && plant.id == selectedPlantId,
                    onCardSelect = if (isDualPaneMode) {
                        { onSelectPlant(plant) }
                    } else null,
                    onOpenTracker = { onSelectPlant(plant) },
                    onOpenCareSheet = { bottomSheetPlant = plant },
                    onStartTimer = { viewModel.startLightTimer(plant.id) },
                    onStageChange = { stage -> viewModel.updatePlantStage(plant.id, stage) },
                    onResumeMaintenance = { viewModel.resumeFromMaintenance(plant.id) }
                )
            }
        }
    }

    // Modal Bottom Sheet for Quick Care (Moves cluttered buttons off the card)
    bottomSheetPlant?.let { plant ->
        QuickCareBottomSheet(
            plant = plant,
            onDismiss = { bottomSheetPlant = null },
            onWaterClick = { ml -> viewModel.quickWater(plant.id, ml) },
            onMistClick = { viewModel.quickMist(plant.id) },
            onFertilizeClick = { viewModel.quickFertilize(plant.id) },
            onOpenCustomDialog = { customLogPlant = plant }
        )
    }

    // Custom Detailed Log Dialog
    customLogPlant?.let { plant ->
        AddCareLogDialog(
            plantName = plant.name,
            onDismiss = { customLogPlant = null },
            onSave = { action, water, ph, fertName, fertDose, ec, notes ->
                viewModel.addCareLog(
                    plantId = plant.id,
                    actionType = action,
                    waterAmountMl = water,
                    phLevel = ph,
                    fertilizerName = fertName,
                    fertilizerDose = fertDose,
                    ecPpm = ec,
                    notes = notes
                )
                customLogPlant = null
            }
        )
    }

        // Collapsible Floating Action Button above the floating bottom menu bar
        ExtendedFloatingActionButton(
            onClick = { showAddDialog = true },
            expanded = isFabExpanded,
            icon = {
                Icon(
                    imageVector = Icons.Filled.Eco,
                    contentDescription = strings.home.addCultivarDesc,
                    modifier = Modifier.size(24.dp)
                )
            },
            text = {
                Text(
                    text = strings.home.addPlantFab,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            },
            shape = CircleShape,
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 6.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .navigationBarsPadding()
                .padding(end = 20.dp, bottom = 100.dp)
                .testTag("fab_add_plant")
        )
    }

    if (showAddDialog) {
        AddPlantDialog(
            onDismiss = { showAddDialog = false },
            onSave = { name, strain, stage, preset, onHours, offHours, startMin, medium, potLiters, notes, iconKey ->
                viewModel.addPlant(
                    name = name,
                    strain = strain,
                    stage = stage,
                    preset = preset,
                    onHours = onHours,
                    offHours = offHours,
                    startMin = startMin,
                    medium = medium,
                    potLiters = potLiters,
                    notes = notes,
                    iconKey = iconKey
                )
                showAddDialog = false
            }
        )
    }
}

/**
 * Spacious per-cultivar summary card balancing status telemetry, stage editing, quick care,
 * and deep navigation into the real-time tracker without turning into a cramped spreadsheet.
 */
@Composable
private fun SpaciousPlantCard(
    plant: Plant,
    isSelectedInDualPane: Boolean = false,
    onCardSelect: (() -> Unit)? = null,
    onOpenTracker: () -> Unit,
    onOpenCareSheet: () -> Unit,
    onStartTimer: () -> Unit,
    onStageChange: (GrowthStage) -> Unit,
    onResumeMaintenance: () -> Unit
) {
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    val lightStatus = remember(plant, strings, activeLanguage) {
        LightCycleEngine.calculateStatus(plant, strings = strings, language = activeLanguage)
    }
    val daysInGrow = remember(plant.id, plant.plantedDate) {
        ((System.currentTimeMillis() - plant.plantedDate) / (1000 * 60 * 60 * 24)).coerceAtLeast(0) + 1
    }

    val isWaiting = lightStatus.isWaitingToStart
    val isRunning = lightStatus.isTimerRunning
    val isMaintenancePaused = lightStatus.isPausedForMaintenance || plant.isPausedForMaintenance
    val a11y = LocalAccessibilitySuite.current

    var showStageDialog by remember { mutableStateOf(false) }
    var showResumeConfirm by remember { mutableStateOf(false) }

    val cardColor = if (isSelectedInDualPane) {
        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.22f)
    } else {
        MaterialTheme.colorScheme.surface
    }
    val cardBorder = if (isSelectedInDualPane) {
        androidx.compose.foundation.BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
    } else {
        androidx.compose.foundation.BorderStroke(a11y.borderStrokeWidthDp, MaterialTheme.colorScheme.outlineVariant)
    }

    Surface(
        shape = RoundedCornerShape(28.dp),
        color = cardColor,
        border = cardBorder,
        modifier = Modifier
            .fillMaxWidth()
            .then(if (onCardSelect != null) Modifier.clickable(onClick = onCardSelect) else Modifier)
            .testTag("plant_card_${plant.id}")
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            // Plant Name, Strain, and Clickable Stage Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(42.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = PlantIconHelper.getPlantIcon(plant.iconKey),
                                contentDescription = plant.name,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }

                    Column {
                        Text(
                            text = bidiIsolateAuto(plant.name, activeLanguage),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = fmt(
                                strings.home.strainDayFormat,
                                bidiIsolateAuto(plant.strain, activeLanguage),
                                formatNativeInt(daysInGrow, activeLanguage)
                            ),
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Stage Badge - Tap to open detailed Stage Selection Dialog
                val activeStageLabel = strings.stageLabel(plant.stage)
                Surface(
                    shape = CircleShape,
                    color = a11y.stageBadgeBg,
                    border = if (a11y.isColorCorrectionActive || a11y.state.highContrastText) {
                        androidx.compose.foundation.BorderStroke(
                            a11y.borderStrokeWidthDp,
                            a11y.stageBadgeContent.copy(alpha = 0.55f)
                        )
                    } else null,
                    modifier = Modifier
                        .semantics(mergeDescendants = true) {
                            contentDescription = fmt(strings.home.stageBadgeDescFormat, activeStageLabel)
                        }
                        .clickable { showStageDialog = true }
                        .testTag("btn_stage_badge_${plant.id}")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = activeStageLabel,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = a11y.stageBadgeContent
                        )
                        Icon(
                            imageVector = Icons.Filled.Edit,
                            contentDescription = null,
                            tint = a11y.stageBadgeContent,
                            modifier = Modifier.size(12.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Photoperiod Light Cycle HUD Pill (auto-adapts colors & adds phase icons under OS color correction)
            val hudBg = when {
                isMaintenancePaused -> a11y.maintenanceBadgeBg
                isWaiting -> MaterialTheme.colorScheme.surfaceVariant
                !isRunning -> a11y.maintenanceBadgeBg
                lightStatus.isLightOn -> a11y.lightsOnBadgeBg
                else -> a11y.lightsOffBadgeBg
            }
            val hudAccent = when {
                isMaintenancePaused -> a11y.maintenanceAccent
                isWaiting -> MaterialTheme.colorScheme.onSurfaceVariant
                !isRunning -> a11y.maintenanceAccent
                lightStatus.isLightOn -> a11y.lightsOnAccent
                else -> a11y.lightsOffAccent
            }
            val hudBorderColor = when {
                isMaintenancePaused -> a11y.maintenanceAccent
                isWaiting -> MaterialTheme.colorScheme.outlineVariant
                !isRunning -> a11y.maintenanceAccent.copy(alpha = if (a11y.state.highContrastText) 0.9f else 0.55f)
                lightStatus.isLightOn -> a11y.lightsOnAccent.copy(alpha = if (a11y.state.highContrastText) 0.9f else 0.55f)
                else -> a11y.lightsOffAccent.copy(alpha = if (a11y.state.highContrastText) 0.9f else 0.5f)
            }
            val phaseText = if (isMaintenancePaused) strings.domain.phasePausedMaintenance else lightStatus.currentPhaseName
            val timeRemainingText = if (isMaintenancePaused) {
                strings.home.cycleCompleteReady
            } else if (isWaiting) {
                fmt(
                    strings.home.hoursReadyFormat,
                    formatNativeInt(lightStatus.hoursRemainingInPhase, activeLanguage)
                )
            } else {
                fmt(
                    strings.home.hoursMinsLeftFormat,
                    formatNativeInt(lightStatus.hoursRemainingInPhase, activeLanguage),
                    formatNativeInt(lightStatus.minutesRemainingInPhase, activeLanguage)
                )
            }
            val phaseIcon = when {
                isMaintenancePaused || !isRunning -> Icons.Filled.PauseCircle
                isWaiting -> Icons.Filled.Schedule
                lightStatus.isLightOn -> Icons.Filled.WbSunny
                else -> Icons.Filled.NightsStay
            }

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = hudBg,
                border = androidx.compose.foundation.BorderStroke(a11y.borderStrokeWidthDp, hudBorderColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics(mergeDescendants = true) {
                        contentDescription = fmt(strings.home.hudDescFormat, plant.name, phaseText, timeRemainingText)
                    }
            ) {
                FlowRow(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (a11y.useNonColorPatterns) {
                            Icon(
                                imageVector = phaseIcon,
                                contentDescription = null,
                                tint = hudAccent,
                                modifier = Modifier.size(14.dp)
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(hudAccent)
                            )
                        }
                        Text(
                            text = phaseText,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = hudAccent
                        )
                    }

                    Text(
                        text = timeRemainingText,
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Maintenance Banner & Resume Light Cycle Button
            if (isMaintenancePaused) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = a11y.maintenanceBadgeBg,
                    border = androidx.compose.foundation.BorderStroke(
                        a11y.borderStrokeWidthDp,
                        a11y.maintenanceAccent.copy(alpha = if (a11y.state.highContrastText) 0.9f else 0.45f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Build,
                                contentDescription = null,
                                tint = a11y.maintenanceAccent,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = strings.home.maintenanceBannerTitle,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = a11y.maintenanceAccent
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = strings.home.maintenanceBannerBody,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = { showResumeConfirm = true },
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = a11y.maintenanceCtaBg,
                                contentColor = a11y.maintenanceCtaContent
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("btn_resume_maintenance_${plant.id}")
                        ) {
                            // Keep PlayArrow unmirrored: play icons are universal even in RTL scripts
                            Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(strings.home.resumeLightCycle, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Quick Start Timer Button if Idle (Not started yet)
            if (isWaiting && !isMaintenancePaused) {
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = onStartTimer,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("btn_card_start_timer_${plant.id}")
                ) {
                    // Universal play triangle intentionally remains unmirrored in RTL
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = fmt(
                            strings.home.startLightCycleFormat,
                            formatNativeInt(plant.lightOnHours.toLong(), activeLanguage),
                            formatNativeInt(plant.lightOffHours.toLong(), activeLanguage)
                        ),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Two Clean, Primary Expressive Buttons with Fully Rounded Shape
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onOpenCareSheet,
                    shape = CircleShape,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("btn_care_options_${plant.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.WaterDrop,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(strings.home.careOptions, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }

                Button(
                    onClick = onOpenTracker,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("btn_open_tracker_${plant.id}")
                ) {
                    Text(strings.home.openTracker, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }

    // Confirmation dialog before resuming light cycle from maintenance
    if (showResumeConfirm) {
        AlertDialog(
            onDismissRequest = { showResumeConfirm = false },
            title = {
                Text(
                    text = strings.home.resumeConfirmTitle,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = fmt(
                        strings.home.resumeConfirmBodyFormat,
                        plant.name,
                        formatNativeInt(plant.lightOnHours.toLong(), activeLanguage)
                    )
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onResumeMaintenance()
                        showResumeConfirm = false
                    },
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text(strings.home.startNextCycle, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResumeConfirm = false }) {
                    Text(strings.common.cancel)
                }
            }
        )
    }

    // Detailed Stage Selection Dialog
    if (showStageDialog) {
        AlertDialog(
            onDismissRequest = { showStageDialog = false },
            title = {
                Text(
                    text = strings.home.changeStageTitle,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = fmt(strings.home.changeStagePromptFormat, plant.name),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    GrowthStage.entries.forEach { stage ->
                        val isSelected = plant.stage == stage
                        val stageLabel = strings.stageLabel(stage)
                        val onStr = formatNativeInt(stage.defaultOnHours.toLong(), activeLanguage)
                        val offStr = formatNativeInt(stage.defaultOffHours.toLong(), activeLanguage)
                        Surface(
                            shape = CircleShape,
                            color = if (isSelected) a11y.stageBadgeBg else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            border = androidx.compose.foundation.BorderStroke(
                                if (isSelected) 1.5.dp else a11y.borderStrokeWidthDp,
                                if (isSelected) a11y.stageBadgeContent else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .semantics(mergeDescendants = true) {
                                    selected = isSelected
                                    contentDescription = fmt(strings.home.stageOptionDescFormat, stageLabel, onStr, offStr)
                                }
                                .clickable {
                                    onStageChange(stage)
                                    showStageDialog = false
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    if (isSelected && a11y.useNonColorPatterns) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = null,
                                            tint = a11y.stageBadgeContent,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    } else {
                                        Surface(
                                            shape = CircleShape,
                                            color = if (isSelected) a11y.stageBadgeContent else MaterialTheme.colorScheme.outlineVariant,
                                            modifier = Modifier.size(7.dp)
                                        ) {}
                                    }
                                    Text(
                                        text = stageLabel,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) a11y.stageBadgeContent else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                Surface(
                                    shape = CircleShape,
                                    color = if (isSelected) a11y.stageBadgeContent else MaterialTheme.colorScheme.surfaceVariant,
                                    border = androidx.compose.foundation.BorderStroke(
                                        0.6.dp,
                                        if (isSelected) a11y.stageBadgeContent else MaterialTheme.colorScheme.outlineVariant
                                    )
                                ) {
                                    Text(
                                        text = bidiIsolateLtr(
                                            fmt(strings.home.hoursOnOffFormat, onStr, offStr),
                                            activeLanguage
                                        ),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) a11y.stageBadgeBg else MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { showStageDialog = false }) {
                    Text(strings.common.close)
                }
            }
        )
    }
}
