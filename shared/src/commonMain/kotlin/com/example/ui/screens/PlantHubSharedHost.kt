/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.AppDatabase
import com.example.data.model.CareActionType
import com.example.data.model.CareLog
import com.example.data.model.GrowthStage
import com.example.data.model.Plant
import com.example.data.repository.PlantRepository
import com.example.i18n.AppLanguage
import com.example.i18n.AppStringsRegistry
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.i18n.ProvideAppLocalization
import com.example.i18n.bidiIsolateAuto
import com.example.i18n.detectDeviceAppLanguage
import com.example.i18n.fmt
import com.example.i18n.formatNativeInt
import com.example.i18n.sortLanguagesAlphabetically
import com.example.ui.adaptive.ProvideStaticAdaptiveWindowSpec
import com.example.ui.components.FloatingBottomBar
import com.example.ui.components.GithubHeatmapGrid
import com.example.ui.components.LightCycleGauge
import com.example.ui.components.PlantIconHelper
import com.example.ui.components.PrivacyPolicyDialog
import com.example.ui.components.QuickCareBar
import com.example.ui.theme.PlantHubTheme
import com.example.ui.viewmodel.HeatmapViewMode
import com.example.ui.viewmodel.NavTab
import com.example.util.HeatmapCalculator
import com.example.util.LightCycleEngine
import com.example.util.currentTimeMillis
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

/**
 * Shared Compose Multiplatform root shell consumed by Desktop JVM and iOS hosts.
 *
 * Proves that Room KMP, [LightCycleEngine], [HeatmapCalculator], localized formatting, and our
 * Material 3 Expressive tour actually run off-Android instead of merely pretending to in slides.
 */
@Composable
fun PlantHubSharedHost(
    database: AppDatabase,
    platformLabel: String
) {
    val repository = remember(database) { PlantRepository(database) }
    val plants by repository.allPlants.collectAsState(initial = emptyList())
    val logs by repository.allCareLogs.collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()

    var activeLanguage by remember { mutableStateOf(detectDeviceAppLanguage()) }
    var showTour by remember { mutableStateOf(false) }
    var showPrivacy by remember { mutableStateOf(false) }
    var showLanguageSelector by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf(NavTab.HOME) }
    var heatmapViewMode by remember { mutableStateOf(HeatmapViewMode.WEEKS_16) }
    var selectedPlantId by remember { mutableStateOf<Long?>(null) }
    var clockMillis by remember { mutableLongStateOf(currentTimeMillis()) }

    LaunchedEffect(Unit) {
        while (isActive) {
            delay(1000)
            clockMillis = currentTimeMillis()
        }
    }

    PlantHubTheme(darkTheme = true, dynamicColor = false) {
        ProvideAppLocalization(language = activeLanguage) {
            val layoutDirection = LocalLayoutDirection.current
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                ProvideStaticAdaptiveWindowSpec(
                    maxWidth = maxWidth,
                    maxHeight = maxHeight,
                    layoutDirection = layoutDirection
                ) {
                    val strings = LocalAppStrings.current
                    val currentLang = LocalAppLanguage.current
            val activePlant = plants.find { it.id == selectedPlantId } ?: plants.firstOrNull()
            val fleetHeatmap = remember(logs, heatmapViewMode, strings, currentLang) {
                when (heatmapViewMode) {
                    HeatmapViewMode.YEARLY -> HeatmapCalculator.calculateYearly(logs, strings = strings, language = currentLang)
                    else -> HeatmapCalculator.calculate16Weeks(logs, strings = strings, language = currentLang)
                }
            }

            if (showTour) {
                OnboardingScreen(
                    onComplete = { openAdd ->
                        showTour = false
                        if (openAdd) {
                            scope.launch {
                                val newId = repository.insertPlant(
                                    Plant(
                                        name = "Northern Lights #1",
                                        strain = strings.domain.defaultStrainHybrid,
                                        stage = GrowthStage.VEGETATIVE,
                                        lightCyclePreset = strings.domain.preset18_6Full,
                                        lightOnHours = 18,
                                        lightOffHours = 6,
                                        lightStartTimeMinute = 480,
                                        medium = strings.domain.substrates.firstOrNull()?.name ?: "Coco Coir / Perlite",
                                        potSizeLiters = 15.0,
                                        plantedDate = currentTimeMillis(),
                                        notes = fmt(strings.domain.addedOnPlatformFormat, platformLabel)
                                    )
                                )
                                selectedPlantId = newId
                            }
                        }
                    }
                )
            } else if (showLanguageSelector) {
                SharedLanguageSelectorScreen(
                    onSelectLanguage = {
                        activeLanguage = it
                        showLanguageSelector = false
                    },
                    onClose = { showLanguageSelector = false }
                )
            } else {
                Scaffold(
                    bottomBar = {
                        FloatingBottomBar(
                            currentTab = selectedTab,
                            onTabSelected = { selectedTab = it }
                        )
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        LazyColumn(
                            modifier = Modifier
                                .widthIn(max = 680.dp)
                                .fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            item {
                                Surface(
                                    shape = RoundedCornerShape(24.dp),
                                    color = MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(20.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                                    ) {
                                        Surface(
                                            shape = CircleShape,
                                            color = MaterialTheme.colorScheme.primaryContainer,
                                            modifier = Modifier.size(44.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    imageVector = PlantIconHelper.OfficialCannabisIcon,
                                                    contentDescription = strings.common.appName,
                                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                                    modifier = Modifier.size(24.dp)
                                                )
                                            }
                                        }
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "${strings.common.appName} ($platformLabel)",
                                                style = MaterialTheme.typography.titleLarge,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = strings.sharedHost.engineSubtitle,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }

                            if (selectedTab == NavTab.SETTINGS) {
                                // Pill-shaped Language Selector directly above alerts & philosophy
                                item {
                                    Surface(
                                        onClick = { showLanguageSelector = true },
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .defaultMinSize(minHeight = 64.dp)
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
                                                        fontWeight = FontWeight.Bold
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
                                            Spacer(Modifier.width(8.dp))
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                                            ) {
                                                Surface(
                                                    shape = CircleShape,
                                                    color = MaterialTheme.colorScheme.secondaryContainer
                                                ) {
                                                    Text(
                                                        text = strings.languageName(currentLang),
                                                        style = MaterialTheme.typography.labelMedium,
                                                        fontWeight = FontWeight.Bold,
                                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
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

                                item {
                                    Surface(
                                        shape = RoundedCornerShape(22.dp),
                                        color = MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(18.dp),
                                            verticalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            Text(
                                                text = strings.sharedHost.tourAndPhilosophyTitle,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold
                                            )
                                            OutlinedButton(
                                                onClick = { showTour = true },
                                                shape = CircleShape,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Icon(Icons.Filled.Spa, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Spacer(Modifier.size(6.dp))
                                                Text(strings.settings.replayTourBtn, fontWeight = FontWeight.Bold)
                                            }
                                            OutlinedButton(
                                                onClick = { showPrivacy = true },
                                                shape = CircleShape,
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Icon(Icons.Filled.Shield, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Spacer(Modifier.size(6.dp))
                                                Text(strings.settings.privacySectionTitle, fontWeight = FontWeight.Bold)
                                            }
                                        }
                                    }
                                }
                            } else {
                                item {
                                    GithubHeatmapGrid(
                                        gridData = fleetHeatmap,
                                        currentViewMode = heatmapViewMode,
                                        onViewModeChange = { heatmapViewMode = it },
                                        title = strings.tracker.cultivationActivityDefault
                                    )
                                }

                                if (activePlant != null) {
                                    item {
                                        val status = remember(activePlant, clockMillis, strings, currentLang) {
                                            LightCycleEngine.calculateStatus(
                                                plant = activePlant,
                                                nowMillis = clockMillis,
                                                strings = strings,
                                                language = currentLang
                                            )
                                        }
                                        LightCycleGauge(
                                            status = status,
                                            onStartTimer = {
                                                scope.launch {
                                                    repository.updatePlant(
                                                        activePlant.copy(
                                                            isTimerRunning = true,
                                                            timerStartedAt = currentTimeMillis(),
                                                            timerPausedRemainingSec = null,
                                                            isPausedForMaintenance = false
                                                        )
                                                    )
                                                }
                                            },
                                            onPauseTimer = {
                                                scope.launch {
                                                    val rem = status.hoursRemainingInPhase * 3600L +
                                                        status.minutesRemainingInPhase * 60L +
                                                        status.secondsRemainingInPhase
                                                    repository.updatePlant(
                                                        activePlant.copy(
                                                            isTimerRunning = false,
                                                            timerPausedRemainingSec = rem,
                                                            isPausedForMaintenance = false
                                                        )
                                                    )
                                                }
                                            },
                                            onResetTimer = {
                                                scope.launch {
                                                    repository.updatePlant(
                                                        activePlant.copy(
                                                            isTimerRunning = false,
                                                            timerStartedAt = null,
                                                            timerPausedRemainingSec = null,
                                                            isPausedForMaintenance = false
                                                        )
                                                    )
                                                }
                                            }
                                        )
                                    }

                                    item {
                                        QuickCareBar(
                                            onWaterClick = { ml ->
                                                scope.launch {
                                                    repository.insertCareLog(
                                                        CareLog(
                                                            plantId = activePlant.id,
                                                            timestamp = currentTimeMillis(),
                                                            actionType = CareActionType.WATER,
                                                            waterAmountMl = ml,
                                                            notes = fmt(
                                                                strings.domain.quickWaterNoteFormat,
                                                                formatNativeInt(ml.toLong(), currentLang)
                                                            )
                                                        )
                                                    )
                                                }
                                            },
                                            onMistClick = {
                                                scope.launch {
                                                    repository.insertCareLog(
                                                        CareLog(
                                                            plantId = activePlant.id,
                                                            timestamp = currentTimeMillis(),
                                                            actionType = CareActionType.MIST,
                                                            notes = strings.domain.quickMistNote
                                                        )
                                                    )
                                                }
                                            },
                                            onFertilizeClick = {
                                                scope.launch {
                                                    repository.insertCareLog(
                                                        CareLog(
                                                            plantId = activePlant.id,
                                                            timestamp = currentTimeMillis(),
                                                            actionType = CareActionType.FERTILIZE,
                                                            fertilizerName = strings.domain.quickFeedName,
                                                            fertilizerDose = strings.domain.quickFeedDose,
                                                            notes = strings.domain.quickFeedNote
                                                        )
                                                    )
                                                }
                                            },
                                            onOpenCustomDialog = {}
                                        )
                                    }
                                } else {
                                    item {
                                        Surface(
                                            shape = RoundedCornerShape(22.dp),
                                            color = MaterialTheme.colorScheme.surface,
                                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(24.dp),
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                                verticalArrangement = Arrangement.spacedBy(10.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Filled.Eco,
                                                    contentDescription = null,
                                                    tint = MaterialTheme.colorScheme.primary,
                                                    modifier = Modifier.size(36.dp)
                                                )
                                                Text(
                                                    text = strings.home.emptyTitle,
                                                    style = MaterialTheme.typography.titleMedium,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                                    OutlinedButton(
                                                        onClick = { showTour = true },
                                                        shape = CircleShape
                                                    ) {
                                                        Text(strings.sharedHost.featureTourButton, fontWeight = FontWeight.Bold)
                                                    }
                                                    Button(
                                                        onClick = {
                                                            scope.launch {
                                                                val newId = repository.insertPlant(
                                                                    Plant(
                                                                        name = strings.domain.sampleCultivarName,
                                                                        strain = strings.domain.defaultStrainHybrid,
                                                                        stage = GrowthStage.VEGETATIVE,
                                                                        lightCyclePreset = strings.domain.preset18_6Full,
                                                                        lightOnHours = 18,
                                                                        lightOffHours = 6,
                                                                        lightStartTimeMinute = 480,
                                                                        medium = strings.domain.substrates.firstOrNull()?.name ?: "Living Soil",
                                                                        potSizeLiters = 11.0,
                                                                        plantedDate = currentTimeMillis()
                                                                    )
                                                                )
                                                                selectedPlantId = newId
                                                            }
                                                        },
                                                        shape = CircleShape
                                                    ) {
                                                        Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                                        Spacer(Modifier.size(4.dp))
                                                        Text(strings.sharedHost.addCultivarButton, fontWeight = FontWeight.Bold)
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                items(plants, key = { it.id }) { plant ->
                                    Surface(
                                        shape = RoundedCornerShape(20.dp),
                                        color = MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(16.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = bidiIsolateAuto(plant.name, currentLang),
                                                    style = MaterialTheme.typography.titleMedium,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    text = fmt(
                                                        strings.sharedHost.strainStageFormat,
                                                        bidiIsolateAuto(plant.strain, currentLang),
                                                        strings.stageLabel(plant.stage)
                                                    ),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            OutlinedButton(
                                                onClick = { selectedPlantId = plant.id },
                                                shape = CircleShape
                                            ) {
                                                // Universal play triangle remains unmirrored in RTL scripts
                                                Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Spacer(Modifier.size(4.dp))
                                                Text(strings.sharedHost.focusButton, fontWeight = FontWeight.Bold)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (showPrivacy) {
                PrivacyPolicyDialog(onDismiss = { showPrivacy = false })
            }
                }
            }
        }
    }
}

/**
 * Multiplatform language picker mirror for Desktop/iOS sorted alphabetically in the active locale
 * with zero flag emojis and native names upfront.
 */
@Composable
private fun SharedLanguageSelectorScreen(
    onSelectLanguage: (AppLanguage) -> Unit,
    onClose: () -> Unit
) {
    val activeLanguage = LocalAppLanguage.current
    val strings = LocalAppStrings.current
    var searchQuery by remember { mutableStateOf("") }

    val sortedLanguages = remember(activeLanguage, strings) {
        sortLanguagesAlphabetically(
            languages = AppLanguage.entries,
            activeLanguage = activeLanguage,
            nameProvider = { lang -> strings.languageName(lang) }
        )
    }

    val filteredLanguages = remember(sortedLanguages, searchQuery, strings) {
        val q = searchQuery.trim()
        if (q.isEmpty()) sortedLanguages
        else sortedLanguages.filter {
            strings.languageName(it).contains(q, ignoreCase = true) ||
                it.nativeName.contains(q, ignoreCase = true)
        }
    }

    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                IconButton(
                    onClick = onClose,
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = strings.languageSelector.backDesc
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = strings.languageSelector.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = strings.languageSelector.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text(strings.languageSelector.searchPlaceholder) },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Filled.Close, contentDescription = strings.languageSelector.clearSearchDesc)
                        }
                    }
                },
                singleLine = true,
                shape = CircleShape,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))
            if (filteredLanguages.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Filled.Translate, contentDescription = null)
                    Text(strings.languageSelector.emptySearchTitle, fontWeight = FontWeight.Bold)
                    Text(fmt(strings.languageSelector.emptySearchBodyFormat, searchQuery.trim()))
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(filteredLanguages, key = { it.bcp47Tag }) { lang ->
                        val isSelected = lang == activeLanguage
                        Surface(
                            onClick = { onSelectLanguage(lang) },
                            shape = CircleShape,
                            color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(
                                if (isSelected) 1.5.dp else 1.dp,
                                if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 52.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = lang.nativeName,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold
                                    )
                                    Text(
                                        text = strings.languageName(lang),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (isSelected) {
                                            MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        }
                                    )
                                }
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = strings.common.selected,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
