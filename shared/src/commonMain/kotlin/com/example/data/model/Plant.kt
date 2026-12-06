/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.util.currentTimeMillis

/**
 * Phenological growth stage driving default light ratios so nobody has to Google 18/6 vs 12/12
 * mid-repotting.
 */
enum class GrowthStage(val label: String, val defaultOnHours: Int, val defaultOffHours: Int) {
    GERMINATION("Germination", 18, 6),
    SEEDLING("Seedling", 18, 6),
    VEGETATIVE("Vegetative", 18, 6),
    FLOWERING("Flowering", 12, 12),
    AUTOFLOWER("Autoflower", 20, 4),
    FLUSHING("Flushing", 12, 12),
    DRYING_CURING("Drying & Curing", 0, 24),
    HARVESTED("Harvested", 0, 24)
}

/**
 * Core cultivar Room entity. Photoperiod timers store an epoch [timerStartedAt] and pause
 * remainder [timerPausedRemainingSec] instead of pounding SQLite every second, because burning
 * through flash storage for a countdown clock would be deeply embarrassing.
 */
@Entity(tableName = "plants")
data class Plant(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    // Cultivar identity and genetics
    val name: String,
    val strain: String,
    val stage: GrowthStage = GrowthStage.VEGETATIVE,

    // Photoperiod lighting schedule parameters
    val lightCyclePreset: String = "18/6 Vegetative",
    val lightOnHours: Int = 18,
    val lightOffHours: Int = 6,
    val lightStartTimeMinute: Int = 360, // 06:00 AM (minutes from 00:00)

    // Horticultural specifications
    val medium: String = "Living Soil",
    val potSizeLiters: Double = 12.0,
    val plantedDate: Long = currentTimeMillis(),
    val notes: String = "",

    // Photoperiod timer state tracking
    val isTimerRunning: Boolean = false,
    val timerStartedAt: Long? = null,
    val timerPausedRemainingSec: Long? = null,
    val isPausedForMaintenance: Boolean = false,

    // UI representation
    val iconKey: String = "cannabis"
)
