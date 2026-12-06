/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.HourglassBottom
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.LightCycleStatus
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.i18n.bidiIsolateLtr
import com.example.i18n.fmt
import com.example.i18n.formatNativeInt
import com.example.ui.theme.LocalAccessibilitySuite
import com.example.util.formatHms
import kotlin.math.PI
import kotlin.math.sin

/**
 * Multiplatform real-time photoperiod HUD gauge and M3 Expressive undulating wave indicator.
 *
 * Designed to keep indoor growers from accidentally blasting flowering plants with light at
 * 3 AM because they misread a timer:
 * - Adapts automatically via [LocalAccessibilitySuite] for color-vision deficiency and contrast.
 * - Renders a dashed waveform in non-active/OFF states so lighting states don't depend on hue.
 * - Flows progress left-to-right in LTR and genuinely right-to-left in RTL (instead of ignoring
 *   reading direction like most custom Compose Canvas bars do).
 * - Intentionally keeps [Icons.Filled.PlayArrow] unmirrored because media play triangles are
 *   universal worldwide.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LightCycleGauge(
    status: LightCycleStatus?,
    onStartTimer: () -> Unit = {},
    onPauseTimer: () -> Unit = {},
    onResetTimer: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    if (status == null) return

    val a11y = LocalAccessibilitySuite.current
    val strings = LocalAppStrings.current
    val activeLanguage = LocalAppLanguage.current
    val isLightsOn = status.isLightOn
    val isWaiting = status.isWaitingToStart
    val isRunning = status.isTimerRunning
    val isMaintenance = status.isPausedForMaintenance

    var showResumeConfirm by remember { mutableStateOf(false) }

    val badgeBgColor = when {
        isMaintenance -> a11y.maintenanceBadgeBg
        isWaiting -> MaterialTheme.colorScheme.surfaceVariant
        !isRunning -> a11y.maintenanceBadgeBg
        isLightsOn -> a11y.lightsOnBadgeBg
        else -> a11y.lightsOffBadgeBg
    }

    val badgeTextColor = when {
        isMaintenance -> a11y.maintenanceBadgeContent
        isWaiting -> MaterialTheme.colorScheme.onSurfaceVariant
        !isRunning -> a11y.maintenanceBadgeContent
        isLightsOn -> a11y.lightsOnBadgeContent
        else -> a11y.lightsOffBadgeContent
    }

    val indicatorColor = when {
        isMaintenance -> a11y.maintenanceAccent
        isWaiting -> MaterialTheme.colorScheme.outlineVariant
        !isRunning -> a11y.maintenanceAccent
        isLightsOn -> a11y.lightsOnAccent
        else -> a11y.lightsOffAccent
    }

    Surface(
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            if (a11y.state.highContrastText) 1.5.dp else 1.2.dp,
            if (isRunning && isLightsOn) a11y.lightsOnAccent.copy(alpha = 0.65f)
            else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag("light_cycle_gauge")
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = badgeBgColor,
                    border = BorderStroke(1.dp, badgeTextColor.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        WavyActiveDotIndicator(
                            isRunning = isRunning && !isMaintenance && !isWaiting,
                            color = badgeTextColor
                        )

                        Icon(
                            imageVector = when {
                                isMaintenance -> Icons.Filled.Build
                                isWaiting -> Icons.Filled.HourglassBottom
                                !isRunning -> Icons.Filled.Pause
                                isLightsOn -> Icons.Filled.WbSunny
                                else -> Icons.Filled.Bedtime
                            },
                            contentDescription = null,
                            tint = badgeTextColor,
                            modifier = Modifier.size(16.dp)
                        )

                        Text(
                            text = status.currentPhaseName,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = badgeTextColor
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    val onHoursText = formatNativeInt(status.totalOnHours.toLong(), activeLanguage) + strings.common.hoursShortUnit
                    val offHoursText = formatNativeInt(status.totalOffHours.toLong(), activeLanguage) + strings.common.hoursShortUnit
                    val ratioIsolated = bidiIsolateLtr("$onHoursText / $offHoursText", activeLanguage)
                    Text(
                        text = "${status.presetName} ($ratioIsolated)",
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            val formattedRemaining = bidiIsolateLtr(
                formatHms(
                    hours = status.hoursRemainingInPhase,
                    minutes = status.minutesRemainingInPhase,
                    seconds = status.secondsRemainingInPhase
                ),
                activeLanguage
            )
            val percentInt = (status.phaseProgressPercent * 100).toInt()
            val percentFormatted = formatNativeInt(percentInt.toLong(), activeLanguage)
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics(mergeDescendants = true) {
                        contentDescription = fmt(
                            strings.tracker.gaugeStatusDescFormat,
                            status.currentPhaseName,
                            formattedRemaining,
                            percentFormatted,
                            status.nextSwitchTimeFormatted
                        )
                    },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Column(modifier = Modifier.padding(end = 8.dp)) {
                    Text(
                        text = if (isWaiting) strings.tracker.initialDurationHeader else strings.tracker.timeRemainingHeader,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        letterSpacing = 1.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = formattedRemaining,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.align(Alignment.Bottom)
                ) {
                    Text(
                        text = if (isWaiting) {
                            strings.tracker.idlePercentLabel
                        } else {
                            fmt(strings.tracker.percentElapsedFormat, percentFormatted)
                        },
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            ExpressiveWavyProgressIndicator(
                progress = status.phaseProgressPercent,
                isRunning = isRunning,
                isLightsOn = isLightsOn,
                baseColor = indicatorColor,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(18.dp)
            )

            Spacer(modifier = Modifier.height(14.dp))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ) {
                    Text(
                        text = fmt(
                            strings.tracker.kickoffFormat,
                            bidiIsolateLtr(status.startTimeFormatted, activeLanguage)
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ) {
                    Text(
                        text = fmt(
                            strings.tracker.nextSwitchFormat,
                            bidiIsolateLtr(status.nextSwitchTimeFormatted, activeLanguage)
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (isWaiting) {
                    Button(
                        onClick = onStartTimer,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("btn_start_light_cycle")
                    ) {
                        // Universal media play triangle: intentionally not mirrored in RTL
                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(strings.tracker.startLightCycleNow, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                } else if (isRunning) {
                    Button(
                        onClick = onPauseTimer,
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("btn_pause_light_cycle")
                    ) {
                        Icon(Icons.Filled.Pause, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.tracker.pauseTimer, fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = onResetTimer,
                        shape = CircleShape,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("btn_reset_light_cycle")
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.common.reset, fontWeight = FontWeight.Bold)
                    }
                } else {
                    Button(
                        onClick = {
                            if (isMaintenance) {
                                showResumeConfirm = true
                            } else {
                                onStartTimer()
                            }
                        },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isMaintenance) a11y.maintenanceCtaBg else MaterialTheme.colorScheme.primary,
                            contentColor = if (isMaintenance) a11y.maintenanceCtaContent else MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("btn_resume_light_cycle")
                    ) {
                        // Universal media play triangle: stays pointing right across LTR and RTL scripts
                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            if (isMaintenance) strings.tracker.resumeLightCycle else strings.tracker.resume,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    OutlinedButton(
                        onClick = onResetTimer,
                        shape = CircleShape,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("btn_reset_light_cycle")
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.common.reset, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }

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
                        strings.tracker.gaugeResumeConfirmBodyFormat,
                        formatNativeInt(status.totalOnHours.toLong(), activeLanguage)
                    )
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onStartTimer()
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
}

/**
 * Computes normalized `[0..width]` start/end geometry for [ExpressiveWavyProgressIndicator]
 * so unit tests and Canvas drawing agree on how LTR vs. RTL progress flows.
 */
data class WavyGaugeGeometry(
    val isRtl: Boolean,
    val waveOriginX: Float,
    val waveTipX: Float,
    val trackStartX: Float,
    val trackEndX: Float,
    val stopDotX: Float,
    val hasActiveWave: Boolean
)

/**
 * Pure geometry solver for the wavy progress indicator so RTL progress actually sweeps
 * right-to-left instead of stubbornly growing left-to-right like an unlocalized prototype.
 */
fun computeWavyGaugeGeometry(
    width: Float,
    progress: Float,
    strokeWidthPx: Float,
    gapPx: Float,
    stopDotRadiusPx: Float,
    stopDotInsetPx: Float,
    isRtl: Boolean
): WavyGaugeGeometry {
    val clamped = progress.coerceIn(0f, 1f)
    val filledWidth = (width * clamped).coerceIn(0f, width)
    val halfStroke = strokeWidthPx / 2f
    val hasActiveWave = filledWidth > halfStroke

    return if (!isRtl) {
        val stopDotX = width - stopDotRadiusPx - stopDotInsetPx
        val trackStart = if (hasActiveWave) (filledWidth + gapPx).coerceAtMost(width) else halfStroke
        val trackEnd = (stopDotX - stopDotRadiusPx - gapPx).coerceAtLeast(trackStart)
        WavyGaugeGeometry(
            isRtl = false,
            waveOriginX = halfStroke,
            waveTipX = filledWidth,
            trackStartX = trackStart,
            trackEndX = trackEnd,
            stopDotX = stopDotX,
            hasActiveWave = hasActiveWave
        )
    } else {
        val stopDotX = stopDotRadiusPx + stopDotInsetPx
        val originX = width - halfStroke
        val tipX = (width - filledWidth).coerceIn(0f, width)
        val trackEnd = if (hasActiveWave) (tipX - gapPx).coerceAtLeast(0f) else originX
        val trackStart = (stopDotX + stopDotRadiusPx + gapPx).coerceAtMost(trackEnd)
        WavyGaugeGeometry(
            isRtl = true,
            waveOriginX = originX,
            waveTipX = tipX,
            trackStartX = trackStart,
            trackEndX = trackEnd,
            stopDotX = stopDotX,
            hasActiveWave = hasActiveWave
        )
    }
}

/**
 * Material 3 Expressive Wavy Linear Progress Indicator compiled across Android, Desktop, and iOS.
 *
 * Unlike Compose's naive Canvas coordinate system that stays permanently left-to-right, this bar
 * queries [LocalLayoutDirection] and routes through [computeWavyGaugeGeometry] so RTL locales
 * genuinely advance from right to left.
 */
@Composable
fun ExpressiveWavyProgressIndicator(
    progress: Float,
    isRunning: Boolean,
    isLightsOn: Boolean,
    modifier: Modifier = Modifier,
    baseColor: Color = if (isLightsOn) LocalAccessibilitySuite.current.lightsOnAccent else LocalAccessibilitySuite.current.lightsOffAccent,
    trackColor: Color = MaterialTheme.colorScheme.surfaceVariant
) {
    val a11y = LocalAccessibilitySuite.current
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val clampedProgress = progress.coerceIn(0f, 1f)

    // Register an infinite choreographer animation only while the timer is actively ticking
    val wavePhase = if (isRunning) {
        val transition = rememberInfiniteTransition(label = "m3_wavy_progress_transition")
        val animatedPhase by transition.animateFloat(
            initialValue = 0f,
            targetValue = (2.0 * PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 2000, easing = LinearEasing)
            ),
            label = "wave_phase"
        )
        animatedPhase
    } else {
        0f
    }

    val amplitudeFraction by animateFloatAsState(
        targetValue = if (isRunning) 1f else 0f,
        animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing),
        label = "m3_wave_amplitude"
    )

    // Reuse Canvas buffers to keep 60fps frames boring for the GC
    val activeWavePath = remember { Path() }
    val dashedStrokeEffect = remember { PathEffect.dashPathEffect(floatArrayOf(14f, 8f), 0f) }
    val gradientColors = remember(
        isLightsOn,
        baseColor,
        a11y.lightsOnGradientStart,
        a11y.lightsOnGradientEnd,
        a11y.lightsOffGradientStart,
        a11y.lightsOffGradientEnd
    ) {
        if (isLightsOn) {
            listOf(a11y.lightsOnGradientStart, baseColor, a11y.lightsOnGradientEnd)
        } else {
            listOf(a11y.lightsOffGradientStart, baseColor, a11y.lightsOffGradientEnd)
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .testTag("wavy_progress_canvas")
        ) {
            val width = size.width
            val height = size.height
            if (width <= 0f || height <= 0f) return@Canvas

            val strokeWidth = 8.dp.toPx()
            val trackStrokeWidth = 6.dp.toPx()
            val gap = 5.dp.toPx()
            val stopDotRadius = 3.dp.toPx()
            val centerY = height / 2f

            val targetAmplitude = 3.5.dp.toPx() * amplitudeFraction
            val wavelength = 30.dp.toPx()
            val frequency = (2.0 * PI / wavelength).toFloat()

            val geometry = computeWavyGaugeGeometry(
                width = width,
                progress = clampedProgress,
                strokeWidthPx = strokeWidth,
                gapPx = gap,
                stopDotRadiusPx = stopDotRadius,
                stopDotInsetPx = 1.dp.toPx(),
                isRtl = isRtl
            )

            drawCircle(
                color = trackColor.copy(alpha = 0.85f),
                radius = stopDotRadius,
                center = Offset(geometry.stopDotX, centerY)
            )

            if (geometry.trackEndX > geometry.trackStartX) {
                drawLine(
                    color = trackColor.copy(alpha = 0.55f),
                    start = Offset(geometry.trackStartX, centerY),
                    end = Offset(geometry.trackEndX, centerY),
                    strokeWidth = trackStrokeWidth,
                    cap = StrokeCap.Round
                )
            }

            if (geometry.hasActiveWave) {
                activeWavePath.reset()
                val step = 2.dp.toPx()
                val startX = geometry.waveOriginX
                val tipX = geometry.waveTipX

                if (!geometry.isRtl) {
                    activeWavePath.moveTo(startX, centerY + sin(startX * frequency + wavePhase) * targetAmplitude)
                    var x = startX + step
                    while (x < tipX) {
                        activeWavePath.lineTo(x, centerY + sin(x * frequency + wavePhase) * targetAmplitude)
                        x += step
                    }
                    activeWavePath.lineTo(tipX, centerY + sin(tipX * frequency + wavePhase) * targetAmplitude)
                } else {
                    activeWavePath.moveTo(startX, centerY + sin((width - startX) * frequency + wavePhase) * targetAmplitude)
                    var x = startX - step
                    while (x > tipX) {
                        activeWavePath.lineTo(x, centerY + sin((width - x) * frequency + wavePhase) * targetAmplitude)
                        x -= step
                    }
                    activeWavePath.lineTo(tipX, centerY + sin((width - tipX) * frequency + wavePhase) * targetAmplitude)
                }

                val waveBrush = if (!geometry.isRtl) {
                    Brush.horizontalGradient(
                        colors = gradientColors,
                        startX = 0f,
                        endX = tipX.coerceAtLeast(1f)
                    )
                } else {
                    Brush.horizontalGradient(
                        colors = gradientColors.asReversed(),
                        startX = tipX.coerceAtMost(width - 1f),
                        endX = width
                    )
                }

                // Under OS Color Correction, differentiate Lights OFF/paused via dashed stroke geometry
                val strokeEffect = if (a11y.useNonColorPatterns && !isLightsOn) {
                    dashedStrokeEffect
                } else {
                    null
                }

                drawPath(
                    path = activeWavePath,
                    brush = waveBrush,
                    style = Stroke(
                        width = strokeWidth,
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round,
                        pathEffect = strokeEffect
                    )
                )
            }
        }
    }
}

/**
 * Pulsing status dot next to the phase badge that looks reassuringly alive while a timer runs
 * and sits completely still when paused so nobody wastes battery animating an idle dot.
 */
@Composable
private fun WavyActiveDotIndicator(
    isRunning: Boolean,
    color: Color,
    modifier: Modifier = Modifier
) {
    if (isRunning) {
        val infiniteTransition = rememberInfiniteTransition(label = "dot_wave")
        val waveScale by infiniteTransition.animateFloat(
            initialValue = 0.8f,
            targetValue = 1.9f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "wave_scale"
        )
        val waveAlpha by infiniteTransition.animateFloat(
            initialValue = 0.65f,
            targetValue = 0.0f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "wave_alpha"
        )
        Box(
            contentAlignment = Alignment.Center,
            modifier = modifier.size(16.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = color.copy(alpha = waveAlpha),
                modifier = Modifier
                    .size(10.dp)
                    .graphicsLayer(scaleX = waveScale, scaleY = waveScale)
            ) {}
            Surface(
                shape = CircleShape,
                color = color,
                modifier = Modifier.size(8.dp)
            ) {}
        }
    } else {
        Surface(
            shape = CircleShape,
            color = color,
            modifier = modifier.size(8.dp)
        ) {}
    }
}
