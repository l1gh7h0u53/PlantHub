/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.data.local

import androidx.room.TypeConverter
import com.example.data.model.CareActionType
import com.example.data.model.GrowthStage

/** Converts Kotlin enums to SQLite strings and back, falling back safely if someone edits a backup by hand. */
class Converters {
    /** Serializes a [GrowthStage] enum to its name for SQLite storage. */
    @TypeConverter
    fun fromGrowthStage(stage: GrowthStage?): String? = stage?.name

    /** Parses a stored stage string, gracefully defaulting to [GrowthStage.VEGETATIVE] over crashing. */
    @TypeConverter
    fun toGrowthStage(value: String?): GrowthStage? = value?.let {
        try {
            GrowthStage.valueOf(it)
        } catch (_: Exception) {
            GrowthStage.VEGETATIVE
        }
    }

    /** Serializes a [CareActionType] enum to its name for SQLite storage. */
    @TypeConverter
    fun fromCareActionType(action: CareActionType?): String? = action?.name

    /** Parses a stored care action string, falling back to [CareActionType.NOTE] on typos. */
    @TypeConverter
    fun toCareActionType(value: String?): CareActionType? = value?.let {
        try {
            CareActionType.valueOf(it)
        } catch (_: Exception) {
            CareActionType.NOTE
        }
    }
}
