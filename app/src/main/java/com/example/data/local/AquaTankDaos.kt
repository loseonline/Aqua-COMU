package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SpeciesDao {
    @Query("SELECT * FROM species ORDER BY nameTr ASC")
    fun observeAllSpecies(): Flow<List<SpeciesEntity>>

    @Query("SELECT * FROM species WHERE id = :id LIMIT 1")
    fun observeSpeciesById(id: String): Flow<SpeciesEntity?>

    @Query("SELECT * FROM species WHERE id = :id LIMIT 1")
    suspend fun getSpeciesById(id: String): SpeciesEntity?

    @Query(
        """
        SELECT * FROM species
        WHERE (:waterSystem = 'ALL' OR waterSystem = :waterSystem)
          AND (:category = 'ALL' OR category = :category)
          AND (
              :query = '' OR
              nameTr LIKE '%' || :query || '%' OR
              nameEn LIKE '%' || :query || '%' OR
              scientificName LIKE '%' || :query || '%' OR
              family LIKE '%' || :query || '%' OR
              subGroup LIKE '%' || :query || '%' OR
              synonyms LIKE '%' || :query || '%'
          )
        ORDER BY nameTr ASC
        """
    )
    fun searchSpecies(
        query: String,
        waterSystem: String,
        category: String
    ): Flow<List<SpeciesEntity>>

    @Query("SELECT COUNT(*) FROM species")
    suspend fun countSpecies(): Int

    @Query("SELECT COUNT(*) FROM species WHERE waterSystem = :waterSystem")
    fun observeCountBySystem(waterSystem: String): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<SpeciesEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSpecies(item: SpeciesEntity)

    @Query("DELETE FROM species WHERE id = :id AND isCustomAdded = 1")
    suspend fun deleteCustomSpecies(id: String)

    @Query(
        "UPDATE species SET photoUrl = :photoUrl, photoAuthor = :author, photoLicense = :license, photoSourceUrl = :sourceUrl WHERE id = :id"
    )
    suspend fun updateSpeciesPhoto(
        id: String,
        photoUrl: String,
        author: String,
        license: String,
        sourceUrl: String
    )
}

@Dao
interface FavoriteDao {
    @Query("SELECT speciesId FROM favorite_species")
    fun observeFavoriteIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(item: FavoriteSpeciesEntity)

    @Query("DELETE FROM favorite_species WHERE speciesId = :speciesId")
    suspend fun removeFavorite(speciesId: String)

    @Query("SELECT speciesId FROM favorite_species")
    suspend fun getAllFavoriteIdsSnapshot(): List<String>
}

@Dao
interface TankDao {
    @Query("SELECT * FROM tanks ORDER BY createdAt DESC")
    fun observeAllTanks(): Flow<List<TankEntity>>

    @Query("SELECT * FROM tanks WHERE id = :tankId LIMIT 1")
    fun observeTank(tankId: Long): Flow<TankEntity?>

    @Query("SELECT * FROM tanks WHERE id = :tankId LIMIT 1")
    suspend fun getTank(tankId: Long): TankEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTank(tank: TankEntity): Long

    @Update
    suspend fun updateTank(tank: TankEntity)

    @Query("DELETE FROM tanks WHERE id = :tankId")
    suspend fun deleteTank(tankId: Long)

    @Query("SELECT * FROM tanks ORDER BY createdAt DESC")
    suspend fun getAllTanksSnapshot(): List<TankEntity>

    @Query("SELECT * FROM tank_stock ORDER BY addedAt DESC")
    suspend fun getAllStockSnapshot(): List<TankStockEntity>

    @Query("SELECT * FROM water_logs ORDER BY recordedAt DESC")
    suspend fun getAllLogsSnapshot(): List<WaterLogEntity>

    @Query("SELECT * FROM feeding_tasks ORDER BY timeLabel ASC")
    suspend fun getAllTasksSnapshot(): List<FeedingTaskEntity>

    // Stock
    @Query("SELECT * FROM tank_stock WHERE tankId = :tankId ORDER BY addedAt DESC")
    fun observeStockForTank(tankId: Long): Flow<List<TankStockEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStock(stock: TankStockEntity): Long

    @Query("DELETE FROM tank_stock WHERE id = :stockId")
    suspend fun deleteStock(stockId: Long)

    @Query("UPDATE tank_stock SET quantity = :qty WHERE id = :stockId")
    suspend fun updateStockQuantity(stockId: Long, qty: Int)

    // Water logs
    @Query("SELECT * FROM water_logs WHERE tankId = :tankId ORDER BY recordedAt DESC")
    fun observeLogsForTank(tankId: Long): Flow<List<WaterLogEntity>>

    @Query("SELECT * FROM water_logs WHERE tankId = :tankId ORDER BY recordedAt DESC LIMIT 1")
    fun observeLatestLog(tankId: Long): Flow<WaterLogEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWaterLog(log: WaterLogEntity): Long

    @Query("DELETE FROM water_logs WHERE id = :logId")
    suspend fun deleteWaterLog(logId: Long)

    // Feeding tasks
    @Query("SELECT * FROM feeding_tasks WHERE tankId = :tankId ORDER BY timeLabel ASC")
    fun observeFeedingTasks(tankId: Long): Flow<List<FeedingTaskEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFeedingTask(task: FeedingTaskEntity): Long

    @Query("UPDATE feeding_tasks SET isEnabled = :enabled WHERE id = :taskId")
    suspend fun setFeedingTaskEnabled(taskId: Long, enabled: Boolean)

    @Query("DELETE FROM feeding_tasks WHERE id = :taskId")
    suspend fun deleteFeedingTask(taskId: Long)
}

@Dao
interface CalculatorRecordDao {
    @Query("SELECT * FROM calculator_records ORDER BY createdAt DESC LIMIT 50")
    fun observeRecentRecords(): Flow<List<CalculatorRecordEntity>>

    @Query("SELECT * FROM calculator_records WHERE calcKey = :calcKey ORDER BY createdAt DESC LIMIT 15")
    fun observeRecordsForCalculator(calcKey: String): Flow<List<CalculatorRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecord(record: CalculatorRecordEntity): Long

    @Query("DELETE FROM calculator_records WHERE id = :id")
    suspend fun deleteRecord(id: Long)

    @Query("DELETE FROM calculator_records")
    suspend fun clearAll()

    @Query("SELECT * FROM calculator_records ORDER BY createdAt DESC LIMIT 200")
    suspend fun getAllRecordsSnapshot(): List<CalculatorRecordEntity>
}

@Dao
interface DiseaseGuideDao {
    @Query("SELECT * FROM disease_guide ORDER BY symptomTitle ASC")
    fun observeAll(): Flow<List<DiseaseGuideEntity>>

    @Query("SELECT COUNT(*) FROM disease_guide")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<DiseaseGuideEntity>)
}
