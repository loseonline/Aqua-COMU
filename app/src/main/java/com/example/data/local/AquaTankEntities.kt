package com.example.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "species",
    indices = [
        Index(value = ["waterSystem"]),
        Index(value = ["category"]),
        Index(value = ["subGroup"]),
        Index(value = ["nameTr"]),
        Index(value = ["nameEn"]),
        Index(value = ["scientificName"]),
        Index(value = ["difficulty"])
    ]
)
data class SpeciesEntity(
    @PrimaryKey val id: String,
    val nameTr: String,
    val nameEn: String,
    val scientificName: String,
    val acceptedTaxonName: String,
    val synonyms: String,
    val family: String,
    val genus: String,
    val waterSystem: String,     // FRESH, SALT, BRACKISH, COLD
    val category: String,        // FISH, SHRIMP, SNAIL, INVERT, CORAL, PLANT
    val subGroup: String,        // e.g. Canlı doğuranlar, Tetralar, Tang ve Cerrah
    val nativeRegion: String,
    val naturalHabitat: String,
    val naturalVsCaptiveNote: String,
    val adultAppearance: String,
    val juvenileAppearance: String,
    // Water Parameters (Captive Care Ranges)
    val tempMinC: Double,
    val tempIdealMinC: Double,
    val tempIdealMaxC: Double,
    val tempMaxC: Double,
    val phMin: Double,
    val phIdealMin: Double,
    val phIdealMax: Double,
    val phMax: Double,
    val ghRange: String,
    val khRange: String,
    val tdsRange: String,
    val conductivityRange: String,
    val salinityPptMin: Double,
    val salinityPptMax: Double,
    val salinityNote: String,
    val oxygenNeed: String,
    val flowNeed: String,
    val waterChangePct: Int,
    val tempRiskNote: String,
    val phRiskNote: String,
    val hardnessRiskNote: String,
    val suddenChangeEffect: String,
    // Physical & Behavioral
    val maxSizeCm: Double,
    val lifespanYears: String,
    val swimmingLevel: String,
    val temperament: String,     // Barışçıl, Yarı agresif, Agresif, Bölgeci
    val aggressionLevel: Int,    // 1..5
    val territoriality: String,
    val schoolingMinCount: Int,
    val hidingNeed: String,
    val activityCycle: String,   // Gündüz, Gece, Alacakaranlık
    val socialNotes: String,
    // Care & Plant/Coral Extras
    val minTankLiters: Int,
    val recommendedTankLiters: Int,
    val goodTankmates: String,
    val badTankmates: String,
    val filtrationNeed: String,
    val substratePreference: String,
    val decorNeed: String,
    val lightingNeed: String,
    val co2Need: String,
    val nutrientNeed: String,
    val growthRate: String,
    // Nutrition
    val dietType: String,        // ETÇİL, OTÇUL, HEPÇİL, FOTOSENTETİK
    val naturalDiet: String,
    val recommendedFoods: String,
    val feedingFrequency: String,
    val portionNote: String,
    val fryVsAdultDiet: String,
    val vitaminNotes: String,
    val breedingNotes: String,
    val difficulty: String,      // KOLAY, ORTA, ZOR, UZMAN
    // Health
    val commonDiseases: String,
    val diseaseSymptoms: String,
    val stressSymptoms: String,
    val normalBehavior: String,
    val abnormalBehavior: String,
    val preventiveCare: String,
    // Scientific Source & Verification
    val sourceName: String,
    val sourceUrl: String,
    val lastVerifiedDate: String,
    val confidenceLevel: String, // YÜKSEK, ORTA, SINIRLI
    val imageKey: String = "freshwater", // freshwater, reef, shrimp, wizard
    val isCustomAdded: Boolean = false,
    val legalStatus: String = "Doğrulanmadı",
    val legalNote: String = "33175 sayılı Resmî Gazete (21.02.2026) — resmî UİST ek listesi ayrıca kontrol edilmeli.",
    val photoUrl: String = "",
    val photoAuthor: String = "",
    val photoLicense: String = "",
    val photoSourceUrl: String = ""
)

@Entity(tableName = "favorite_species")
data class FavoriteSpeciesEntity(
    @PrimaryKey val speciesId: String,
    val addedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "tanks")
data class TankEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val systemType: String,      // FRESH, SALT, BRACKISH, COLD
    val subCategory: String,     // Tropikal, Bitkili, Karides, Resif, FOWLR, Japon, Ciklet...
    val lengthCm: Double,
    val widthCm: Double,
    val heightCm: Double,
    val grossLiters: Double,
    val netLiters: Double,
    val filterSpec: String,
    val heaterWatt: Int,
    val lightingSpec: String,
    val substrate: String,
    val equipmentNotes: String,
    val cycleStage: String,      // KURULUM, AMONYAK, NITRIT, TAMAMLANDI
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "tank_stock",
    foreignKeys = [
        ForeignKey(
            entity = TankEntity::class,
            parentColumns = ["id"],
            childColumns = ["tankId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("tankId"), Index("speciesId")]
)
data class TankStockEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val tankId: Long,
    val speciesId: String,
    val quantity: Int,
    val addedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "water_logs",
    foreignKeys = [
        ForeignKey(
            entity = TankEntity::class,
            parentColumns = ["id"],
            childColumns = ["tankId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("tankId"), Index("recordedAt")]
)
data class WaterLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val tankId: Long,
    val tempC: Double? = null,
    val ph: Double? = null,
    val ammoniaPpm: Double? = null,
    val nitritePpm: Double? = null,
    val nitratePpm: Double? = null,
    val gh: Double? = null,
    val kh: Double? = null,
    val tds: Double? = null,
    // Saltwater / Reef specialized parameters
    val salinityPpt: Double? = null,
    val specificGravity: Double? = null,
    val alkalinityDkh: Double? = null,
    val calciumPpm: Double? = null,
    val magnesiumPpm: Double? = null,
    val phosphatePpm: Double? = null,
    val rodiTds: Double? = null,
    val notes: String = "",
    val recordedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "feeding_tasks",
    foreignKeys = [
        ForeignKey(
            entity = TankEntity::class,
            parentColumns = ["id"],
            childColumns = ["tankId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("tankId")]
)
data class FeedingTaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val tankId: Long,
    val foodType: String,
    val timeLabel: String,
    val frequencyLabel: String,
    val portionNote: String,
    val isEnabled: Boolean = true
)

@Entity(
    tableName = "calculator_records",
    indices = [Index("calcKey"), Index("createdAt")]
)
data class CalculatorRecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val calcKey: String,
    val calcTitle: String,
    val inputSummary: String,
    val resultSummary: String,
    val formulaUsed: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "disease_guide",
    indices = [Index("waterSystem")]
)
data class DiseaseGuideEntity(
    @PrimaryKey val id: String,
    val symptomTitle: String,
    val waterSystem: String,     // ALL, FRESH, SALT, SHRIMP, CORAL
    val visualSigns: String,
    val checkWaterFirst: String,
    val possibleCauses: String,
    val differentialInfo: String,
    val speciesRisks: String,
    val safeSupportSteps: String,
    val vetReferralNote: String,
    val sourceName: String,
    val treatmentInfo: String = "Rastgele ilaç uygulamayın; önce su kalitesini düzeltin ve gerekirse karantina tankında uzman önerisiyle tedavi uygulayın.",
    val photoAuthor: String = "",
    val photoLicense: String = "",
    val photoSourceUrl: String = ""
)
