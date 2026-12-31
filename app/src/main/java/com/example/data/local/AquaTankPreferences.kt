package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.aquaTankDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "aquatank_preferences"
)

enum class ThemeMode { SYSTEM, LIGHT, DARK }

data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.DARK,
    val useMetricLiters: Boolean = true,
    val electricityRateTry: Double = 2.60,
    val onboardingCompleted: Boolean = false,
    val activeTankId: Long = -1L,
    val remindersEnabled: Boolean = false,
    val seedVersion: Int = 0,
    val selectedProvince: String = "Çanakkale",
    val selectedDistrict: String = "Merkez",
    val lastQuizScore: Int = -1,
    val lastQuizTotal: Int = 8,
    val lastQuizRiskLabel: String = "",
    val guidesReadConfirmed: Boolean = false,
    val isProMode: Boolean = false,
    val simplePlantedSelected: Boolean = false,
    val simpleCompletedStep: Int = 0,
    val reduceAnimations: Boolean = false
)

class AquaTankPreferences(private val context: Context) {
    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val USE_METRIC = booleanPreferencesKey("use_metric_liters")
        val ELECTRICITY_RATE = doublePreferencesKey("electricity_rate_try")
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val ACTIVE_TANK_ID = longPreferencesKey("active_tank_id")
        val REMINDERS_ENABLED = booleanPreferencesKey("reminders_enabled")
        val SEED_VERSION = intPreferencesKey("seed_version")
        val SELECTED_PROVINCE = stringPreferencesKey("selected_province")
        val SELECTED_DISTRICT = stringPreferencesKey("selected_district")
        val LAST_QUIZ_SCORE = intPreferencesKey("last_quiz_score")
        val LAST_QUIZ_TOTAL = intPreferencesKey("last_quiz_total")
        val LAST_QUIZ_RISK = stringPreferencesKey("last_quiz_risk")
        val GUIDES_READ = booleanPreferencesKey("guides_read_confirmed")
        val IS_PRO_MODE = booleanPreferencesKey("is_pro_mode")
        val SIMPLE_PLANTED = booleanPreferencesKey("simple_planted_selected")
        val SIMPLE_COMPLETED_STEP = intPreferencesKey("simple_completed_step")
        val REDUCE_ANIMATIONS = booleanPreferencesKey("reduce_animations")
    }

    val userPreferencesFlow: Flow<UserPreferences> = context.aquaTankDataStore.data.map { prefs ->
        val modeName = prefs[Keys.THEME_MODE] ?: ThemeMode.DARK.name
        val mode = runCatching { ThemeMode.valueOf(modeName) }.getOrDefault(ThemeMode.DARK)
        UserPreferences(
            themeMode = mode,
            useMetricLiters = prefs[Keys.USE_METRIC] ?: true,
            electricityRateTry = prefs[Keys.ELECTRICITY_RATE] ?: 2.60,
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false,
            activeTankId = prefs[Keys.ACTIVE_TANK_ID] ?: -1L,
            remindersEnabled = prefs[Keys.REMINDERS_ENABLED] ?: false,
            seedVersion = prefs[Keys.SEED_VERSION] ?: 0,
            selectedProvince = prefs[Keys.SELECTED_PROVINCE] ?: "Çanakkale",
            selectedDistrict = prefs[Keys.SELECTED_DISTRICT] ?: "Merkez",
            lastQuizScore = prefs[Keys.LAST_QUIZ_SCORE] ?: -1,
            lastQuizTotal = prefs[Keys.LAST_QUIZ_TOTAL] ?: 8,
            lastQuizRiskLabel = prefs[Keys.LAST_QUIZ_RISK] ?: "",
            guidesReadConfirmed = prefs[Keys.GUIDES_READ] ?: false,
            isProMode = prefs[Keys.IS_PRO_MODE] ?: false,
            simplePlantedSelected = prefs[Keys.SIMPLE_PLANTED] ?: false,
            simpleCompletedStep = prefs[Keys.SIMPLE_COMPLETED_STEP] ?: 0,
            reduceAnimations = prefs[Keys.REDUCE_ANIMATIONS] ?: false
        )
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.aquaTankDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setUseMetricLiters(metric: Boolean) {
        context.aquaTankDataStore.edit { it[Keys.USE_METRIC] = metric }
    }

    suspend fun setElectricityRate(rateTry: Double) {
        context.aquaTankDataStore.edit { it[Keys.ELECTRICITY_RATE] = rateTry.coerceAtLeast(0.0) }
    }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        context.aquaTankDataStore.edit { it[Keys.ONBOARDING_COMPLETED] = completed }
    }

    suspend fun setActiveTankId(tankId: Long) {
        context.aquaTankDataStore.edit { it[Keys.ACTIVE_TANK_ID] = tankId }
    }

    suspend fun setRemindersEnabled(enabled: Boolean) {
        context.aquaTankDataStore.edit { it[Keys.REMINDERS_ENABLED] = enabled }
    }

    suspend fun setSeedVersion(version: Int) {
        context.aquaTankDataStore.edit { it[Keys.SEED_VERSION] = version }
    }

    suspend fun setLocation(province: String, district: String) {
        context.aquaTankDataStore.edit {
            it[Keys.SELECTED_PROVINCE] = province
            it[Keys.SELECTED_DISTRICT] = district
        }
    }

    suspend fun setQuizResult(score: Int, total: Int, riskLabel: String) {
        context.aquaTankDataStore.edit {
            it[Keys.LAST_QUIZ_SCORE] = score
            it[Keys.LAST_QUIZ_TOTAL] = total
            it[Keys.LAST_QUIZ_RISK] = riskLabel
        }
    }

    suspend fun setGuidesReadConfirmed(confirmed: Boolean) {
        context.aquaTankDataStore.edit { it[Keys.GUIDES_READ] = confirmed }
    }

    suspend fun setProMode(isPro: Boolean) {
        context.aquaTankDataStore.edit { it[Keys.IS_PRO_MODE] = isPro }
    }

    suspend fun setSimplePlantedSelected(planted: Boolean) {
        context.aquaTankDataStore.edit { it[Keys.SIMPLE_PLANTED] = planted }
    }

    suspend fun setSimpleCompletedStep(step: Int) {
        context.aquaTankDataStore.edit { it[Keys.SIMPLE_COMPLETED_STEP] = step }
    }

    suspend fun setReduceAnimations(reduce: Boolean) {
        context.aquaTankDataStore.edit { it[Keys.REDUCE_ANIMATIONS] = reduce }
    }
}
