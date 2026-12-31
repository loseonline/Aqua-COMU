package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AquaTankRepository
import com.example.data.local.CalculatorRecordEntity
import com.example.data.local.DiseaseGuideEntity
import com.example.data.local.FeedingTaskEntity
import com.example.data.local.SpeciesEntity
import com.example.data.local.TankEntity
import com.example.data.local.TankStockEntity
import com.example.data.local.ThemeMode
import com.example.data.local.UserPreferences
import com.example.data.local.WaterLogEntity
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit

enum class PhotoFetchState { IDLE, LOADING, LOADED, UNAVAILABLE }

@OptIn(ExperimentalCoroutinesApi::class)
class AquaTankViewModel(
    private val repository: AquaTankRepository
) : ViewModel() {

    private val _isSeeded = MutableStateFlow(false)
    val isSeeded: StateFlow<Boolean> = _isSeeded.asStateFlow()

    private val _photoStates = MutableStateFlow<Map<String, PhotoFetchState>>(emptyMap())
    val photoStates: StateFlow<Map<String, PhotoFetchState>> = _photoStates.asStateFlow()

    private val _isBatchFetchingPhotos = MutableStateFlow(false)
    val isBatchFetchingPhotos: StateFlow<Boolean> = _isBatchFetchingPhotos.asStateFlow()

    private val _batchPhotoStatus = MutableStateFlow<String?>(null)
    val batchPhotoStatus: StateFlow<String?> = _batchPhotoStatus.asStateFlow()

    private val _batchPhotoProgress = MutableStateFlow(0f)
    val batchPhotoProgress: StateFlow<Float> = _batchPhotoProgress.asStateFlow()

    private var batchPhotoJob: Job? = null

    // Gentle throttle (max 2 parallel requests) for automatic Wikimedia photo loading while scrolling
    private val photoFetchSemaphore = Semaphore(2)

    // DataStore User Preferences
    val userPrefs: StateFlow<UserPreferences> = repository.userPrefs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserPreferences())

    // Encyclopedia search & filters
    val searchQuery = MutableStateFlow("")
    val selectedSystemFilter = MutableStateFlow("ALL")     // ALL, FRESH, SALT, BRACKISH, COLD
    val selectedCategoryFilter = MutableStateFlow("ALL")   // ALL, FISH, SHRIMP, SNAIL, INVERT, CORAL, PLANT

    val allSpecies: StateFlow<List<SpeciesEntity>> = repository.allSpecies
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val filteredSpecies: StateFlow<List<SpeciesEntity>> = combine(
        searchQuery,
        selectedSystemFilter,
        selectedCategoryFilter
    ) { q, sys, cat -> Triple(q, sys, cat) }
        .flatMapLatest { (q, sys, cat) ->
            repository.searchSpecies(q, sys, cat)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteIds: StateFlow<Set<String>> = repository.favoriteIds
        .combine(MutableStateFlow(Unit)) { list, _ -> list.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    // Tanks & Local Records
    val allTanks: StateFlow<List<TankEntity>> = repository.allTanks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val recentCalculations: StateFlow<List<CalculatorRecordEntity>> = repository.recentCalculations
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val diseaseGuides: StateFlow<List<DiseaseGuideEntity>> = repository.diseaseGuides
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            _isSeeded.value = true
        }
    }

    fun observeSpecies(id: String) = repository.observeSpeciesById(id)
    fun observeTank(id: Long) = repository.observeTank(id)
    fun observeStockForTank(id: Long) = repository.observeStockForTank(id)
    fun observeLogsForTank(id: Long) = repository.observeLogsForTank(id)
    fun observeLatestLog(id: Long) = repository.observeLatestLog(id)
    fun observeFeedingTasks(id: Long) = repository.observeFeedingTasks(id)

    fun toggleFavorite(speciesId: String) {
        viewModelScope.launch {
            repository.toggleFavorite(speciesId, favoriteIds.value.contains(speciesId))
        }
    }

    fun addCustomSpecies(species: SpeciesEntity) {
        viewModelScope.launch { repository.saveCustomSpecies(species) }
    }

    fun createTankWithPlan(
        tank: TankEntity,
        selectedSpeciesIds: List<String>,
        initialTasks: List<FeedingTaskEntity>,
        onCreated: (Long) -> Unit
    ) {
        viewModelScope.launch {
            val id = repository.createTankWithPlan(tank, selectedSpeciesIds, initialTasks)
            onCreated(id)
        }
    }

    fun updateTankCycleStage(tank: TankEntity, newStage: String) {
        viewModelScope.launch {
            repository.updateTank(tank.copy(cycleStage = newStage))
        }
    }

    fun deleteTank(tankId: Long) {
        viewModelScope.launch { repository.deleteTank(tankId) }
    }

    fun addStock(tankId: Long, speciesId: String, qty: Int) {
        viewModelScope.launch { repository.addStock(tankId, speciesId, qty) }
    }

    fun updateStockQty(stock: TankStockEntity, delta: Int) {
        viewModelScope.launch {
            val newQty = stock.quantity + delta
            if (newQty <= 0) repository.deleteStock(stock.id)
            else repository.updateStockQuantity(stock.id, newQty)
        }
    }

    fun removeStock(stockId: Long) {
        viewModelScope.launch { repository.deleteStock(stockId) }
    }

    fun addWaterLog(log: WaterLogEntity) {
        viewModelScope.launch { repository.addWaterLog(log) }
    }

    fun deleteWaterLog(logId: Long) {
        viewModelScope.launch { repository.deleteWaterLog(logId) }
    }

    fun addFeedingTask(task: FeedingTaskEntity) {
        viewModelScope.launch { repository.addFeedingTask(task) }
    }

    fun toggleFeedingTask(taskId: Long, enabled: Boolean) {
        viewModelScope.launch { repository.toggleFeedingTask(taskId, enabled) }
    }

    fun deleteFeedingTask(taskId: Long) {
        viewModelScope.launch { repository.deleteFeedingTask(taskId) }
    }

    fun saveCalculatorRecord(
        calcKey: String,
        calcTitle: String,
        inputSummary: String,
        resultSummary: String,
        formulaUsed: String
    ) {
        viewModelScope.launch {
            repository.saveCalculatorRecord(calcKey, calcTitle, inputSummary, resultSummary, formulaUsed)
        }
    }

    fun deleteCalculatorRecord(id: Long) {
        viewModelScope.launch { repository.deleteCalculatorRecord(id) }
    }

    fun clearCalculatorHistory() {
        viewModelScope.launch { repository.clearCalculatorHistory() }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { repository.setThemeMode(mode) }
    }

    fun setUseMetric(metric: Boolean) {
        viewModelScope.launch { repository.setUseMetricLiters(metric) }
    }

    fun setElectricityRate(rate: Double) {
        viewModelScope.launch { repository.setElectricityRate(rate) }
    }

    fun setActiveTank(id: Long) {
        viewModelScope.launch { repository.setActiveTankId(id) }
    }

    fun setRemindersEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setRemindersEnabled(enabled) }
    }

    fun setLocation(province: String, district: String) {
        viewModelScope.launch { repository.setLocation(province, district) }
    }

    fun saveQuizResult(score: Int, total: Int, riskLabel: String) {
        viewModelScope.launch { repository.setQuizResult(score, total, riskLabel) }
    }

    fun confirmGuidesRead(confirmed: Boolean) {
        viewModelScope.launch { repository.setGuidesReadConfirmed(confirmed) }
    }

    fun setProMode(isPro: Boolean) {
        viewModelScope.launch { repository.setProMode(isPro) }
    }

    fun setSimplePlantedSelected(planted: Boolean) {
        viewModelScope.launch { repository.setSimplePlantedSelected(planted) }
    }

    fun setSimpleCompletedStep(step: Int) {
        viewModelScope.launch { repository.setSimpleCompletedStep(step) }
    }

    fun setReduceAnimations(reduce: Boolean) {
        viewModelScope.launch { repository.setReduceAnimations(reduce) }
    }

    suspend fun exportBackupJson(): Result<Pair<String, com.example.data.local.BackupSummary>> =
        runCatching { repository.exportBackupJson() }

    suspend fun importBackupJson(rawJson: String): Result<com.example.data.local.BackupSummary> =
        runCatching { repository.importBackupJson(rawJson) }

    fun ensureSpeciesPhoto(species: SpeciesEntity, forceRetry: Boolean = false) {
        if (species.photoUrl.isNotBlank() && species.photoAuthor.isNotBlank()) {
            _photoStates.value = _photoStates.value + (species.id to PhotoFetchState.LOADED)
            return
        }
        val current = _photoStates.value[species.id]
        if (current == PhotoFetchState.LOADING) return
        if (current == PhotoFetchState.UNAVAILABLE && !forceRetry) return

        _photoStates.value = _photoStates.value + (species.id to PhotoFetchState.LOADING)
        viewModelScope.launch {
            val ok = photoFetchSemaphore.withPermit {
                repository.fetchAndCacheSpeciesPhoto(species)
            }
            _photoStates.value = _photoStates.value + (
                species.id to if (ok) PhotoFetchState.LOADED else PhotoFetchState.UNAVAILABLE
                )
        }
    }

    fun prefetchMissingPhotos(speciesList: List<SpeciesEntity>, limit: Int = Int.MAX_VALUE) {
        if (_isBatchFetchingPhotos.value) return
        val targets = speciesList
            .filter { it.photoUrl.isBlank() }
            .take(limit)
        if (targets.isEmpty()) {
            _batchPhotoProgress.value = 1f
            _batchPhotoStatus.value = "Tüm türlerin açık lisanslı fotoğrafları zaten önbellekte."
            return
        }
        _isBatchFetchingPhotos.value = true
        _batchPhotoProgress.value = 0f
        batchPhotoJob = viewModelScope.launch {
            var loaded = 0
            var failed = 0
            targets.forEachIndexed { idx, sp ->
                _batchPhotoProgress.value = (idx + 1).toFloat() / targets.size.toFloat()
                _batchPhotoStatus.value = "Wikimedia taranıyor (${idx + 1}/${targets.size}): ${sp.nameTr}"
                _photoStates.value = _photoStates.value + (sp.id to PhotoFetchState.LOADING)
                val ok = photoFetchSemaphore.withPermit {
                    repository.fetchAndCacheSpeciesPhoto(sp)
                }
                if (ok) {
                    loaded++
                    _photoStates.value = _photoStates.value + (sp.id to PhotoFetchState.LOADED)
                } else {
                    failed++
                    _photoStates.value = _photoStates.value + (sp.id to PhotoFetchState.UNAVAILABLE)
                }
            }
            _batchPhotoProgress.value = 1f
            _batchPhotoStatus.value = if (loaded > 0) {
                "$loaded açık lisanslı fotoğraf önbelleğe alındı" + if (failed > 0) " • $failed bulunamadı." else "."
            } else {
                "Fotoğraf çekilemedi — internet bağlantınızı kontrol edin."
            }
            _isBatchFetchingPhotos.value = false
        }
    }

    fun cancelBatchPhotoFetch() {
        batchPhotoJob?.cancel()
        batchPhotoJob = null
        if (_isBatchFetchingPhotos.value) {
            _isBatchFetchingPhotos.value = false
            _batchPhotoStatus.value = "Toplu fotoğraf önbellekleme durduruldu."
        }
    }
}

class AquaTankViewModelFactory(
    private val repository: AquaTankRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AquaTankViewModel(repository) as T
    }
}
