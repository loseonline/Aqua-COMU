package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        SpeciesEntity::class,
        FavoriteSpeciesEntity::class,
        TankEntity::class,
        TankStockEntity::class,
        WaterLogEntity::class,
        FeedingTaskEntity::class,
        CalculatorRecordEntity::class,
        DiseaseGuideEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class AquaTankDatabase : RoomDatabase() {
    abstract fun speciesDao(): SpeciesDao
    abstract fun favoriteDao(): FavoriteDao
    abstract fun tankDao(): TankDao
    abstract fun calculatorRecordDao(): CalculatorRecordDao
    abstract fun diseaseGuideDao(): DiseaseGuideDao

    companion object {
        @Volatile
        private var INSTANCE: AquaTankDatabase? = null

        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE species ADD COLUMN legalStatus TEXT NOT NULL DEFAULT 'Doğrulanmadı'")
                db.execSQL("ALTER TABLE species ADD COLUMN legalNote TEXT NOT NULL DEFAULT '33175 sayılı Resmî Gazete (21.02.2026) — resmî UİST ek listesi ayrıca kontrol edilmeli.'")
                db.execSQL("ALTER TABLE species ADD COLUMN photoAuthor TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE species ADD COLUMN photoLicense TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE species ADD COLUMN photoSourceUrl TEXT NOT NULL DEFAULT ''")

                db.execSQL("ALTER TABLE disease_guide ADD COLUMN treatmentInfo TEXT NOT NULL DEFAULT 'Rastgele ilaç uygulamayın; önce su kalitesini düzeltin ve gerekirse karantina tankında uzman önerisiyle tedavi uygulayın.'")
                db.execSQL("ALTER TABLE disease_guide ADD COLUMN photoAuthor TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE disease_guide ADD COLUMN photoLicense TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE disease_guide ADD COLUMN photoSourceUrl TEXT NOT NULL DEFAULT ''")
            }
        }

        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE species ADD COLUMN photoUrl TEXT NOT NULL DEFAULT ''")
            }
        }

        fun getInstance(context: Context): AquaTankDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AquaTankDatabase::class.java,
                    "aquatank_local.db"
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
