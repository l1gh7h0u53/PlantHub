/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.util

import android.content.Context
import android.content.Intent
import com.example.data.model.CareActionType
import com.example.data.model.CareLog
import com.example.data.model.PhotoEntry
import com.example.data.model.Plant
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.fmt
import com.example.i18n.formatNativeClockHourMinute
import com.example.i18n.formatNativeDate
import com.example.i18n.formatNativeDateTime
import com.example.i18n.formatNativeDecimal
import com.example.i18n.formatNativeInt
import com.example.i18n.locales.EnglishStrings

/**
 * Formats localized plain-text grow dossiers and hands them off to the Android share sheet for
 * growers who still enjoy reading logs like field notes from an expedition.
 */
object GrowExportUtil {

    /** Renders a complete localized text summary of cultivar metrics, care timeline, and Photo Vault entries. */
    fun generateGrowReport(
        plant: Plant,
        careLogs: List<CareLog>,
        photos: List<PhotoEntry>,
        strings: AppStrings = EnglishStrings,
        language: AppLanguage = strings.language
    ): String {
        val daysInGrow = ((System.currentTimeMillis() - plant.plantedDate) / (1000 * 60 * 60 * 24)).coerceAtLeast(0) + 1
        val totalWaterMl = careLogs.filter { it.actionType == CareActionType.WATER }.sumOf { it.waterAmountMl ?: 0 }
        val wateringCount = careLogs.count { it.actionType == CareActionType.WATER }
        val mistingCount = careLogs.count { it.actionType == CareActionType.MIST }
        val feedingCount = careLogs.count { it.actionType == CareActionType.FERTILIZE }
        val startHour = (plant.lightStartTimeMinute / 60).coerceIn(0, 23)
        val startMin = (plant.lightStartTimeMinute % 60).coerceIn(0, 59)

        return buildString {
            appendLine("==================================================")
            appendLine("   ${strings.export.bannerTitle}")
            appendLine("==================================================")
            appendLine(fmt(strings.export.labelPlantName, plant.name))
            appendLine(fmt(strings.export.labelStrain, plant.strain))
            appendLine(fmt(strings.export.labelStage, strings.stageLabel(plant.stage)))
            appendLine(
                fmt(
                    strings.export.labelPlantedDate,
                    formatNativeDate(plant.plantedDate, language),
                    formatNativeInt(daysInGrow, language)
                )
            )
            appendLine(fmt(strings.export.labelMedium, plant.medium))
            appendLine(fmt(strings.export.labelPotVolume, formatNativeDecimal(plant.potSizeLiters, 1, language)))
            appendLine(
                fmt(
                    strings.export.labelLightCycle,
                    fmt(
                        strings.export.lightCycleDetailFormat,
                        plant.lightCyclePreset,
                        formatNativeInt(plant.lightOnHours.toLong(), language),
                        formatNativeInt(plant.lightOffHours.toLong(), language)
                    )
                )
            )
            appendLine(fmt(strings.export.labelLightsStart, formatNativeClockHourMinute(startHour, startMin, language)))
            if (plant.notes.isNotBlank()) {
                appendLine(fmt(strings.export.labelNotes, plant.notes))
            }
            appendLine()
            appendLine(strings.export.sectionMetrics)
            appendLine(
                fmt(
                    strings.export.metricTotalWaterFormat,
                    formatNativeInt(totalWaterMl.toLong(), language),
                    formatNativeInt(wateringCount.toLong(), language)
                )
            )
            appendLine(fmt(strings.export.metricMistingFormat, formatNativeInt(mistingCount.toLong(), language)))
            appendLine(fmt(strings.export.metricFeedingFormat, formatNativeInt(feedingCount.toLong(), language)))
            appendLine(fmt(strings.export.metricPhotosFormat, formatNativeInt(photos.size.toLong(), language)))
            appendLine()
            appendLine(fmt(strings.export.sectionTimelineFormat, formatNativeInt(careLogs.size.toLong(), language)))
            if (careLogs.isEmpty()) {
                appendLine(strings.export.noCareLogs)
            } else {
                careLogs.forEachIndexed { index, log ->
                    val timestamp = formatNativeDateTime(log.timestamp, language)
                    appendLine("[$timestamp] #${formatNativeInt((index + 1).toLong(), language)} ${strings.careActionDisplayName(log.actionType)}")
                    when (log.actionType) {
                        CareActionType.WATER -> {
                            appendLine(
                                fmt(
                                    strings.export.waterDetailFormat,
                                    formatNativeInt((log.waterAmountMl ?: 0).toLong(), language),
                                    log.phLevel?.let { formatNativeDecimal(it, 1, language) } ?: strings.common.notAvailable
                                )
                            )
                        }
                        CareActionType.FERTILIZE -> {
                            appendLine(
                                fmt(
                                    strings.export.fertDetailFormat,
                                    log.fertilizerName ?: strings.common.customNutrient,
                                    log.fertilizerDose ?: strings.common.standardDose,
                                    log.ecPpm?.let { formatNativeInt(it.toLong(), language) } ?: strings.common.notAvailable
                                )
                            )
                        }
                        CareActionType.MIST -> {
                            appendLine(strings.export.foliarDetail)
                        }
                        CareActionType.DEFOLIATE, CareActionType.TRAIN, CareActionType.NOTE -> Unit
                    }
                    if (log.notes.isNotBlank()) {
                        appendLine(fmt(strings.export.notePrefixFormat, log.notes))
                    }
                }
            }
            appendLine()
            appendLine(strings.export.sectionVault)
            if (photos.isEmpty()) {
                appendLine(strings.export.noPhotos)
            } else {
                photos.forEach { p ->
                    val date = formatNativeDateTime(p.timestamp, language)
                    appendLine(
                        fmt(
                            strings.export.photoHeaderFormat,
                            date,
                            formatNativeInt(p.dayNumber.toLong(), language),
                            strings.stageLabel(p.stage),
                            p.title
                        )
                    )
                    if (p.canopyHeightCm != null) {
                        appendLine(fmt(strings.export.photoHeightFormat, formatNativeDecimal(p.canopyHeightCm!!, 1, language)))
                    }
                    if (p.observation.isNotBlank()) {
                        appendLine(fmt(strings.export.photoObsFormat, p.observation))
                    }
                }
            }
            appendLine()
            appendLine(strings.export.footerLine)
            appendLine(fmt(strings.export.timestampLabelFormat, formatNativeDateTime(System.currentTimeMillis(), language)))
        }
    }

    /** Opens Android's plain-text share chooser with the generated grow report ready to paste anywhere. */
    fun shareReport(
        context: Context,
        report: String,
        plantName: String,
        strings: AppStrings = AndroidLocaleStore.resolve(context).second
    ) {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, report)
            putExtra(Intent.EXTRA_SUBJECT, fmt(strings.export.shareSubjectFormat, plantName))
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, strings.export.shareChooserTitle)
        context.startActivity(shareIntent)
    }
}
