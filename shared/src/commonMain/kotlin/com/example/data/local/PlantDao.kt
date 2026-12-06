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
import com.example.data.model.Plant
import kotlinx.coroutines.flow.Flow

/**
 * PlantDao defines Room queries for cultivar profiles — reactive [Flow] streams for Compose UI
 * and one-shot `suspend` helpers so background services don't leak live cursors while asleep.
 */
@Dao
interface PlantDao {
    @Query("SELECT * FROM plants ORDER BY plantedDate DESC")
    fun getAllPlants(): Flow<List<Plant>>

    @Query("SELECT * FROM plants ORDER BY plantedDate DESC")
    suspend fun getAllPlantsOnce(): List<Plant>

    @Query("SELECT * FROM plants WHERE id = :id")
    fun getPlantById(id: Long): Flow<Plant?>

    @Query("SELECT * FROM plants WHERE id = :id LIMIT 1")
    suspend fun getPlantByIdOnce(id: Long): Plant?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlant(plant: Plant): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlants(plants: List<Plant>): List<Long>

    @Update
    suspend fun updatePlant(plant: Plant)

    @Delete
    suspend fun deletePlant(plant: Plant)

    @Query("SELECT COUNT(*) FROM plants")
    suspend fun countPlants(): Int

    @Query("DELETE FROM plants")
    suspend fun deleteAllPlants()
}
