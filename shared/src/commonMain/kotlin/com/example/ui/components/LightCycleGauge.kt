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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.LightCycleStatus
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.i18n.fmt
import com.example.i18n.formatNativeInt
import com.example.ui.theme.LocalAccessibilitySuite
import com.example.util.formatHms
import kotlin.math.PI
import kotlin.math.sin

/**
 * Multiplatform real-time photoperiod HUD gauge and M3 Expressive undulating wave indicator.
 *
 * Adapts automatically via [LocalAccessibilitySuite]:
 * - Uses vision-safe ON/OFF/Maintenance palette contrasts when OS Color Correction is active.
 * - Renders a dashed waveform path for non-active/OFF states alongside phase iconography so
 *   lighting states remain distinct without color perception.
 * - Merges countdown telemetry into unified TalkBack semantics.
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
                    Text(
                        text = "${status.presetName} ($onHoursText / $offHoursText)",
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            val formattedRemaining = formatHms(
                hours = status.hoursRemainingInPhase,
                minutes = status.minutesRemainingInPhase,
                seconds = status.secondsRemainingInPhase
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
                        text = fmt(strings.tracker.kickoffFormat, status.startTimeFormatted),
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
                        text = fmt(strings.tracker.nextSwitchFormat, status.nextSwitchTimeFormatted),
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
 * Material 3 Expressive Wavy Linear Progress Indicator compiled across Android, Desktop, and iOS.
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
    val clampedProgress = progress.coerceIn(0f, 1f)

    // Only register an infinite choreographer animation while the timer is actively running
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

    // Reusable Canvas objects eliminate 60fps per-frame heap allocations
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

            val activeEnd = (width * clampedProgress).coerceIn(0f, width)

            val stopDotCenterX = width - stopDotRadius - 1.dp.toPx()
            drawCircle(
                color = trackColor.copy(alpha = 0.85f),
                radius = stopDotRadius,
                center = Offset(stopDotCenterX, centerY)
            )

            val trackStart = if (activeEnd > strokeWidth / 2f) {
                (activeEnd + gap).coerceAtMost(width)
            } else {
                strokeWidth / 2f
            }
            val trackEnd = (stopDotCenterX - stopDotRadius - gap).coerceAtLeast(trackStart)
            if (trackEnd > trackStart) {
                drawLine(
                    color = trackColor.copy(alpha = 0.55f),
                    start = Offset(trackStart, centerY),
                    end = Offset(trackEnd, centerY),
                    strokeWidth = trackStrokeWidth,
                    cap = StrokeCap.Round
                )
            }

            if (activeEnd > strokeWidth / 2f) {
                activeWavePath.reset()
                val startX = strokeWidth / 2f
                val startY = centerY + sin(startX * frequency + wavePhase) * targetAmplitude
                activeWavePath.moveTo(startX, startY)

                val step = 2.dp.toPx()
                var x = startX + step
                while (x < activeEnd) {
                    val y = centerY + sin(x * frequency + wavePhase) * targetAmplitude
                    activeWavePath.lineTo(x, y)
                    x += step
                }
                val endY = centerY + sin(activeEnd * frequency + wavePhase) * targetAmplitude
                activeWavePath.lineTo(activeEnd, endY)

                val waveBrush = Brush.horizontalGradient(
                    colors = gradientColors,
                    startX = 0f,
                    endX = activeEnd.coerceAtLeast(1f)
                )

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
