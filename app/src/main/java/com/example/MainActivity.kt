package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.local.ThemeMode
import com.example.ui.AquaTankViewModel
import com.example.ui.AquaTankViewModelFactory
import com.example.ui.PhotoFetchState
import com.example.ui.components.AquaBottomTab
import com.example.ui.components.AquaHazeBottomBar
import com.example.ui.components.AquaSplashOverlay
import com.example.ui.components.SoftAmbientBackdrop
import com.example.ui.components.SpeciesCardOrigin
import com.example.ui.components.SpeciesExpandOverlay
import com.example.ui.components.safeBlur
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import com.example.ui.screens.CalculatorsScreen
import com.example.ui.screens.CompatibilityScreen
import com.example.ui.screens.DiseaseGuideScreen
import com.example.ui.screens.EncyclopediaScreen
import com.example.ui.screens.FishSurveyScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MyTanksScreen
import com.example.ui.screens.NitrogenCycleScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ReadinessQuizScreen
import com.example.ui.screens.SetupWizardScreen
import com.example.ui.screens.SimpleGuidesScreen
import com.example.ui.screens.SpeciesDetailScreen
import com.example.ui.screens.TankDetailScreen
import com.example.ui.screens.TurkeyWaterScreen
import com.example.ui.theme.AquaTankTheme

object Routes {
    const val HOME = "home"
    const val TANKS = "tanks"
    const val ENCYCLOPEDIA = "encyclopedia"
    const val CALCULATORS = "calculators"
    const val PROFILE = "profile"
    const val WIZARD = "wizard"
    const val NITROGEN_CYCLE = "nitrogen_cycle"
    const val DISEASE_GUIDE = "disease_guide"
    const val COMPATIBILITY = "compatibility"
    const val TURKEY_WATER = "turkey_water"
    const val SIMPLE_GUIDES = "simple_guides"
    const val FISH_SURVEY = "fish_survey"
    const val READINESS_QUIZ = "readiness_quiz"
    const val SPECIES_DETAIL = "species/{speciesId}"
    const val TANK_DETAIL = "tank/{tankId}"

    fun speciesDetail(id: String) = "species/$id"
    fun tankDetail(id: Long) = "tank/$id"
}

private val bottomTabs = listOf(
    AquaBottomTab(Routes.HOME, "Ana Sayfa", Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
    AquaBottomTab(Routes.TANKS, "Tanklarım", Icons.Filled.WaterDrop, Icons.Outlined.WaterDrop, "nav_tanks"),
    AquaBottomTab(Routes.ENCYCLOPEDIA, "Ansiklopedi", Icons.Filled.MenuBook, Icons.Outlined.MenuBook, "nav_encyclopedia"),
    AquaBottomTab(Routes.CALCULATORS, "Hesapla", Icons.Filled.Calculate, Icons.Outlined.Calculate, "nav_calculators"),
    AquaBottomTab(Routes.PROFILE, "Profil", Icons.Filled.Person, Icons.Outlined.Person, "nav_profile")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val container = (application as AquaTankApplication).container
        setContent {
            val vm: AquaTankViewModel = viewModel(
                factory = AquaTankViewModelFactory(container.repository)
            )
            val prefs by vm.userPrefs.collectAsStateWithLifecycle()
            val darkTheme = when (prefs.themeMode) {
                ThemeMode.SYSTEM -> true
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }
            AquaTankTheme(
                darkTheme = darkTheme,
                reduceAnimations = prefs.reduceAnimations
            ) {
                AquaTankAppRoot(vm, darkTheme)
            }
        }
    }
}

@Composable
private fun AquaTankAppRoot(vm: AquaTankViewModel, darkTheme: Boolean) {
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route

    val showBottomBar = currentRoute in bottomTabs.map { it.route }

    val prefs by vm.userPrefs.collectAsStateWithLifecycle()
    val allSpecies by vm.allSpecies.collectAsStateWithLifecycle()
    val filteredSpecies by vm.filteredSpecies.collectAsStateWithLifecycle()
    val query by vm.searchQuery.collectAsStateWithLifecycle()
    val sysFilter by vm.selectedSystemFilter.collectAsStateWithLifecycle()
    val catFilter by vm.selectedCategoryFilter.collectAsStateWithLifecycle()
    val favIds by vm.favoriteIds.collectAsStateWithLifecycle()
    val tanks by vm.allTanks.collectAsStateWithLifecycle()
    val recentCalcs by vm.recentCalculations.collectAsStateWithLifecycle()
    val diseaseGuides by vm.diseaseGuides.collectAsStateWithLifecycle()
    val photoStates by vm.photoStates.collectAsStateWithLifecycle()
    val isBatchFetchingPhotos by vm.isBatchFetchingPhotos.collectAsStateWithLifecycle()
    val batchPhotoProgress by vm.batchPhotoProgress.collectAsStateWithLifecycle()
    val batchPhotoStatus by vm.batchPhotoStatus.collectAsStateWithLifecycle()

    var expandedOrigin by remember { mutableStateOf<SpeciesCardOrigin?>(null) }
    var expandProgress by remember { mutableFloatStateOf(0f) }
    var showSplash by rememberSaveable { mutableStateOf(true) }
    val hazeState = rememberHazeState()

    val bgBlurDp = (32f * expandProgress).dp
    val bgScale = 1f - (0.045f * expandProgress)

    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = bgScale
                    scaleY = bgScale
                }
                .then(
                    if (expandProgress > 0.01f && !prefs.reduceAnimations) {
                        Modifier.safeBlur(
                            radius = bgBlurDp,
                            edgeTreatment = BlurredEdgeTreatment.Unbounded
                        )
                    } else {
                        Modifier
                    }
                )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .hazeSource(state = hazeState)
            ) {
                SoftAmbientBackdrop(darkMode = darkTheme, modifier = Modifier.fillMaxSize())
                Scaffold(
                    containerColor = androidx.compose.ui.graphics.Color.Transparent,
                    contentColor = androidx.compose.material3.MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Routes.HOME,
                        modifier = Modifier.padding(top = innerPadding.calculateTopPadding())
                    ) {
                composable(Routes.HOME) {
                    HomeScreen(
                        speciesList = allSpecies,
                        tanks = tanks,
                        prefs = prefs,
                        favoriteCount = favIds.size,
                        onSetProMode = vm::setProMode,
                        onSetSimplePlanted = vm::setSimplePlantedSelected,
                        onSetSimpleStep = vm::setSimpleCompletedStep,
                        onStartWizard = { navController.navigate(Routes.WIZARD) },
                        onOpenTank = { id -> navController.navigate(Routes.tankDetail(id)) },
                        onOpenEncyclopedia = { navController.navigate(Routes.ENCYCLOPEDIA) },
                        onExpandSpecies = { origin -> expandedOrigin = origin },
                        onOpenCalculators = { navController.navigate(Routes.CALCULATORS) },
                        onOpenNitrogenCycle = { navController.navigate(Routes.NITROGEN_CYCLE) },
                        onOpenDiseaseGuide = { navController.navigate(Routes.DISEASE_GUIDE) },
                        onOpenCompatibility = { navController.navigate(Routes.COMPATIBILITY) },
                        onOpenTurkeyWater = { navController.navigate(Routes.TURKEY_WATER) },
                        onOpenSimpleGuides = { navController.navigate(Routes.SIMPLE_GUIDES) },
                        onOpenFishSurvey = { navController.navigate(Routes.FISH_SURVEY) },
                        onOpenQuiz = { navController.navigate(Routes.READINESS_QUIZ) }
                    )
                }
                composable(Routes.TANKS) {
                    MyTanksScreen(
                        tanks = tanks,
                        onStartWizard = { navController.navigate(Routes.WIZARD) },
                        onOpenTank = { id -> navController.navigate(Routes.tankDetail(id)) }
                    )
                }
                composable(Routes.ENCYCLOPEDIA) {
                    EncyclopediaScreen(
                        species = filteredSpecies,
                        allSpecies = allSpecies,
                        searchQuery = query,
                        systemFilter = sysFilter,
                        categoryFilter = catFilter,
                        favoriteIds = favIds,
                        photoStates = photoStates,
                        isBatchFetchingPhotos = isBatchFetchingPhotos,
                        batchPhotoProgress = batchPhotoProgress,
                        batchPhotoStatus = batchPhotoStatus,
                        onPrefetchAllPhotos = { vm.prefetchMissingPhotos(allSpecies) },
                        onCancelPrefetchPhotos = vm::cancelBatchPhotoFetch,
                        onEnsurePhoto = { sp -> vm.ensureSpeciesPhoto(sp, false) },
                        onSearchChange = { vm.searchQuery.value = it },
                        onSystemFilterChange = { vm.selectedSystemFilter.value = it },
                        onCategoryFilterChange = { vm.selectedCategoryFilter.value = it },
                        onToggleFavorite = vm::toggleFavorite,
                        onOpenSpecies = { origin -> expandedOrigin = origin },
                        onAddCustomSpecies = vm::addCustomSpecies
                    )
                }
            composable(Routes.CALCULATORS) {
                CalculatorsScreen(
                    recentRecords = recentCalcs,
                    electricityRateTry = prefs.electricityRateTry,
                    onSaveRecord = vm::saveCalculatorRecord,
                    onDeleteRecord = vm::deleteCalculatorRecord,
                    onClearHistory = vm::clearCalculatorHistory
                )
            }
            composable(Routes.PROFILE) {
                ProfileScreen(
                    prefs = prefs,
                    speciesCount = allSpecies.size,
                    tankCount = tanks.size,
                    calcRecordCount = recentCalcs.size,
                    favoriteCount = favIds.size,
                    onSetTheme = vm::setThemeMode,
                    onSetMetric = vm::setUseMetric,
                    onSetElectricityRate = vm::setElectricityRate,
                    onSetReminders = vm::setRemindersEnabled,
                    onExportBackup = vm::exportBackupJson,
                    onImportBackup = vm::importBackupJson
                )
            }
            composable(Routes.WIZARD) {
                SetupWizardScreen(
                    allSpecies = allSpecies,
                    onBack = { navController.popBackStack() },
                    onComplete = { tank, speciesIds, tasks ->
                        vm.createTankWithPlan(tank, speciesIds, tasks) {
                            navController.popBackStack()
                            navController.navigate(Routes.READINESS_QUIZ)
                        }
                    }
                )
            }
            composable(Routes.TURKEY_WATER) {
                TurkeyWaterScreen(
                    selectedProvinceName = prefs.selectedProvince,
                    selectedDistrictName = prefs.selectedDistrict,
                    allSpecies = allSpecies,
                    onLocationSelected = vm::setLocation,
                    onOpenSpecies = { id -> navController.navigate(Routes.speciesDetail(id)) },
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Routes.SIMPLE_GUIDES) {
                SimpleGuidesScreen(
                    guidesReadConfirmed = prefs.guidesReadConfirmed,
                    onConfirmRead = vm::confirmGuidesRead,
                    onOpenSurvey = { navController.navigate(Routes.FISH_SURVEY) },
                    onStartQuiz = { navController.navigate(Routes.READINESS_QUIZ) },
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Routes.FISH_SURVEY) {
                FishSurveyScreen(
                    allSpecies = allSpecies,
                    onOpenSpecies = { id -> navController.navigate(Routes.speciesDetail(id)) },
                    onStartWizard = { navController.navigate(Routes.WIZARD) },
                    onOpenSimpleGuides = { navController.navigate(Routes.SIMPLE_GUIDES) },
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Routes.READINESS_QUIZ) {
                ReadinessQuizScreen(
                    lastScore = prefs.lastQuizScore,
                    lastRiskLabel = prefs.lastQuizRiskLabel,
                    onSaveResult = vm::saveQuizResult,
                    onBack = { navController.popBackStack() }
                )
            }
            composable(
                Routes.SPECIES_DETAIL,
                arguments = listOf(navArgument("speciesId") { type = NavType.StringType })
            ) { entry ->
                val spId = entry.arguments?.getString("speciesId").orEmpty()
                val sp by vm.observeSpecies(spId).collectAsStateWithLifecycle(null)
                SpeciesDetailScreen(
                    species = sp,
                    isFavorite = favIds.contains(spId),
                    tanks = tanks,
                    photoState = photoStates[spId] ?: PhotoFetchState.IDLE,
                    onEnsurePhoto = { item, retry -> vm.ensureSpeciesPhoto(item, retry) },
                    onBack = { navController.popBackStack() },
                    onToggleFavorite = { vm.toggleFavorite(spId) },
                    onAddToTank = { tankId, qty -> vm.addStock(tankId, spId, qty) }
                )
            }
            composable(
                Routes.TANK_DETAIL,
                arguments = listOf(navArgument("tankId") { type = NavType.LongType })
            ) { entry ->
                val tankId = entry.arguments?.getLong("tankId") ?: -1L
                val tank by vm.observeTank(tankId).collectAsStateWithLifecycle(null)
                val stock by vm.observeStockForTank(tankId).collectAsStateWithLifecycle(emptyList())
                val logs by vm.observeLogsForTank(tankId).collectAsStateWithLifecycle(emptyList())
                val tasks by vm.observeFeedingTasks(tankId).collectAsStateWithLifecycle(emptyList())
                TankDetailScreen(
                    tank = tank,
                    stock = stock,
                    logs = logs,
                    tasks = tasks,
                    allSpecies = allSpecies,
                    onBack = { navController.popBackStack() },
                    onDeleteTank = { vm.deleteTank(tankId) },
                    onUpdateCycleStage = { stage -> tank?.let { vm.updateTankCycleStage(it, stage) } },
                    onAddStock = { spId, qty -> vm.addStock(tankId, spId, qty) },
                    onUpdateStockQty = vm::updateStockQty,
                    onAddLog = vm::addWaterLog,
                    onToggleTask = vm::toggleFeedingTask,
                    onAddTask = vm::addFeedingTask,
                    onOpenSpecies = { id -> navController.navigate(Routes.speciesDetail(id)) }
                )
            }
            composable(Routes.NITROGEN_CYCLE) {
                NitrogenCycleScreen(onBack = { navController.popBackStack() })
            }
            composable(Routes.DISEASE_GUIDE) {
                DiseaseGuideScreen(guides = diseaseGuides, onBack = { navController.popBackStack() })
            }
            composable(Routes.COMPATIBILITY) {
                CompatibilityScreen(allSpecies = allSpecies, onBack = { navController.popBackStack() })
            }
        }
                }
            }

            if (showBottomBar) {
                AquaHazeBottomBar(
                    tabs = bottomTabs,
                    currentRoute = currentRoute,
                    hazeState = hazeState,
                    darkTheme = darkTheme,
                    onSelectTab = { tab ->
                        navController.navigate(tab.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    modifier = Modifier.align(Alignment.BottomCenter)
                )
            }
        }

        // Signature Premium Expanding Card Overlay (card grows smoothly over blurred background!)
        expandedOrigin?.let { origin ->
            val liveSp = allSpecies.firstOrNull { it.id == origin.species.id } ?: origin.species
            SpeciesExpandOverlay(
                origin = origin,
                liveSpecies = liveSp,
                photoState = photoStates[liveSp.id] ?: PhotoFetchState.IDLE,
                onEnsurePhoto = { item, retry -> vm.ensureSpeciesPhoto(item, retry) },
                isFavorite = favIds.contains(origin.species.id),
                tanks = tanks,
                onToggleFavorite = vm::toggleFavorite,
                onAddToTank = { tankId, spId, qty -> vm.addStock(tankId, spId, qty) },
                onProgressChanged = { expandProgress = it },
                onDismissFinished = {
                    expandedOrigin = null
                    expandProgress = 0f
                }
            )
        }

        // Animated drop -> ripples -> AquaÇOMÜ emblem splash (once per cold launch, tap to skip)
        if (showSplash) {
            AquaSplashOverlay(onFinished = { showSplash = false })
        }
    }
}
