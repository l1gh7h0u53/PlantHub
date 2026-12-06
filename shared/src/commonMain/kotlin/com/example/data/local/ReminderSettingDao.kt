/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.ReminderSetting
import kotlinx.coroutines.flow.Flow

/** DAO for per-plant reminder intervals, surviving backup/restore roundtrips cleanly. */
@Dao
interface ReminderSettingDao {
    @Query("SELECT * FROM reminder_settings WHERE plantId = :plantId")
    fun getRemindersForPlant(plantId: Long): Flow<List<ReminderSetting>>

    @Query("SELECT * FROM reminder_settings WHERE isEnabled = 1")
    fun getAllActiveReminders(): Flow<List<ReminderSetting>>

    @Query("SELECT * FROM reminder_settings")
    suspend fun getAllRemindersOnce(): List<ReminderSetting>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminder(reminder: ReminderSetting): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminders(reminders: List<ReminderSetting>)

    @Update
    suspend fun updateReminder(reminder: ReminderSetting)

    @Delete
    suspend fun deleteReminder(reminder: ReminderSetting)

    @Query("DELETE FROM reminder_settings")
    suspend fun deleteAllReminders()
}
