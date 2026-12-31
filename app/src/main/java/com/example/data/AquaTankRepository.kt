package com.example.data

import com.example.data.local.AquaTankDatabase
import com.example.data.local.AquaTankPreferences
import com.example.data.local.CalculatorRecordEntity
import com.example.data.local.DiseaseGuideEntity
import com.example.data.local.FavoriteSpeciesEntity
import com.example.data.local.FeedingTaskEntity
import com.example.data.local.SpeciesEntity
import com.example.data.local.TankEntity
import com.example.data.local.TankStockEntity
import com.example.data.local.ThemeMode
import com.example.data.local.UserPreferences
import com.example.data.local.WaterLogEntity
import com.example.data.remote.WikimediaPhotoRepository
import com.example.data.seed.DiseaseGuideSeed
import com.example.data.seed.FreshwaterFishSeed
import com.example.data.seed.InvertsCoralsPlantsSeed
import com.example.data.seed.SaltAndBrackishSeed
import com.example.data.seed.TurkeyPetShopBatch1Seed
import com.example.data.seed.TurkeyPetShopBatch2Seed
import com.example.data.seed.TurkeyPetShopBatch3Seed
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext

class AquaTankRepository(
    private val db: AquaTankDatabase,
    val preferences: AquaTankPreferences
) {
    private val speciesDao = db.speciesDao()
    private val favoriteDao = db.favoriteDao()
    private val tankDao = db.tankDao()
    private val calcDao = db.calculatorRecordDao()
    private val diseaseDao = db.diseaseGuideDao()

    val userPrefs: Flow<UserPreferences> = preferences.userPreferencesFlow
    val allSpecies: Flow<List<SpeciesEntity>> = speciesDao.observeAllSpecies()
    val favoriteIds: Flow<List<String>> = favoriteDao.observeFavoriteIds()
    val allTanks: Flow<List<TankEntity>> = tankDao.observeAllTanks()
    val recentCalculations: Flow<List<CalculatorRecordEntity>> = calcDao.observeRecentRecords()
    val diseaseGuides: Flow<List<DiseaseGuideEntity>> = diseaseDao.observeAll()

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        val currentPrefs = preferences.userPreferencesFlow.first()
        val speciesCount = speciesDao.countSpecies()
        val diseaseCount = diseaseDao.count()
        if (currentPrefs.seedVersion < CURRENT_SEED_VERSION || speciesCount == 0) {
            val existingPhotos = if (speciesCount > 0) {
                speciesDao.observeAllSpecies().first()
                    .filter { it.photoUrl.isNotBlank() }
                    .associateBy { it.id }
            } else {
                emptyMap()
            }
            val allSeedSpecies = buildList {
                addAll(FreshwaterFishSeed.getAll())
                addAll(SaltAndBrackishSeed.getAll())
                addAll(InvertsCoralsPlantsSeed.getAll())
                addAll(TurkeyPetShopBatch1Seed.getAll())
                addAll(TurkeyPetShopBatch2Seed.getAll())
                addAll(TurkeyPetShopBatch3Seed.getAll())
            }.map { seed ->
                val cached = existingPhotos[seed.id]
                if (cached != null) {
                    seed.copy(
                        photoUrl = cached.photoUrl,
                        photoAuthor = cached.photoAuthor,
                        photoLicense = cached.photoLicense,
                        photoSourceUrl = cached.photoSourceUrl
                    )
                } else seed
            }
            speciesDao.upsertAll(allSeedSpecies)
            diseaseDao.upsertAll(DiseaseGuideSeed.getAll())
            preferences.setSeedVersion(CURRENT_SEED_VERSION)
        } else if (diseaseCount == 0) {
            diseaseDao.upsertAll(DiseaseGuideSeed.getAll())
        }
    }

    suspend fun fetchAndCacheSpeciesPhoto(species: SpeciesEntity): Boolean = withContext(Dispatchers.IO) {
        if (species.photoUrl.isNotBlank() && species.photoAuthor.isNotBlank()) return@withContext true
        val result = WikimediaPhotoRepository.fetchOpenLicensePhoto(species.scientificName)
            ?: return@withContext false
        speciesDao.updateSpeciesPhoto(
            id = species.id,
            photoUrl = result.imageUrl,
            author = result.author,
            license = result.license,
            sourceUrl = result.sourceUrl
        )
        true
    }

    fun searchSpecies(query: String, waterSystem: String, category: String): Flow<List<SpeciesEntity>> =
        speciesDao.searchSpecies(query.trim(), waterSystem, category)

    fun observeSpeciesById(id: String): Flow<SpeciesEntity?> = speciesDao.observeSpeciesById(id)

    suspend fun getSpeciesById(id: String): SpeciesEntity? = speciesDao.getSpeciesById(id)

    suspend fun saveCustomSpecies(species: SpeciesEntity) =
        speciesDao.upsertSpecies(species.copy(isCustomAdded = true))

    suspend fun toggleFavorite(speciesId: String, currentlyFavorite: Boolean) {
        if (currentlyFavorite) favoriteDao.removeFavorite(speciesId)
        else favoriteDao.addFavorite(FavoriteSpeciesEntity(speciesId))
    }

    fun observeTank(tankId: Long): Flow<TankEntity?> = tankDao.observeTank(tankId)
    fun observeStockForTank(tankId: Long): Flow<List<TankStockEntity>> = tankDao.observeStockForTank(tankId)
    fun observeLogsForTank(tankId: Long): Flow<List<WaterLogEntity>> = tankDao.observeLogsForTank(tankId)
    fun observeLatestLog(tankId: Long): Flow<WaterLogEntity?> = tankDao.observeLatestLog(tankId)
    fun observeFeedingTasks(tankId: Long): Flow<List<FeedingTaskEntity>> = tankDao.observeFeedingTasks(tankId)

    suspend fun createTankWithPlan(
        tank: TankEntity,
        selectedSpeciesIds: List<String>,
        initialTasks: List<FeedingTaskEntity>
    ): Long = withContext(Dispatchers.IO) {
        val tankId = tankDao.insertTank(tank)
        selectedSpeciesIds.distinct().forEach { speciesId ->
            val sp = speciesDao.getSpeciesById(speciesId)
            val qty = (sp?.schoolingMinCount ?: 1).coerceAtLeast(1)
            tankDao.insertStock(TankStockEntity(tankId = tankId, speciesId = speciesId, quantity = qty))
        }
        initialTasks.forEach { task ->
            tankDao.insertFeedingTask(task.copy(tankId = tankId))
        }
        preferences.setActiveTankId(tankId)
        preferences.setOnboardingCompleted(true)
        tankId
    }

    suspend fun updateTank(tank: TankEntity) = tankDao.updateTank(tank)
    suspend fun deleteTank(tankId: Long) = tankDao.deleteTank(tankId)

    suspend fun addStock(tankId: Long, speciesId: String, qty: Int): Long =
        tankDao.insertStock(TankStockEntity(tankId = tankId, speciesId = speciesId, quantity = qty.coerceAtLeast(1)))

    suspend fun updateStockQuantity(stockId: Long, qty: Int) =
        tankDao.updateStockQuantity(stockId, qty.coerceAtLeast(1))

    suspend fun deleteStock(stockId: Long) = tankDao.deleteStock(stockId)

    suspend fun addWaterLog(log: WaterLogEntity): Long = tankDao.insertWaterLog(log)
    suspend fun deleteWaterLog(logId: Long) = tankDao.deleteWaterLog(logId)

    suspend fun addFeedingTask(task: FeedingTaskEntity): Long = tankDao.insertFeedingTask(task)
    suspend fun toggleFeedingTask(taskId: Long, enabled: Boolean) = tankDao.setFeedingTaskEnabled(taskId, enabled)
    suspend fun deleteFeedingTask(taskId: Long) = tankDao.deleteFeedingTask(taskId)

    suspend fun saveCalculatorRecord(
        calcKey: String,
        calcTitle: String,
        inputSummary: String,
        resultSummary: String,
        formulaUsed: String
    ) {
        calcDao.insertRecord(
            CalculatorRecordEntity(
                calcKey = calcKey,
                calcTitle = calcTitle,
                inputSummary = inputSummary,
                resultSummary = resultSummary,
                formulaUsed = formulaUsed
            )
        )
    }

    suspend fun deleteCalculatorRecord(id: Long) = calcDao.deleteRecord(id)
    suspend fun clearCalculatorHistory() = calcDao.clearAll()

    suspend fun exportBackupJson(): Pair<String, com.example.data.local.BackupSummary> =
        com.example.data.local.TankBackupManager.exportToJson(db)

    suspend fun importBackupJson(rawJson: String): com.example.data.local.BackupSummary =
        com.example.data.local.TankBackupManager.importFromJson(db, rawJson)

    suspend fun setThemeMode(mode: ThemeMode) = preferences.setThemeMode(mode)
    suspend fun setUseMetricLiters(metric: Boolean) = preferences.setUseMetricLiters(metric)
    suspend fun setElectricityRate(rate: Double) = preferences.setElectricityRate(rate)
    suspend fun setActiveTankId(id: Long) = preferences.setActiveTankId(id)
    suspend fun setRemindersEnabled(enabled: Boolean) = preferences.setRemindersEnabled(enabled)
    suspend fun setOnboardingCompleted(completed: Boolean) = preferences.setOnboardingCompleted(completed)
    suspend fun setLocation(province: String, district: String) = preferences.setLocation(province, district)
    suspend fun setQuizResult(score: Int, total: Int, riskLabel: String) = preferences.setQuizResult(score, total, riskLabel)
    suspend fun setGuidesReadConfirmed(confirmed: Boolean) = preferences.setGuidesReadConfirmed(confirmed)
    suspend fun setProMode(isPro: Boolean) = preferences.setProMode(isPro)
    suspend fun setSimplePlantedSelected(planted: Boolean) = preferences.setSimplePlantedSelected(planted)
    suspend fun setSimpleCompletedStep(step: Int) = preferences.setSimpleCompletedStep(step)
    suspend fun setReduceAnimations(reduce: Boolean) = preferences.setReduceAnimations(reduce)

    companion object {
        const val CURRENT_SEED_VERSION = 4
    }
}
