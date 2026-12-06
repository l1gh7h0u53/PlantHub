/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example.util

import com.example.data.model.LightCycleStatus
import com.example.data.model.Plant
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.formatNativeClockHourMinute
import com.example.i18n.formatNativeTime
import com.example.i18n.locales.EnglishStrings

/**
 * LightCycleEngine is the pure multiplatform mathematical domain engine for computing photoperiod states.
 *
 * Uses pure epoch deltas instead of trusting Android's background scheduler to tick accurately—
 * because OEM battery killers will murder a timer without blinking, whereas `nowMillis - startedAt`
 * stays stubbornly honest across reboots and Doze naps.
 *
 * Responsibilities:
 * - Calculates active lighting phase (LIGHTS ON vs. LIGHTS OFF) based on start epoch and duration.
 * - Computes remaining countdown timers (hours, minutes, seconds) until next cycle transition.
 * - Determines continuous progress percentages (0.0 to 1.0) for visual gauge meters.
 * - Formats human-readable switchover timestamps via [formatNativeTime] and [formatNativeClockHourMinute].
 * - Handles state machine transitions: 24/0 continuous, waiting-to-start, paused, and maintenance mode.
 */
object LightCycleEngine {

    /**
     * Computes the real-time [LightCycleStatus] for the given [Plant].
     *
     * State evaluation precedence:
     * 1. 24/0 Continuous lighting (always ON, 100% progress).
     * 2. Maintenance Pause (cycle completed, awaiting user intervention).
     * 3. Waiting to Start (user has not yet activated the timer; full duration remains).
     * 4. Paused State (timer temporarily stopped with frozen remaining duration).
     * 5. Active Running State (computes current phase, elapsed progress, and switchover time).
     */
    fun calculateStatus(
        plant: Plant,
        nowMillis: Long = currentTimeMillis(),
        strings: AppStrings = EnglishStrings,
        language: AppLanguage = strings.language
    ): LightCycleStatus {
        val onHours = plant.lightOnHours.coerceAtLeast(0)
        val offHours = plant.lightOffHours.coerceAtLeast(0)
        val totalOnSec = onHours * 3600L
        val totalOffSec = offHours * 3600L
        val totalCycleSec = totalOnSec + totalOffSec

        // 1. Continuous 24/0 lighting edge case
        if (offHours == 0) {
            return LightCycleStatus(
                isLightOn = true,
                currentPhaseName = strings.domain.phaseLightsOn24_0,
                hoursRemainingInPhase = 24,
                minutesRemainingInPhase = 0,
                secondsRemainingInPhase = 0,
                phaseProgressPercent = 1.0f,
                startTimeFormatted = strings.domain.timeContinuous,
                nextSwitchTimeFormatted = strings.domain.timeContinuous,
                totalOnHours = 24,
                totalOffHours = 0,
                presetName = plant.lightCyclePreset,
                isTimerRunning = true,
                isWaitingToStart = false,
                isPausedForMaintenance = false
            )
        }

        // 2. Maintenance safety lockout
        if (plant.isPausedForMaintenance) {
            return LightCycleStatus(
                isLightOn = false,
                currentPhaseName = strings.domain.phasePausedMaintenance,
                hoursRemainingInPhase = 0,
                minutesRemainingInPhase = 0,
                secondsRemainingInPhase = 0,
                phaseProgressPercent = 1.0f,
                startTimeFormatted = strings.domain.timeOffCycleComplete,
                nextSwitchTimeFormatted = strings.domain.timeAwaitingMaintenance,
                totalOnHours = onHours,
                totalOffHours = offHours,
                presetName = plant.lightCyclePreset,
                isTimerRunning = false,
                isWaitingToStart = false,
                isPausedForMaintenance = true
            )
        }

        // 3. Unstarted standby state
        if (!plant.isTimerRunning && plant.timerPausedRemainingSec == null) {
            val remHours = totalOnSec / 3600
            val remMinutes = (totalOnSec % 3600) / 60
            val remSeconds = totalOnSec % 60

            return LightCycleStatus(
                isLightOn = false,
                currentPhaseName = strings.domain.phaseWaitingToStart,
                hoursRemainingInPhase = remHours,
                minutesRemainingInPhase = remMinutes,
                secondsRemainingInPhase = remSeconds,
                phaseProgressPercent = 0.0f,
                startTimeFormatted = strings.domain.timeNotStartedYet,
                nextSwitchTimeFormatted = strings.domain.timeStartsOnActivation,
                totalOnHours = onHours,
                totalOffHours = offHours,
                presetName = plant.lightCyclePreset,
                isTimerRunning = false,
                isWaitingToStart = true,
                isPausedForMaintenance = false
            )
        }

        // 4. Frozen paused state
        if (!plant.isTimerRunning && plant.timerPausedRemainingSec != null) {
            val remSec = plant.timerPausedRemainingSec.coerceAtLeast(0L)
            val remHours = remSec / 3600
            val remMinutes = (remSec % 3600) / 60
            val remSeconds = remSec % 60
            val progress = if (totalOnSec > 0) {
                ((totalOnSec - remSec).toFloat() / totalOnSec).coerceIn(0f, 1f)
            } else 0f

            return LightCycleStatus(
                isLightOn = false,
                currentPhaseName = strings.domain.phasePaused,
                hoursRemainingInPhase = remHours,
                minutesRemainingInPhase = remMinutes,
                secondsRemainingInPhase = remSeconds,
                phaseProgressPercent = progress,
                startTimeFormatted = strings.domain.timePaused,
                nextSwitchTimeFormatted = strings.domain.timePaused,
                totalOnHours = onHours,
                totalOffHours = offHours,
                presetName = plant.lightCyclePreset,
                isTimerRunning = false,
                isWaitingToStart = false,
                isPausedForMaintenance = false
            )
        }

        // 5. Active running photoperiod (epoch delta calculation resilient to sleep/restart)
        val now = nowMillis
        val startedAt = plant.timerStartedAt ?: now
        val elapsedSec = ((now - startedAt) / 1000L).coerceAtLeast(0L)

        if (totalCycleSec > 0 && elapsedSec >= totalCycleSec) {
            return LightCycleStatus(
                isLightOn = false,
                currentPhaseName = strings.domain.phasePausedMaintenance,
                hoursRemainingInPhase = 0,
                minutesRemainingInPhase = 0,
                secondsRemainingInPhase = 0,
                phaseProgressPercent = 1.0f,
                startTimeFormatted = formatNativeTime(startedAt, language),
                nextSwitchTimeFormatted = strings.domain.timeAwaitingMaintenance,
                totalOnHours = onHours,
                totalOffHours = offHours,
                presetName = plant.lightCyclePreset,
                isTimerRunning = false,
                isWaitingToStart = false,
                isPausedForMaintenance = true
            )
        }

        val cyclePosSec = if (totalCycleSec > 0) elapsedSec % totalCycleSec else 0L
        val isLightOn = cyclePosSec < totalOnSec

        val (remainingSec, progress) = if (isLightOn) {
            val rem = (totalOnSec - cyclePosSec).coerceAtLeast(0L)
            val prog = if (totalOnSec > 0) (cyclePosSec.toFloat() / totalOnSec).coerceIn(0f, 1f) else 1f
            Pair(rem, prog)
        } else {
            val offElapsed = cyclePosSec - totalOnSec
            val rem = (totalOffSec - offElapsed).coerceAtLeast(0L)
            val prog = if (totalOffSec > 0) (offElapsed.toFloat() / totalOffSec).coerceIn(0f, 1f) else 1f
            Pair(rem, prog)
        }

        val remHours = remainingSec / 3600
        val remMinutes = (remainingSec % 3600) / 60
        val remSeconds = remainingSec % 60

        val nextSwitchMillis = now + (remainingSec * 1000L)
        val nextSwitchFormatted = formatNativeTime(nextSwitchMillis, language)
        val startFormatted = formatNativeTime(startedAt, language)

        return LightCycleStatus(
            isLightOn = isLightOn,
            currentPhaseName = if (isLightOn) strings.domain.phaseLightsOn else strings.domain.phaseLightsOff,
            hoursRemainingInPhase = remHours,
            minutesRemainingInPhase = remMinutes,
            secondsRemainingInPhase = remSeconds,
            phaseProgressPercent = progress,
            startTimeFormatted = startFormatted,
            nextSwitchTimeFormatted = nextSwitchFormatted,
            totalOnHours = onHours,
            totalOffHours = offHours,
            presetName = plant.lightCyclePreset,
            isTimerRunning = true,
            isWaitingToStart = false,
            isPausedForMaintenance = false,
            nextSwitchEpochMillis = nextSwitchMillis
        )
    }

    /** Formats minutes since midnight into a localized clock string (12h or 24h per [language]). */
    fun formatMinutes(minuteOfDay: Int, language: AppLanguage = AppLanguage.ENGLISH): String {
        val h = minuteOfDay / 60
        val m = minuteOfDay % 60
        return formatNativeClockHourMinute(h, m, language)
    }
}
