/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.i18n.bidiIsolateAuto
import com.example.i18n.fmt
import com.example.i18n.formatNativeInt
import com.example.ui.theme.LocalAccessibilitySuite
import com.example.ui.viewmodel.HeatmapViewMode
import com.example.util.HeatmapCalculator
import com.example.util.HeatmapDay
import com.example.util.HeatmapGridData

/**
 * GitHub-inspired cultivation care contribution heatmap shared across Android, Desktop, and iOS.
 * Because clearly nothing motivates watering tomatoes quite like chasing green squares.
 *
 * - Automatically synchronizes swatches and pattern glyphs with [LocalAccessibilitySuite].
 * - Naturally flows oldest-to-newest along the active `LocalLayoutDirection` (left-to-right in LTR,
 *   right-to-left in RTL) and scrolls to the newest week automatically via `scrollState.maxValue`.
 */
@Composable
fun GithubHeatmapGrid(
    gridData: HeatmapGridData,
    currentViewMode: HeatmapViewMode,
    onViewModeChange: (HeatmapViewMode) -> Unit,
    title: String? = null,
    isCollapsible: Boolean = false,
    initiallyExpanded: Boolean = true,
    modifier: Modifier = Modifier
) {
    val a11y = LocalAccessibilitySuite.current
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    val resolvedTitle = title ?: strings.tracker.cultivationActivityDefault
    val isDark = a11y.isDark
    val scrollState = rememberScrollState()

    var isExpanded by remember { mutableStateOf(if (isCollapsible) initiallyExpanded else true) }
    var selectedDay by remember { mutableStateOf<HeatmapDay?>(null) }

    LaunchedEffect(gridData.weeks.size, isExpanded) {
        if (isExpanded) {
            scrollState.scrollTo(scrollState.maxValue)
        }
    }

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(a11y.borderStrokeWidthDp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .fillMaxWidth()
            .testTag("github_heatmap_grid")
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = isCollapsible) { isExpanded = !isExpanded },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                ) {
                    Text(
                        text = resolvedTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.semantics { heading() }
                    )
                    val totalFormatted = formatNativeInt(gridData.totalContributions.toLong(), activeLanguage)
                    Text(
                        text = if (!isExpanded && isCollapsible) {
                            fmt(strings.tracker.commitsLoggedFormat, totalFormatted)
                        } else {
                            fmt(strings.tracker.commitsPastPeriodFormat, totalFormatted)
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val streakFormatted = formatNativeInt(gridData.currentStreak.toLong(), activeLanguage)
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        border = BorderStroke(a11y.borderStrokeWidthDp, MaterialTheme.colorScheme.tertiary),
                        modifier = Modifier.semantics(mergeDescendants = true) {
                            contentDescription = fmt(strings.tracker.streakTalkBackFormat, streakFormatted)
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocalFireDepartment,
                                contentDescription = strings.tracker.streakIconDesc,
                                tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = fmt(strings.tracker.streakBadgeFormat, streakFormatted),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }

                    if (isCollapsible) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (isExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                                    contentDescription = if (isExpanded) strings.common.collapse else strings.common.expand,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            AnimatedVisibility(visible = isExpanded) {
                Column {
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = currentViewMode == HeatmapViewMode.WEEKS_16,
                            onClick = { onViewModeChange(HeatmapViewMode.WEEKS_16) },
                            label = { Text(strings.tracker.view16Weeks, fontSize = 12.sp) },
                            shape = CircleShape,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                        FilterChip(
                            selected = currentViewMode == HeatmapViewMode.YEARLY,
                            onClick = { onViewModeChange(HeatmapViewMode.YEARLY) },
                            label = { Text(strings.tracker.viewYearly, fontSize = 12.sp) },
                            shape = CircleShape,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                        FilterChip(
                            selected = currentViewMode == HeatmapViewMode.MONTHLY,
                            onClick = { onViewModeChange(HeatmapViewMode.MONTHLY) },
                            label = { Text(strings.tracker.viewMonthFocus, fontSize = 12.sp) },
                            shape = CircleShape,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.padding(end = 6.dp)
                        ) {
                            strings.tracker.dayAxisLabels.forEachIndexed { index, name ->
                                Box(
                                    modifier = Modifier.size(14.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (index % 2 == 1) {
                                        Text(
                                            text = name,
                                            fontSize = 9.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                                            fontFamily = FontFamily.Monospace
                                        )
                                    }
                                }
                            }
                        }

                        val selectedDateKey = selectedDay?.dateKey
                        val defaultBorderColor = when {
                            a11y.state.highContrastText || a11y.useNonColorPatterns ->
                                MaterialTheme.colorScheme.outline.copy(alpha = 0.75f)
                            isDark -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                            else -> Color.Transparent
                        }
                        val selectedBorderColor = MaterialTheme.colorScheme.primary
                        val defaultBorderWidth = if (a11y.state.highContrastText) 1.5.dp else 0.5.dp

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(scrollState),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            gridData.weeks.forEach { week ->
                                androidx.compose.runtime.key(week.firstOrNull()?.dateKey ?: week.hashCode()) {
                                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        week.forEach { day ->
                                            androidx.compose.runtime.key(day.dateKey) {
                                                val isSelected = selectedDateKey == day.dateKey
                                                val cellColor = a11y.heatmapColor(day.level)
                                                val glyphColor = if (day.level >= 3 && !isDark) {
                                                    Color.White
                                                } else {
                                                    MaterialTheme.colorScheme.onSurface
                                                }
                                                val cellDescription = fmt(
                                                    strings.tracker.heatmapCellTalkBackFormat,
                                                    day.displayDate,
                                                    formatNativeInt(day.careLogs.size.toLong(), activeLanguage),
                                                    formatNativeInt(day.level.toLong(), activeLanguage)
                                                )
                                                HeatmapDayCell(
                                                    dateKey = day.dateKey,
                                                    level = day.level,
                                                    cellDescription = cellDescription,
                                                    cellColor = cellColor,
                                                    borderColor = if (isSelected) selectedBorderColor else defaultBorderColor,
                                                    borderWidth = if (isSelected) 1.5.dp else defaultBorderWidth,
                                                    usePattern = a11y.useNonColorPatterns && day.level > 0,
                                                    glyphColor = glyphColor,
                                                    onClick = { selectedDay = day }
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.tracker.legendLess,
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        for (lvl in 0..4) {
                            val swatchGlyphColor = if (lvl >= 3 && !isDark) Color.White else MaterialTheme.colorScheme.onSurface
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .background(a11y.heatmapColor(lvl), HeatmapLegendCellShape)
                                    .border(
                                        if (a11y.state.highContrastText) 1.dp else 0.5.dp,
                                        if (isDark || a11y.state.highContrastText) MaterialTheme.colorScheme.outlineVariant else Color.LightGray,
                                        HeatmapLegendCellShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (a11y.useNonColorPatterns && lvl > 0) {
                                    HeatmapPatternGlyph(level = lvl, tint = swatchGlyphColor)
                                }
                            }
                            Spacer(modifier = Modifier.width(3.dp))
                        }
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = strings.tracker.legendMore,
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    AnimatedVisibility(visible = selectedDay != null) {
                        selectedDay?.let { day ->
                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(10.dp)
                                                    .clip(CircleShape)
                                                    .background(a11y.heatmapColor(day.level))
                                            )
                                            Text(
                                                text = day.displayDate,
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        IconButton(
                                            onClick = { selectedDay = null },
                                            modifier = Modifier.size(24.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.Close,
                                                contentDescription = strings.common.close,
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(4.dp))
                                    if (day.careLogs.isEmpty()) {
                                        Text(
                                            text = strings.tracker.noCareOnDate,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                                        )
                                    } else {
                                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            day.careLogs.forEach { log ->
                                                val actionText = bidiIsolateAuto(
                                                    HeatmapCalculator.describeAction(log, strings = strings, language = activeLanguage),
                                                    activeLanguage
                                                )
                                                Text(
                                                    text = "• $actionText",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    fontWeight = FontWeight.Medium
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
        }
    }
}

private val HeatmapCellShape = RoundedCornerShape(3.dp)
private val HeatmapLegendCellShape = RoundedCornerShape(2.5.dp)

/**
 * Single clickable square in the contribution heatmap with an optional accessibility glyph.
 */
@Composable
private fun HeatmapDayCell(
    dateKey: String,
    level: Int,
    cellDescription: String,
    cellColor: Color,
    borderColor: Color,
    borderWidth: androidx.compose.ui.unit.Dp,
    usePattern: Boolean,
    glyphColor: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(14.dp)
            .background(cellColor, HeatmapCellShape)
            .border(width = borderWidth, color = borderColor, shape = HeatmapCellShape)
            .clickable(onClick = onClick)
            .semantics {
                contentDescription = cellDescription
            }
            .testTag("day_cell_$dateKey"),
        contentAlignment = Alignment.Center
    ) {
        if (usePattern) {
            HeatmapPatternGlyph(level = level, tint = glyphColor)
        }
    }
}

/**
 * Draws distinct non-color geometric micro-glyphs inside heatmap cells (levels 1..4)
 * when OS Color Correction is enabled, guaranteeing density readability even in monochromacy.
 */
@Composable
private fun HeatmapPatternGlyph(
    level: Int,
    tint: Color
) {
    Canvas(modifier = Modifier.size(10.dp)) {
        val w = size.width
        val h = size.height
        val c = center
        when (level) {
            1 -> drawCircle(
                color = tint.copy(alpha = 0.85f),
                radius = w * 0.16f,
                center = c
            )
            2 -> drawLine(
                color = tint.copy(alpha = 0.9f),
                start = Offset(w * 0.2f, c.y),
                end = Offset(w * 0.8f, c.y),
                strokeWidth = 1.6.dp.toPx(),
                cap = StrokeCap.Round
            )
            3 -> drawRect(
                color = tint.copy(alpha = 0.9f),
                topLeft = Offset(w * 0.22f, h * 0.22f),
                size = Size(w * 0.56f, h * 0.56f),
                style = Stroke(width = 1.4.dp.toPx())
            )
            else -> {
                drawLine(
                    color = tint,
                    start = Offset(w * 0.22f, c.y),
                    end = Offset(w * 0.78f, c.y),
                    strokeWidth = 1.6.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = tint,
                    start = Offset(c.x, h * 0.22f),
                    end = Offset(c.x, h * 0.78f),
                    strokeWidth = 1.6.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }
    }
}
