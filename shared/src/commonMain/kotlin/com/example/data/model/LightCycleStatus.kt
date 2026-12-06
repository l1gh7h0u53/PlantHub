/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.data.model

/** Immutable snapshot computed by [com.example.util.LightCycleEngine] so gauges and notifications agree on reality. */
data class LightCycleStatus(
    val isLightOn: Boolean,
    val currentPhaseName: String, // "LIGHTS ON", "LIGHTS OFF", "WAITING TO START", "PAUSED"
    val hoursRemainingInPhase: Long,
    val minutesRemainingInPhase: Long,
    val secondsRemainingInPhase: Long,
    val phaseProgressPercent: Float,
    val startTimeFormatted: String,
    val nextSwitchTimeFormatted: String,
    val totalOnHours: Int,
    val totalOffHours: Int,
    val presetName: String,
    val isTimerRunning: Boolean,
    val isWaitingToStart: Boolean,
    val isPausedForMaintenance: Boolean = false,
    val nextSwitchEpochMillis: Long = 0L
)
