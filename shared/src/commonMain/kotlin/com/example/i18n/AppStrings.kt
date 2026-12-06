/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example.i18n

import com.example.data.model.CareActionType
import com.example.data.model.GrowthStage
import com.example.ui.viewmodel.NavTab

/**
 * Pure Kotlin Multiplatform positional placeholder formatter.
 *
 * Replaces `%1$s`..`%9$s` and sequential `%s` markers without relying on JVM-only `String.format`,
 * because iOS and Desktop targets still treat `java.lang.String.format` like a foreign concept.
 */
fun fmt(template: String, vararg args: Any?): String {
    var result = template
    args.forEachIndexed { index, arg ->
        val token = "%${index + 1}\$s"
        if (result.contains(token)) {
            result = result.replace(token, arg?.toString().orEmpty())
        }
    }
    if (result.contains("%s")) {
        for (arg in args) {
            val pos = result.indexOf("%s")
            if (pos < 0) break
            result = result.substring(0, pos) + arg?.toString().orEmpty() + result.substring(pos + 2)
        }
    }
    return result
}

data class SubstrateSpec(
    val name: String,
    val category: String,
    val description: String
)

data class LocalizedPrivacyHighlight(
    val title: String,
    val description: String
)

data class LocalizedOnboardingStep(
    val title: String,
    val subtitle: String,
    val categoryLabel: String,
    val friendlyIntro: String,
    val friendlyBullets: List<String>,
    val technicalIntro: String,
    val technicalSpecs: List<String>
)

data class LocalizedDisclosureCard(
    val badge: String,
    val title: String,
    val description: String
)

data class LocalizedReleaseHighlight(
    val title: String,
    val description: String
)

enum class ReleaseBadgeKind {
    CURRENT, STABLE, FOUNDATION
}

data class LocalizedReleaseStrings(
    val version: String,
    val badgeKind: ReleaseBadgeKind,
    val releaseTitle: String,
    val date: String,
    val highlights: List<LocalizedReleaseHighlight>,
    val architecturalSummary: String
)

data class CommonStrings(
    val appName: String,
    val close: String,
    val cancel: String,
    val save: String,
    val delete: String,
    val ok: String,
    val reset: String,
    val update: String,
    val expand: String,
    val collapse: String,
    val selected: String,
    val notSelected: String,
    val zoom: String,
    val inspect: String,
    val edit: String,
    val dayUpperFormat: String,
    val dayTitleFormat: String,
    val dayAxisShortFormat: String,
    val daysShortFormat: String,
    val cmUnit: String,
    val mlUnit: String,
    val litersUnit: String,
    val hoursShortUnit: String,
    val minutesShortUnit: String,
    val secondsShortUnit: String,
    val standardDose: String,
    val customNutrient: String,
    val notAvailable: String
)

data class NavStrings(
    val plants: String,
    val tracker: String,
    val vault: String,
    val settings: String
)

data class DomainStrings(
    val stageGermination: String,
    val stageSeedling: String,
    val stageVegetative: String,
    val stageFlowering: String,
    val stageAutoflower: String,
    val stageFlushing: String,
    val stageDryingCuring: String,
    val stageHarvested: String,
    val careWater: String,
    val careMist: String,
    val careFertilize: String,
    val careDefoliate: String,
    val careTrain: String,
    val careNote: String,
    val careWaterShort: String,
    val careMistShort: String,
    val careFertilizeShort: String,
    val careDefoliateShort: String,
    val careTrainShort: String,
    val careNoteShort: String,
    val iconBonsai: String,
    val iconCannabis: String,
    val iconFlower: String,
    val iconHerb: String,
    val iconSeedling: String,
    val iconTropical: String,
    val preset18_6Full: String,
    val preset12_12Full: String,
    val preset20_4Full: String,
    val preset18_6Chip: String,
    val preset12_12Chip: String,
    val preset20_4Chip: String,
    val phaseLightsOn24_0: String,
    val phasePausedMaintenance: String,
    val phaseWaitingToStart: String,
    val phasePaused: String,
    val phaseLightsOn: String,
    val phaseLightsOff: String,
    val timeContinuous: String,
    val timeOffCycleComplete: String,
    val timeAwaitingMaintenance: String,
    val timeNotStartedYet: String,
    val timeStartsOnActivation: String,
    val timePaused: String,
    val substrates: List<SubstrateSpec>,
    val unknownCultivar: String,
    val restoredCultivar: String,
    val importedCultivar: String,
    val heritageHybrid: String,
    val defaultStrainHybrid: String,
    val defaultPhotoTitleFormat: String,
    val milestonePhotoFallback: String,
    val quickWaterNoteFormat: String,
    val quickMistNote: String,
    val quickFeedName: String,
    val quickFeedDose: String,
    val quickFeedNote: String,
    val dayPhotoLogFormat: String,
    val sampleCultivarName: String,
    val addedOnPlatformFormat: String
)

data class HomeStrings(
    val subtitle: String,
    val activeCultivarIconDesc: String,
    val fleetCareActivityTitle: String,
    val activePlantsTitleFormat: String,
    val emptyTitle: String,
    val emptyBody: String,
    val addFirstPlant: String,
    val addPlantFab: String,
    val addCultivarDesc: String,
    val strainDayFormat: String,
    val stageBadgeDescFormat: String,
    val hudDescFormat: String,
    val cycleCompleteReady: String,
    val hoursReadyFormat: String,
    val hoursMinsLeftFormat: String,
    val maintenanceBannerTitle: String,
    val maintenanceBannerBody: String,
    val resumeLightCycle: String,
    val startLightCycleFormat: String,
    val careOptions: String,
    val openTracker: String,
    val resumeConfirmTitle: String,
    val resumeConfirmBodyFormat: String,
    val startNextCycle: String,
    val changeStageTitle: String,
    val changeStagePromptFormat: String,
    val stageOptionDescFormat: String,
    val hoursOnOffFormat: String
)

data class TrackerStrings(
    val noCultivarSelected: String,
    val noCultivarHint: String,
    val editPlantDesc: String,
    val deletePlantDesc: String,
    val mediumLabel: String,
    val potSizeLabel: String,
    val photoperiodLabel: String,
    val notesPrefix: String,
    val careLogsActionsHeader: String,
    val allCareOptions: String,
    val activityMatrixTitleFormat: String,
    val todaysCareActionsFormat: String,
    val careTimelineFormat: String,
    val todaySubtitle: String,
    val allHistorySubtitle: String,
    val todayOnlyChip: String,
    val allHistoryChip: String,
    val noCareToday: String,
    val noCareYet: String,
    val noCareTodayHint: String,
    val noCareYetHint: String,
    val deleteConfirmTitleFormat: String,
    val deleteConfirmBody: String,
    val careItemPhFormat: String,
    val careItemEcFormat: String,
    val careItemTalkBackFormat: String,
    val gaugeStatusDescFormat: String,
    val initialDurationHeader: String,
    val timeRemainingHeader: String,
    val idlePercentLabel: String,
    val percentElapsedFormat: String,
    val kickoffFormat: String,
    val nextSwitchFormat: String,
    val startLightCycleNow: String,
    val pauseTimer: String,
    val resumeLightCycle: String,
    val resume: String,
    val gaugeResumeConfirmBodyFormat: String,
    val cultivationActivityDefault: String,
    val commitsLoggedFormat: String,
    val commitsPastPeriodFormat: String,
    val streakIconDesc: String,
    val streakBadgeFormat: String,
    val streakTalkBackFormat: String,
    val view16Weeks: String,
    val viewYearly: String,
    val viewMonthFocus: String,
    val dayAxisLabels: List<String>,
    val legendLess: String,
    val legendMore: String,
    val noCareOnDate: String,
    val heatmapCellTalkBackFormat: String,
    val heatmapWaterFormat: String,
    val heatmapPhFormat: String,
    val heatmapFertNameFormat: String,
    val heatmapFertDoseFormat: String,
    val logCustomCareDesc: String,
    val logAction: String,
    val quickWater250Chip: String,
    val quickWater500Chip: String,
    val quickWater250Desc: String,
    val quickWater500Desc: String,
    val foliarMist: String,
    val quickMistDesc: String,
    val feedNpk: String,
    val quickFeedDesc: String,
    val careOptionsTitle: String,
    val careOptionsSubtitleFormat: String,
    val water250Title: String,
    val water250Subtitle: String,
    val water500Title: String,
    val water500Subtitle: String,
    val mistSubtitle: String,
    val feedSubtitle: String,
    val detailedCareTitle: String,
    val detailedCareSubtitle: String,
    val emergencyWarningDesc: String,
    val emergencyTitle: String,
    val emergencySubtitle: String,
    val emergencyWarningBodyFormat: String,
    val keepAsIs: String,
    val yesEditPlant: String,
    val editRecordTitle: String,
    val editRecordSubtitle: String,
    val plantIdentifierLabel: String,
    val plantIdentifierBlankError: String,
    val strainLabel: String,
    val strainPlaceholder: String,
    val dayAmountLabel: String,
    val dayPrefix: String,
    val resetDay1: String,
    val dayCounterPreviewFormat: String,
    val invalidDayError: String,
    val saveChanges: String,
    val newCultivarTitle: String,
    val plantIdentifierHint: String,
    val strainLineageLabel: String,
    val botanicalIconHeader: String,
    val currentGrowthStageHeader: String,
    val lightCyclePhotoperiodHeader: String,
    val lightTurnOnTimeHeader: String,
    val turnOnScheduleLabel: String,
    val turnOnTimeDesc: String,
    val selectTime: String,
    val growMediumHeader: String,
    val substrateLabel: String,
    val selectSubstrateHeader: String,
    val standardMixesCountFormat: String,
    val containerVolumeLabel: String,
    val notesAndStrategyLabel: String,
    val createPlant: String,
    val selectTurnOnTimeTitle: String,
    val confirmTime: String,
    val logCultivationCareTitle: String,
    val careActionForFormat: String,
    val waterVolumeLabel: String,
    val waterPhLabel: String,
    val fertilizerFormulaLabel: String,
    val dosageLabel: String,
    val ecPpmLabel: String,
    val observationNotesLabel: String,
    val saveLog: String
)

data class VaultStrings(
    val noCultivarSelected: String,
    val noCultivarHint: String,
    val progressionVaultTitle: String,
    val headerSubtitleWeek1Format: String,
    val headerSubtitleMilestonesFormat: String,
    val mandatoryBannerText: String,
    val privateSandboxText: String,
    val earlyTimelineHeaderFormat: String,
    val weeklyTimelineHeaderFormat: String,
    val week1OpenBadge: String,
    val sevenDayLockBadge: String,
    val week1BannerTitle: String,
    val week1BannerBody: String,
    val lockBannerTitle: String,
    val lockBannerBodyFormat: String,
    val emptyTitle: String,
    val emptyBody: String,
    val attachPhoto: String,
    val takeDailyPhoto: String,
    val closePhotoActionsDesc: String,
    val addOrTakePhotoDesc: String,
    val unableToLaunchCameraFormat: String,
    val lightboxTitleFormat: String,
    val canopyHeightFormat: String,
    val editDayNotes: String,
    val deleteDialogTitle: String,
    val deleteDialogBodyFormat: String,
    val updatedCheckpointToastFormat: String,
    val weeklyComparisonTitle: String,
    val weeklyComparisonSubtitle: String,
    val unlockedBadge: String,
    val lockedBadge: String,
    val weeklyLockedExplain: String,
    val sideBySideCards: String,
    val abInstantFlip: String,
    val baselineDayFormat: String,
    val afterDayFormat: String,
    val showingAfterFormat: String,
    val showingBeforeFormat: String,
    val flipToBefore: String,
    val flipToAfter: String,
    val verticalStretchLabel: String,
    val milestoneBaseline: String,
    val milestoneWeekFormat: String,
    val milestoneGeneric: String,
    val milestoneCardDescFormat: String,
    val editCheckpointDesc: String,
    val deleteEntryDesc: String,
    val canopyShortFormat: String,
    val saveCheckpointTitle: String,
    val selectedPhotoDesc: String,
    val dayNumberLabel: String,
    val logTitleLabel: String,
    val heightInputLabel: String,
    val observationsInputLabel: String,
    val defaultProgressTitleFormat: String,
    val saveCheckpointBtn: String,
    val editCheckpointTitle: String,
    val checkpointTitleLabel: String,
    val editHeightLabel: String,
    val editObsLabel: String,
    val archivedBadge: String,
    val fallbackTitle: String,
    val archivedNote: String,
    val expandedState: String,
    val collapsedState: String,
    val analyticsTitle: String,
    val noPhotosLogged: String,
    val baselineEstablished: String,
    val daysElapsedSummaryFormat: String,
    val collapseAnalyticsDesc: String,
    val expandAnalyticsDesc: String,
    val noProgressionTitle: String,
    val noProgressionBody: String,
    val baselineSetTitleFormat: String,
    val baselineSetBodyFormat: String,
    val totalElapsedLabel: String,
    val totalElapsedValueFormat: String,
    val photosLoggedLabel: String,
    val photosLoggedValueFormat: String,
    val milestonesLabel: String,
    val milestonesValueFormat: String,
    val elapsedDaysCurve: String,
    val checkpointsCountFormat: String,
    val statDescFormat: String,
    val chartTalkBackFormat: String,
    val milestoneChip: String,
    val stagePhotoDescFormat: String,
    val inspectPhoto: String,
    val closeTooltipDesc: String
)

data class SettingsStrings(
    val title: String,
    val subtitle: String,
    val appearanceTitle: String,
    val appearanceSubtitle: String,
    val themeDark: String,
    val themeLight: String,
    val themeSystem: String,
    val monetTitle: String,
    val monetOption: String,
    val standardOption: String,
    val languageTitle: String,
    val languageSubtitle: String,
    val languageCardDescFormat: String,
    val alertsTitle: String,
    val alertsSubtitle: String,
    val wateringAlertsTitle: String,
    val wateringAlertsSubtitle: String,
    val alertsEnabledBtn: String,
    val alertsDisabledBtn: String,
    val maintenanceSystemActive: String,
    val onDeviceBadge: String,
    val liveChipTitle: String,
    val liveChipEnabledDesc: String,
    val liveChipDisabledDesc: String,
    val liveChipOnBtn: String,
    val liveChipOffBtn: String,
    val wateringAlertChip: String,
    val lightOffAlertChip: String,
    val generalAlertChip: String,
    val grantPermissionChip: String,
    val liveTimerChip: String,
    val storageTitle: String,
    val storageSubtitle: String,
    val metricActiveCultivars: String,
    val metricCareCommits: String,
    val metricVaultPhotos: String,
    val metricCloudCalls: String,
    val metricOfflineValue: String,
    val databaseBackupTitle: String,
    val databaseBackupSubtitle: String,
    val weeklyBackupTitle: String,
    val weeklyBackupSubtitle: String,
    val destinationFolder: String,
    val noFolderSelected: String,
    val selectFolder: String,
    val changeFolder: String,
    val lastBackupFormat: String,
    val backupNowBtn: String,
    val folderSelectedToastFormat: String,
    val backupSavedToastFormat: String,
    val backupFailedToast: String,
    val exportImportTitle: String,
    val exportImportSubtitle: String,
    val manualExportHeader: String,
    val exportZipTitle: String,
    val exportZipSubtitle: String,
    val exportJsonBtn: String,
    val exportCsvBtn: String,
    val manualImportHeader: String,
    val importZipJsonTitle: String,
    val importZipJsonSubtitle: String,
    val importCsvBtn: String,
    val zipExportSuccessToast: String,
    val zipExportFailToast: String,
    val jsonExportSuccessToast: String,
    val csvExportSuccessToast: String,
    val exportFailToast: String,
    val parseBackupFail: String,
    val parseCsvFail: String,
    val hardwareSandboxedLabel: String,
    val reloadStarterBtn: String,
    val changelogSectionTitle: String,
    val changelogSectionSubtitle: String,
    val changelogPreviewVersion: String,
    val changelogPreviewBadge: String,
    val viewFullReleaseNotesBtn: String,
    val replayTourBtn: String,
    val privacySectionTitle: String,
    val privacySectionSubtitle: String,
    val privacyBadgeActive: String,
    val privacyHighlightBadge: String,
    val privacySummary: String,
    val privacyHighlights: List<LocalizedPrivacyHighlight>,
    val viewFullPrivacyBtn: String,
    val reloadDialogTitle: String,
    val reloadDialogBody: String,
    val reloadConfirmBtn: String,
    val restoreDialogTitle: String,
    val restoreDialogIntroFormat: String,
    val detectedRecords: String,
    val recordCultivarsFormat: String,
    val recordLogsFormat: String,
    val recordPhotosBundledFormat: String,
    val recordPhotosSimpleFormat: String,
    val recordRemindersFormat: String,
    val fullResBannerTitle: String,
    val fullResBannerBodyFormat: String,
    val restoreWarning: String,
    val replaceAndRestoreBtn: String,
    val importFailedTitle: String,
    val formatZipBundle: String,
    val formatJson: String,
    val formatCsv: String,
    val restoredPhotosBundledDetailFormat: String,
    val restoredPhotosVaultDetailFormat: String,
    val restoreSuccessToastFormat: String,
    val restoreFailToast: String
)

data class LanguageSelectorStrings(
    val title: String,
    val subtitle: String,
    val searchPlaceholder: String,
    val clearSearchDesc: String,
    val backDesc: String,
    val activeBadge: String,
    val emptySearchTitle: String,
    val emptySearchBodyFormat: String,
    val resultsCountFormat: String
)

data class TourStrings(
    val headerTitle: String,
    val skipTour: String,
    val stepProgressFormat: String,
    val nextFeature: String,
    val cleanGarden: String,
    val addFirstPlant: String,
    val simpleGuide: String,
    val technicalDetails: String,
    val steps: List<LocalizedOnboardingStep>
)

data class PrivacyStrings(
    val title: String,
    val subtitle: String,
    val cards: List<LocalizedDisclosureCard>,
    val agreeButton: String
)

data class NotificationStrings(
    val careChannelName: String,
    val careChannelDesc: String,
    val liveChannelName: String,
    val liveChannelDesc: String,
    val careAlertTitleFormat: String,
    val lightsOffAlertTitleFormat: String,
    val lightsOffAlertBody: String,
    val waterAlertTitleFormat: String,
    val waterAlertBody: String,
    val livePhaseOn: String,
    val livePhaseOff: String,
    val nextPhaseOn: String,
    val nextPhaseOff: String,
    val chipWait: String,
    val chipPause: String,
    val chipPaused: String,
    val durationHourMinFormat: String,
    val durationMinSecFormat: String,
    val durationSecFormat: String,
    val liveContentTextFormat: String,
    val placeholderTitle: String,
    val placeholderBody: String,
    val defaultCultivarName: String,
    val defaultPlantNameFallback: String,
    val testWaterAction: String,
    val testHydrationMessage: String,
    val testPresetFormat: String
)

data class ExportStrings(
    val bannerTitle: String,
    val labelPlantName: String,
    val labelStrain: String,
    val labelStage: String,
    val labelPlantedDate: String,
    val daySuffixFormat: String,
    val labelMedium: String,
    val labelPotVolume: String,
    val labelLightCycle: String,
    val lightCycleDetailFormat: String,
    val labelLightsStart: String,
    val labelNotes: String,
    val sectionMetrics: String,
    val metricTotalWaterFormat: String,
    val metricMistingFormat: String,
    val metricFeedingFormat: String,
    val metricPhotosFormat: String,
    val sectionTimelineFormat: String,
    val noCareLogs: String,
    val waterDetailFormat: String,
    val fertDetailFormat: String,
    val foliarDetail: String,
    val notePrefixFormat: String,
    val sectionVault: String,
    val noPhotos: String,
    val photoHeaderFormat: String,
    val photoHeightFormat: String,
    val photoObsFormat: String,
    val footerLine: String,
    val timestampLabelFormat: String,
    val shareSubjectFormat: String,
    val shareChooserTitle: String
)

data class BackupErrorStrings(
    val zipOpenFailed: String,
    val zipMissingDatabaseJson: String,
    val invalidZipFormat: String,
    val fileOpenFailed: String,
    val fileEmpty: String,
    val noValidRecords: String,
    val parseFailedFormat: String,
    val rootStorage: String,
    val selectedFolder: String
)

data class ChangelogStrings(
    val screenTitle: String,
    val screenSubtitle: String,
    val dialogTitle: String,
    val dialogSubtitle: String,
    val closeButton: String,
    val architectureHeader: String,
    val statusCurrent: String,
    val statusStable: String,
    val statusFoundation: String,
    val releases: List<LocalizedReleaseStrings>
)

data class SharedHostStrings(
    val engineSubtitle: String,
    val tourAndPhilosophyTitle: String,
    val focusButton: String,
    val featureTourButton: String,
    val addCultivarButton: String,
    val strainStageFormat: String
)

data class SecurityStrings(
    val settingsTitle: String,
    val settingsSubtitle: String,
    val appLockTitle: String,
    val appLockSubtitle: String,
    val vaultLockTitle: String,
    val vaultLockSubtitle: String,
    val lockNowBtn: String,
    val lockVaultDesc: String,
    val enrollRequiredTitle: String,
    val enrollRequiredBody: String,
    val openDeviceSecurityBtn: String,
    val hardwareUnavailableMessage: String,
    val promptAppTitle: String,
    val promptAppSubtitle: String,
    val promptVaultTitle: String,
    val promptVaultSubtitle: String,
    val promptVerifyTitle: String,
    val promptVerifySubtitle: String,
    val promptNegativeCancel: String,
    val lockScreenAppTitle: String,
    val lockScreenAppBody: String,
    val lockScreenVaultTitle: String,
    val lockScreenVaultBody: String,
    val unlockWithBiometricsBtn: String,
    val authCancelledMessage: String,
    val authFailedFormat: String,
    val protectedBadge: String,
    val screenPrivacyBadge: String
)

/**
 * Complete multiplatform localization bundle for a single [AppLanguage].
 *
 * Every UI surface, notification, chip, onboarding tour, privacy disclosure, backup error, export,
 * TalkBack description, and 12-version historical changelog lives inside this giant constructor so
 * adding one string requires updating 28 files—a bold commitment to compile-time guilt.
 */
data class AppStrings(
    val language: AppLanguage,
    val common: CommonStrings,
    val nav: NavStrings,
    val domain: DomainStrings,
    val home: HomeStrings,
    val tracker: TrackerStrings,
    val vault: VaultStrings,
    val settings: SettingsStrings,
    val languageSelector: LanguageSelectorStrings,
    val tour: TourStrings,
    val privacy: PrivacyStrings,
    val notifications: NotificationStrings,
    val export: ExportStrings,
    val backupErrors: BackupErrorStrings,
    val changelog: ChangelogStrings,
    val sharedHost: SharedHostStrings,
    val security: SecurityStrings,
    /**
     * Localized display name (NO flag emojis) for every supported [AppLanguage],
     * written in [language] so the language picker sorts cleanly under active collation.
     */
    val languageNames: Map<AppLanguage, String>
) {
    /** Looks up the localized name of [target] in the active UI language, falling back to BCP-47 if missing. */
    fun languageName(target: AppLanguage): String =
        languageNames[target] ?: target.bcp47Tag

    /** Maps a top-level [NavTab] to its bottom-bar label. */
    fun navTabTitle(tab: NavTab): String = when (tab) {
        NavTab.HOME -> nav.plants
        NavTab.DETAIL -> nav.tracker
        NavTab.VAULT -> nav.vault
        NavTab.SETTINGS -> nav.settings
    }

    /** Resolves the human-readable localized label for a botanical [GrowthStage]. */
    fun stageLabel(stage: GrowthStage): String = when (stage) {
        GrowthStage.GERMINATION -> domain.stageGermination
        GrowthStage.SEEDLING -> domain.stageSeedling
        GrowthStage.VEGETATIVE -> domain.stageVegetative
        GrowthStage.FLOWERING -> domain.stageFlowering
        GrowthStage.AUTOFLOWER -> domain.stageAutoflower
        GrowthStage.FLUSHING -> domain.stageFlushing
        GrowthStage.DRYING_CURING -> domain.stageDryingCuring
        GrowthStage.HARVESTED -> domain.stageHarvested
    }

    /** Resolves the full localized verb/noun for a [CareActionType] in dialogs and timelines. */
    fun careActionDisplayName(action: CareActionType): String = when (action) {
        CareActionType.WATER -> domain.careWater
        CareActionType.MIST -> domain.careMist
        CareActionType.FERTILIZE -> domain.careFertilize
        CareActionType.DEFOLIATE -> domain.careDefoliate
        CareActionType.TRAIN -> domain.careTrain
        CareActionType.NOTE -> domain.careNote
    }

    /** Short two-letter code for dense action badges where real estate is at a premium. */
    fun careActionShortCode(action: CareActionType): String = when (action) {
        CareActionType.WATER -> domain.careWaterShort
        CareActionType.MIST -> domain.careMistShort
        CareActionType.FERTILIZE -> domain.careFertilizeShort
        CareActionType.DEFOLIATE -> domain.careDefoliateShort
        CareActionType.TRAIN -> domain.careTrainShort
        CareActionType.NOTE -> domain.careNoteShort
    }

    /** Translates a stored icon key into its localized botanical category name, defaulting to cannabis. */
    fun botanicalIconLabel(key: String): String = when (key.lowercase()) {
        "bonsai" -> domain.iconBonsai
        "cannabis" -> domain.iconCannabis
        "flower" -> domain.iconFlower
        "herb" -> domain.iconHerb
        "seedling" -> domain.iconSeedling
        "tropical" -> domain.iconTropical
        else -> domain.iconCannabis
    }

    /** Computes the vault milestone badge label for [dayNumber] (Day 1 baseline, weekly marks, or generic). */
    fun milestoneTagForDay(dayNumber: Int): String = when {
        dayNumber == 1 -> vault.milestoneBaseline
        dayNumber % 7 == 0 -> fmt(vault.milestoneWeekFormat, dayNumber / 7)
        else -> vault.milestoneGeneric
    }

    /** Maps a release's lifecycle [ReleaseBadgeKind] to its localized pill text. */
    fun releaseStatusLabel(kind: ReleaseBadgeKind): String = when (kind) {
        ReleaseBadgeKind.CURRENT -> changelog.statusCurrent
        ReleaseBadgeKind.STABLE -> changelog.statusStable
        ReleaseBadgeKind.FOUNDATION -> changelog.statusFoundation
    }
}
