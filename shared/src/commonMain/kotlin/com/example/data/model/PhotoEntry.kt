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

/** Vault milestone record linking a sandboxed image path, elapsed day, and optional canopy height. */
@Entity(
    tableName = "photo_entries",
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
data class PhotoEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val plantId: Long,
    val timestamp: Long = currentTimeMillis(),
    val imageUri: String,
    val stage: GrowthStage = GrowthStage.VEGETATIVE,
    val dayNumber: Int = 1,
    val title: String = "",
    val observation: String = "",
    val canopyHeightCm: Double? = null
)
