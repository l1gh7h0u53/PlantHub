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

/** Scheduled alert interval record stored per cultivar so reminders outlive app restarts. */
@Entity(
    tableName = "reminder_settings",
    foreignKeys = [
        ForeignKey(
            entity = Plant::class,
            parentColumns = ["id"],
            childColumns = ["plantId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["plantId"])]
)
data class ReminderSetting(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val plantId: Long,
    val careType: CareActionType,
    val intervalHours: Int = 48,
    val lastTriggered: Long = currentTimeMillis(),
    val isEnabled: Boolean = true,
    val customNote: String = ""
)
