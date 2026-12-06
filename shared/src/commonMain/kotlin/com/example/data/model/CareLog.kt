/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.util.currentTimeMillis

/** Supported maintenance actions; covers everything from watering to writing passive-aggressive notes. */
enum class CareActionType(val displayName: String, val shortCode: String) {
    WATER("Watering", "H2O"),
    MIST("Misting & Foliar", "MIST"),
    FERTILIZE("Fertilizer / Feeding", "NPK"),
    DEFOLIATE("Defoliation & Pruning", "TRIM"),
    TRAIN("Low Stress Training", "LST"),
    NOTE("Observation Note", "LOG")
}

/** Room entity recording one care event tied via cascading foreign key to a parent [Plant]. */
@Entity(
    tableName = "care_logs",
    foreignKeys = [
        ForeignKey(
            entity = Plant::class,
            parentColumns = ["id"],
            childColumns = ["plantId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["plantId"]), Index(value = ["timestamp"])]
)
data class CareLog(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val plantId: Long,
    val timestamp: Long = currentTimeMillis(),
    val actionType: CareActionType,
    val waterAmountMl: Int? = null,
    val phLevel: Double? = null,
    val fertilizerName: String? = null,
    val fertilizerDose: String? = null,
    val ecPpm: Int? = null,
    val notes: String = ""
)
