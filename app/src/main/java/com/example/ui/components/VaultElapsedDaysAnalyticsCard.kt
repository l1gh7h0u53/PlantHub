/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.data.model.PhotoEntry
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.i18n.bidiIsolateAuto
import com.example.i18n.bidiIsolateLtr
import com.example.i18n.fmt
import com.example.i18n.formatNativeDate
import com.example.i18n.formatNativeDecimal
import com.example.i18n.formatNativeInt
import com.example.i18n.locales.EnglishStrings
import com.example.ui.theme.LocalAccessibilitySuite
import java.io.File
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.max

/**
 * Single plotted node on the Photo Vault's elapsed-days progression curve.
 */
data class TimelineChartPoint(
    val photo: PhotoEntry,
    val index: Int,
    val elapsedDays: Float,
    val isMilestone: Boolean,
    val formattedDate: String,
    val dayLabel: String
)

/**
 * Computes the horizontal pixel coordinate for timeline point [index] so both Canvas drawing
 * and touch hit-testing agree on LTR (left-to-right) vs. RTL (right-to-left) chronology.
 */
internal fun computeTimelinePointX(
    index: Int,
    pointCount: Int,
    paddingLeftPx: Float,
    paddingRightPx: Float,
    canvasWidthPx: Float,
    isRtl: Boolean
): Float {
    val chartWidth = (canvasWidthPx - paddingLeftPx - paddingRightPx).coerceAtLeast(0f)
    val stepX = if (pointCount > 1) chartWidth / (pointCount - 1) else chartWidth
    return if (!isRtl) {
        paddingLeftPx + (index * stepX)
    } else {
        (canvasWidthPx - paddingRightPx) - (index * stepX)
    }
}

/**
 * Turns a messy list of photo timestamps into chronological elapsed-day curve points.
 * Falls back to `dayNumber` deltas if someone snapped five milestone photos in five minutes.
 */
fun calculateTimelineChartPoints(
    photos: List<PhotoEntry>,
    strings: AppStrings = EnglishStrings,
    language: AppLanguage = strings.language
): List<TimelineChartPoint> {
    if (photos.isEmpty()) return emptyList()
    // Chronological order based on dayNumber and timestamp
    val sorted = photos.sortedWith(compareBy({ it.dayNumber }, { it.timestamp }))
    val firstPhoto = sorted.first()
    val firstTimestamp = firstPhoto.timestamp

    return sorted.mapIndexed { index, photo ->
        val rawDiffDays = (photo.timestamp - firstTimestamp).toDouble() / (1000.0 * 60 * 60 * 24)
        val elapsedDays = if (rawDiffDays >= 0.05) {
            rawDiffDays.toFloat()
        } else {
            // If timestamps were taken in rapid succession or simulated on the same day,
            // fall back to dayNumber progression so the curve is distinct and educational.
            (photo.dayNumber - firstPhoto.dayNumber).coerceAtLeast(0).toFloat()
        }
        val isMilestone = photo.dayNumber == 1 || (photo.dayNumber % 7 == 0)

        TimelineChartPoint(
            photo = photo,
            index = index,
            elapsedDays = elapsedDays,
            isMilestone = isMilestone,
            formattedDate = formatNativeDate(photo.timestamp, language),
            dayLabel = fmt(strings.common.dayTitleFormat, formatNativeInt(photo.dayNumber.toLong(), language))
        )
    }
}

/**
 * Expandable analytics card displaying the interactive timeline curve of elapsed days
 * since the first photo was taken, with tap-activated preview tooltip.
 */
@Composable
fun VaultElapsedDaysAnalyticsCard(
    photos: List<PhotoEntry>,
    onPhotoClick: (PhotoEntry) -> Unit,
    modifier: Modifier = Modifier,
    isExpanded: Boolean = true,
    onExpandedChange: (Boolean) -> Unit = {}
) {
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    val points = remember(photos, strings, activeLanguage) {
        calculateTimelineChartPoints(photos, strings = strings, language = activeLanguage)
    }
    var selectedPoint by remember(points) { mutableStateOf<TimelineChartPoint?>(points.lastOrNull()) }

    val chevronRotation by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        label = "analytics_chevron_rotation"
    )

    val maxElapsed = points.maxOfOrNull { it.elapsedDays } ?: 0f
    val milestoneCount = points.count { it.isMilestone }
    val a11y = LocalAccessibilitySuite.current

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        border = BorderStroke(
            a11y.borderStrokeWidthDp,
            MaterialTheme.colorScheme.outlineVariant.copy(alpha = if (a11y.state.highContrastText) 0.9f else 0.5f)
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag("analytics_expandable_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header Row (Clickable to toggle expand/collapse)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics(mergeDescendants = true) {
                        stateDescription = if (isExpanded) strings.vault.expandedState else strings.vault.collapsedState
                    }
                    .clickable { onExpandedChange(!isExpanded) }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(42.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.TrendingUp,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = strings.vault.analyticsTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        val elapsedDecimal = formatNativeDecimal(maxElapsed.toDouble(), 1, activeLanguage)
                        Text(
                            text = when {
                                points.isEmpty() -> strings.vault.noPhotosLogged
                                points.size == 1 -> strings.vault.baselineEstablished
                                else -> fmt(
                                    strings.vault.daysElapsedSummaryFormat,
                                    elapsedDecimal,
                                    formatNativeInt(points.size.toLong(), activeLanguage)
                                )
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (points.isNotEmpty()) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.8f)
                        ) {
                            val badgeDelta = bidiIsolateLtr(
                                "+${fmt(strings.common.daysShortFormat, formatNativeInt(maxElapsed.toLong(), activeLanguage))}",
                                activeLanguage
                            )
                            Text(
                                text = badgeDelta,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                            )
                        }
                    }

                    IconButton(
                        onClick = { onExpandedChange(!isExpanded) },
                        modifier = Modifier
                            .size(36.dp)
                            .testTag("analytics_toggle_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ExpandMore,
                            contentDescription = if (isExpanded) strings.vault.collapseAnalyticsDesc else strings.vault.expandAnalyticsDesc,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.rotate(chevronRotation)
                        )
                    }
                }
            }

            // Collapsible Content
            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    if (points.isEmpty()) {
                        // Empty helper state
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                            border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PhotoLibrary,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(28.dp)
                                )
                                Column {
                                    Text(
                                        text = strings.vault.noProgressionTitle,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = strings.vault.noProgressionBody,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    } else if (points.size == 1) {
                        // Single photo state
                        val single = points.first()
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                val context = LocalContext.current
                                val thumbRequest = remember(single.photo.imageUri) {
                                    val source: Any = single.photo.imageUri.let { if (it.startsWith("/")) File(it) else it }
                                    ImageRequest.Builder(context)
                                        .data(source)
                                        .size(256)
                                        .crossfade(true)
                                        .build()
                                }
                                AsyncImage(
                                    model = thumbRequest,
                                    placeholder = painterResource(R.drawable.planthub_icon_1791667356162),
                                    error = painterResource(R.drawable.planthub_icon_1791667356162),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(54.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = fmt(strings.vault.baselineSetTitleFormat, single.dayLabel),
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = fmt(strings.vault.baselineSetBodyFormat, single.formattedDate),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    } else {
                        val elapsedDecimal = formatNativeDecimal(maxElapsed.toDouble(), 1, activeLanguage)
                        // Summary Metric Chips
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AnalyticsStatPill(
                                label = strings.vault.totalElapsedLabel,
                                value = fmt(strings.vault.totalElapsedValueFormat, elapsedDecimal),
                                icon = Icons.Filled.Schedule,
                                modifier = Modifier.weight(1f)
                            )
                            AnalyticsStatPill(
                                label = strings.vault.photosLoggedLabel,
                                value = fmt(strings.vault.photosLoggedValueFormat, formatNativeInt(points.size.toLong(), activeLanguage)),
                                icon = Icons.Filled.PhotoLibrary,
                                modifier = Modifier.weight(1f)
                            )
                            AnalyticsStatPill(
                                label = strings.vault.milestonesLabel,
                                value = fmt(strings.vault.milestonesValueFormat, formatNativeInt(milestoneCount.toLong(), activeLanguage)),
                                icon = Icons.Filled.Event,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        // Interactive Timeline Chart Curve
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = strings.vault.elapsedDaysCurve,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = fmt(
                                            strings.vault.checkpointsCountFormat,
                                            formatNativeInt(points.size.toLong(), activeLanguage)
                                        ),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                InteractiveElapsedDaysChart(
                                    points = points,
                                    selectedPoint = selectedPoint,
                                    onSelectPoint = { selectedPoint = it },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(175.dp)
                                        .testTag("timeline_canvas_chart")
                                )
                            }
                        }

                        // Tap-Activated Photo Tooltip / Preview Card
                        selectedPoint?.let { point ->
                            SelectedPointPreviewCard(
                                point = point,
                                onInspectPhoto = { onPhotoClick(point.photo) },
                                onDismiss = { selectedPoint = null }
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Metric pill displaying quick analytics statistics.
 */
@Composable
private fun AnalyticsStatPill(
    label: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilitySuite.current
    val strings = LocalAppStrings.current
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        border = if (a11y.state.highContrastText || a11y.isColorCorrectionActive) {
            BorderStroke(a11y.borderStrokeWidthDp, MaterialTheme.colorScheme.outlineVariant)
        } else null,
        modifier = modifier.semantics(mergeDescendants = true) {
            contentDescription = fmt(strings.vault.statDescFormat, label, value)
        }
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(12.dp)
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                text = value,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * High-performance interactive Compose Canvas rendering the elapsed-days curve.
 *
 * Adapts both geometry and reading direction:
 * - In LTR, the Y-axis sits on the left and points march left-to-right.
 * - In RTL, the Y-axis moves to the right and the timeline genuinely progresses right-to-left,
 *   including matching tap hit-testing so users don't tap Day 1 and inspect Day 42.
 * - Adopts [LocalAccessibilitySuite] colors and diamond milestone glyphs for color-correction parity.
 */
@Composable
private fun InteractiveElapsedDaysChart(
    points: List<TimelineChartPoint>,
    selectedPoint: TimelineChartPoint?,
    onSelectPoint: (TimelineChartPoint) -> Unit,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilitySuite.current
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val textMeasurer = rememberTextMeasurer()
    val curveColor = a11y.chartCurveColor
    val milestoneNodeColor = a11y.chartMilestoneNodeColor
    val standardNodeColor = a11y.chartStandardNodeColor
    val surfaceColor = MaterialTheme.colorScheme.surface
    val outlineColor = MaterialTheme.colorScheme.outlineVariant
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant

    val labelTextStyle = remember(onSurfaceVariant) {
        TextStyle(
            fontSize = 9.sp,
            fontWeight = FontWeight.SemiBold,
            color = onSurfaceVariant
        )
    }

    val maxDays = remember(points) {
        val calculated = points.maxOfOrNull { it.elapsedDays } ?: 0f
        max(1f, ceil(calculated / 5f) * 5f)
    }

    val milestoneTotal = remember(points) { points.count { it.isMilestone } }
    val curvePath = remember { Path() }
    val fillPath = remember { Path() }
    val diamondOuter = remember { Path() }
    val diamondHalo = remember { Path() }
    val diamondCore = remember { Path() }
    val dashedEffect = remember { PathEffect.dashPathEffect(floatArrayOf(8f, 8f), 0f) }

    Canvas(
        modifier = modifier
            .semantics {
                contentDescription = fmt(
                    strings.vault.chartTalkBackFormat,
                    formatNativeInt(points.size.toLong(), activeLanguage),
                    formatNativeInt(maxDays.toLong(), activeLanguage),
                    formatNativeInt(milestoneTotal.toLong(), activeLanguage)
                )
            }
            .pointerInput(points, maxDays, isRtl) {
                detectTapGestures { tapOffset ->
                    val paddingLeft = if (isRtl) 16.dp.toPx() else 32.dp.toPx()
                    val paddingRight = if (isRtl) 32.dp.toPx() else 16.dp.toPx()

                    var closestPoint: TimelineChartPoint? = null
                    var minDistance = Float.MAX_VALUE
                    points.forEachIndexed { index, pt ->
                        val px = computeTimelinePointX(
                            index = index,
                            pointCount = points.size,
                            paddingLeftPx = paddingLeft,
                            paddingRightPx = paddingRight,
                            canvasWidthPx = size.width.toFloat(),
                            isRtl = isRtl
                        )
                        val dist = abs(tapOffset.x - px)
                        if (dist < minDistance && dist < 42.dp.toPx()) {
                            minDistance = dist
                            closestPoint = pt
                        }
                    }

                    if (closestPoint != null) {
                        onSelectPoint(closestPoint!!)
                    }
                }
            }
    ) {
        val paddingLeft = if (isRtl) 16.dp.toPx() else 32.dp.toPx()
        val paddingRight = if (isRtl) 32.dp.toPx() else 16.dp.toPx()
        val paddingTop = 16.dp.toPx()
        val paddingBottom = 24.dp.toPx()

        val chartWidth = size.width - paddingLeft - paddingRight
        val chartHeight = size.height - paddingTop - paddingBottom
        if (chartWidth <= 0 || chartHeight <= 0) return@Canvas

        // 1. Draw horizontal grid lines and side-appropriate Y-axis labels (left in LTR, right in RTL)
        val gridSteps = 4

        for (i in 0..gridSteps) {
            val ratio = i.toFloat() / gridSteps.toFloat()
            val y = chartHeight + paddingTop - (ratio * chartHeight)
            val dayValue = (ratio * maxDays).toInt()

            drawLine(
                color = outlineColor.copy(alpha = if (i == 0) 0.6f else 0.35f),
                start = Offset(paddingLeft, y),
                end = Offset(size.width - paddingRight, y),
                strokeWidth = if (i == 0) 1.5.dp.toPx() else 1.dp.toPx(),
                pathEffect = if (i == 0) null else dashedEffect
            )

            val yLabelText = fmt(strings.common.daysShortFormat, formatNativeInt(dayValue.toLong(), activeLanguage))
            val textLayoutResult = textMeasurer.measure(
                text = yLabelText,
                style = labelTextStyle
            )
            val labelX = if (!isRtl) {
                (paddingLeft - textLayoutResult.size.width - 6.dp.toPx()).coerceAtLeast(0f)
            } else {
                (size.width - paddingRight + 6.dp.toPx())
                    .coerceAtMost((size.width - textLayoutResult.size.width).coerceAtLeast(0f))
            }
            drawText(
                textLayoutResult = textLayoutResult,
                topLeft = Offset(
                    x = labelX,
                    y = y - (textLayoutResult.size.height / 2f)
                )
            )
        }

        if (points.size < 2) return@Canvas

        // Compute plotted coordinates respecting reading direction
        val pointCoords = ArrayList<Offset>(points.size)
        for (index in points.indices) {
            val pt = points[index]
            val px = computeTimelinePointX(
                index = index,
                pointCount = points.size,
                paddingLeftPx = paddingLeft,
                paddingRightPx = paddingRight,
                canvasWidthPx = size.width,
                isRtl = isRtl
            )
            val normalizedY = (pt.elapsedDays / maxDays).coerceIn(0f, 1f)
            val py = chartHeight + paddingTop - (normalizedY * chartHeight)
            pointCoords.add(Offset(px, py))
        }

        // 2. Build smooth cubic Bézier spline reusing remembered Path buffers
        curvePath.reset()
        fillPath.reset()

        curvePath.moveTo(pointCoords.first().x, pointCoords.first().y)
        fillPath.moveTo(pointCoords.first().x, chartHeight + paddingTop)
        fillPath.lineTo(pointCoords.first().x, pointCoords.first().y)

        for (i in 0 until pointCoords.size - 1) {
            val p0 = pointCoords[i]
            val p1 = pointCoords[i + 1]
            val cx = (p0.x + p1.x) / 2f

            // Smooth horizontal tangent cubic bezier
            curvePath.cubicTo(
                cx, p0.y,
                cx, p1.y,
                p1.x, p1.y
            )
            fillPath.cubicTo(
                cx, p0.y,
                cx, p1.y,
                p1.x, p1.y
            )
        }

        fillPath.lineTo(pointCoords.last().x, chartHeight + paddingTop)
        fillPath.close()

        // 3. Draw gradient area underneath curve
        drawPath(
            path = fillPath,
            brush = Brush.verticalGradient(
                colors = listOf(
                    curveColor.copy(alpha = 0.28f),
                    curveColor.copy(alpha = 0.08f),
                    curveColor.copy(alpha = 0.0f)
                ),
                startY = paddingTop,
                endY = chartHeight + paddingTop
            )
        )

        // 4. Draw curve outline stroke
        drawPath(
            path = curvePath,
            color = curveColor,
            style = Stroke(
                width = 3.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )

        // 5. Draw node markers (diamond geometry for milestones when non-color patterns are active)
        pointCoords.forEachIndexed { index, coord ->
            val pt = points[index]
            val isSelected = selectedPoint?.photo?.id == pt.photo.id

            // If selected: draw vertical crosshair guide
            if (isSelected) {
                drawLine(
                    color = curveColor.copy(alpha = 0.55f),
                    start = Offset(coord.x, paddingTop),
                    end = Offset(coord.x, chartHeight + paddingTop),
                    strokeWidth = 1.2.dp.toPx(),
                    pathEffect = dashedEffect
                )
            }

            if (isSelected) {
                drawCircle(
                    color = curveColor.copy(alpha = 0.22f),
                    radius = 12.dp.toPx(),
                    center = coord
                )
                if (pt.isMilestone && a11y.useNonColorPatterns) {
                    val rOuter = 8.dp.toPx()
                    diamondOuter.reset()
                    diamondOuter.moveTo(coord.x, coord.y - rOuter)
                    diamondOuter.lineTo(coord.x + rOuter, coord.y)
                    diamondOuter.lineTo(coord.x, coord.y + rOuter)
                    diamondOuter.lineTo(coord.x - rOuter, coord.y)
                    diamondOuter.close()
                    drawPath(path = diamondOuter, color = milestoneNodeColor)
                    drawCircle(color = surfaceColor, radius = 3.dp.toPx(), center = coord)
                } else {
                    drawCircle(
                        color = curveColor,
                        radius = 7.dp.toPx(),
                        center = coord
                    )
                    drawCircle(
                        color = surfaceColor,
                        radius = 3.5.dp.toPx(),
                        center = coord
                    )
                }
            } else if (pt.isMilestone) {
                if (a11y.useNonColorPatterns) {
                    // Distinct diamond silhouette differentiates milestones without relying on color alone
                    val rHalo = 8.dp.toPx()
                    val rCore = 5.5.dp.toPx()
                    diamondHalo.reset()
                    diamondHalo.moveTo(coord.x, coord.y - rHalo)
                    diamondHalo.lineTo(coord.x + rHalo, coord.y)
                    diamondHalo.lineTo(coord.x, coord.y + rHalo)
                    diamondHalo.lineTo(coord.x - rHalo, coord.y)
                    diamondHalo.close()

                    diamondCore.reset()
                    diamondCore.moveTo(coord.x, coord.y - rCore)
                    diamondCore.lineTo(coord.x + rCore, coord.y)
                    diamondCore.lineTo(coord.x, coord.y + rCore)
                    diamondCore.lineTo(coord.x - rCore, coord.y)
                    diamondCore.close()

                    drawPath(path = diamondHalo, color = milestoneNodeColor.copy(alpha = 0.35f))
                    drawPath(path = diamondCore, color = milestoneNodeColor)
                    drawPath(
                        path = diamondCore,
                        color = surfaceColor,
                        style = Stroke(width = 1.4.dp.toPx())
                    )
                } else {
                    drawCircle(
                        color = milestoneNodeColor.copy(alpha = 0.3f),
                        radius = 8.dp.toPx(),
                        center = coord
                    )
                    drawCircle(
                        color = surfaceColor,
                        radius = 5.5.dp.toPx(),
                        center = coord
                    )
                    drawCircle(
                        color = curveColor,
                        radius = 4.dp.toPx(),
                        center = coord
                    )
                }
            } else {
                // Regular daily photo node
                drawCircle(
                    color = surfaceColor,
                    radius = 4.5.dp.toPx(),
                    center = coord
                )
                drawCircle(
                    color = standardNodeColor.copy(alpha = if (a11y.isColorCorrectionActive) 1f else 0.85f),
                    radius = 3.dp.toPx(),
                    center = coord
                )
            }

            // Draw X-axis label below each node (e.g. "D1", "D7", "D14")
            val xLabel = fmt(strings.common.dayAxisShortFormat, formatNativeInt(pt.photo.dayNumber.toLong(), activeLanguage))
            val xLayout = textMeasurer.measure(
                text = xLabel,
                style = labelTextStyle.copy(
                    fontWeight = if (isSelected || pt.isMilestone) FontWeight.Bold else FontWeight.Normal,
                    color = if (isSelected) curveColor else onSurfaceVariant
                )
            )
            drawText(
                textLayoutResult = xLayout,
                topLeft = Offset(
                    x = coord.x - (xLayout.size.width / 2f),
                    y = chartHeight + paddingTop + 6.dp.toPx()
                )
            )
        }
    }
}

/**
 * Rich preview card displaying the photo thumbnail, day number, and formatted date
 * upon tapping any point on the chart.
 */
@Composable
private fun SelectedPointPreviewCard(
    point: TimelineChartPoint,
    onInspectPhoto: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("timeline_point_tooltip")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Photo Thumbnail
            Box(
                modifier = Modifier
                    .size(68.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surface)
            ) {
                val previewContext = LocalContext.current
                val previewRequest = remember(point.photo.imageUri) {
                    val source: Any = point.photo.imageUri.let { if (it.startsWith("/")) File(it) else it }
                    ImageRequest.Builder(previewContext)
                        .data(source)
                        .size(256)
                        .crossfade(true)
                        .build()
                }
                AsyncImage(
                    model = previewRequest,
                    placeholder = painterResource(R.drawable.planthub_icon_1791667356162),
                    error = painterResource(R.drawable.planthub_icon_1791667356162),
                    contentDescription = fmt(strings.vault.stagePhotoDescFormat, point.dayLabel),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth()
                )

                if (point.isMilestone) {
                    Surface(
                        shape = RoundedCornerShape(topStart = 0.dp, bottomEnd = 8.dp),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.align(Alignment.TopStart)
                    ) {
                        Text(
                            text = strings.vault.milestoneChip,
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            // Info column
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = point.dayLabel,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        val deltaBadge = bidiIsolateLtr(
                            "+${fmt(strings.common.daysShortFormat, formatNativeDecimal(point.elapsedDays.toDouble(), 1, activeLanguage))}",
                            activeLanguage
                        )
                        Text(
                            text = deltaBadge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                        )
                    }
                }

                Text(
                    text = "${bidiIsolateAuto(point.formattedDate, activeLanguage)} • ${strings.stageLabel(point.photo.stage)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                if (!point.photo.title.isNullOrBlank() || !point.photo.observation.isNullOrBlank()) {
                    Text(
                        text = bidiIsolateAuto(
                            (point.photo.title.takeIf { !it.isNullOrBlank() } ?: point.photo.observation).orEmpty(),
                            activeLanguage
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 11.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = onInspectPhoto,
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier.height(30.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ZoomIn,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = strings.vault.inspectPhoto,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Close / Dismiss button
            IconButton(
                onClick = onDismiss,
                modifier = Modifier
                    .size(28.dp)
                    .align(Alignment.Top)
            ) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = strings.vault.closeTooltipDesc,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
