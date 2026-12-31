package com.example.data.local

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

data class BackupSummary(
    val tanks: Int,
    val stock: Int,
    val logs: Int,
    val tasks: Int,
    val favorites: Int,
    val calculations: Int
)

/**
 * Offline JSON backup serializer/deserializer for AquaÇOMÜ user data.
 * Uses Android's built-in org.json so zero external libraries or cloud services are required.
 */
object TankBackupManager {

    private const val FORMAT_VERSION = 1

    suspend fun exportToJson(db: AquaTankDatabase): Pair<String, BackupSummary> = withContext(Dispatchers.IO) {
        val tanks = db.tankDao().getAllTanksSnapshot()
        val stock = db.tankDao().getAllStockSnapshot()
        val logs = db.tankDao().getAllLogsSnapshot()
        val tasks = db.tankDao().getAllTasksSnapshot()
        val favorites = db.favoriteDao().getAllFavoriteIdsSnapshot()
        val calcs = db.calculatorRecordDao().getAllRecordsSnapshot()

        val root = JSONObject().apply {
            put("app", "AquaÇOMÜ")
            put("formatVersion", FORMAT_VERSION)
            put("exportedAt", System.currentTimeMillis())

            put("tanks", JSONArray().apply {
                tanks.forEach { t ->
                    put(JSONObject().apply {
                        put("id", t.id)
                        put("name", t.name)
                        put("systemType", t.systemType)
                        put("subCategory", t.subCategory)
                        put("lengthCm", t.lengthCm)
                        put("widthCm", t.widthCm)
                        put("heightCm", t.heightCm)
                        put("grossLiters", t.grossLiters)
                        put("netLiters", t.netLiters)
                        put("filterSpec", t.filterSpec)
                        put("heaterWatt", t.heaterWatt)
                        put("lightingSpec", t.lightingSpec)
                        put("substrate", t.substrate)
                        put("equipmentNotes", t.equipmentNotes)
                        put("cycleStage", t.cycleStage)
                        put("createdAt", t.createdAt)
                    })
                }
            })

            put("stock", JSONArray().apply {
                stock.forEach { s ->
                    put(JSONObject().apply {
                        put("tankId", s.tankId)
                        put("speciesId", s.speciesId)
                        put("quantity", s.quantity)
                        put("addedAt", s.addedAt)
                    })
                }
            })

            put("logs", JSONArray().apply {
                logs.forEach { l ->
                    put(JSONObject().apply {
                        put("tankId", l.tankId)
                        put("recordedAt", l.recordedAt)
                        l.tempC?.let { put("tempC", it) }
                        l.ph?.let { put("ph", it) }
                        l.ammoniaPpm?.let { put("ammoniaPpm", it) }
                        l.nitritePpm?.let { put("nitritePpm", it) }
                        l.nitratePpm?.let { put("nitratePpm", it) }
                        l.gh?.let { put("gh", it) }
                        l.kh?.let { put("kh", it) }
                        l.tds?.let { put("tds", it) }
                        l.salinityPpt?.let { put("salinityPpt", it) }
                        l.specificGravity?.let { put("specificGravity", it) }
                        l.alkalinityDkh?.let { put("alkalinityDkh", it) }
                        l.calciumPpm?.let { put("calciumPpm", it) }
                        l.magnesiumPpm?.let { put("magnesiumPpm", it) }
                        l.phosphatePpm?.let { put("phosphatePpm", it) }
                        put("notes", l.notes)
                    })
                }
            })

            put("tasks", JSONArray().apply {
                tasks.forEach { tk ->
                    put(JSONObject().apply {
                        put("tankId", tk.tankId)
                        put("foodType", tk.foodType)
                        put("timeLabel", tk.timeLabel)
                        put("frequencyLabel", tk.frequencyLabel)
                        put("portionNote", tk.portionNote)
                        put("isEnabled", tk.isEnabled)
                    })
                }
            })

            put("favorites", JSONArray().apply { favorites.forEach { put(it) } })

            put("calculatorRecords", JSONArray().apply {
                calcs.forEach { c ->
                    put(JSONObject().apply {
                        put("calcKey", c.calcKey)
                        put("calcTitle", c.calcTitle)
                        put("inputSummary", c.inputSummary)
                        put("resultSummary", c.resultSummary)
                        put("formulaUsed", c.formulaUsed)
                        put("createdAt", c.createdAt)
                    })
                }
            })
        }

        val summary = BackupSummary(tanks.size, stock.size, logs.size, tasks.size, favorites.size, calcs.size)
        root.toString(2) to summary
    }

    suspend fun importFromJson(db: AquaTankDatabase, rawJson: String): BackupSummary = withContext(Dispatchers.IO) {
        val root = JSONObject(rawJson)
        val tankIdMap = mutableMapOf<Long, Long>()
        val tankDao = db.tankDao()

        val tanksArr = root.optJSONArray("tanks") ?: JSONArray()
        for (i in 0 until tanksArr.length()) {
            val obj = tanksArr.getJSONObject(i)
            val oldId = obj.optLong("id", -1L)
            val newId = tankDao.insertTank(
                TankEntity(
                    name = obj.optString("name", "Akvaryum"),
                    systemType = obj.optString("systemType", "FRESH"),
                    subCategory = obj.optString("subCategory", "Tropikal"),
                    lengthCm = obj.optDouble("lengthCm", 60.0),
                    widthCm = obj.optDouble("widthCm", 30.0),
                    heightCm = obj.optDouble("heightCm", 35.0),
                    grossLiters = obj.optDouble("grossLiters", 63.0),
                    netLiters = obj.optDouble("netLiters", 50.0),
                    filterSpec = obj.optString("filterSpec", ""),
                    heaterWatt = obj.optInt("heaterWatt", 50),
                    lightingSpec = obj.optString("lightingSpec", ""),
                    substrate = obj.optString("substrate", ""),
                    equipmentNotes = obj.optString("equipmentNotes", ""),
                    cycleStage = obj.optString("cycleStage", "KURULUM"),
                    createdAt = obj.optLong("createdAt", System.currentTimeMillis())
                )
            )
            if (oldId >= 0L) tankIdMap[oldId] = newId
        }

        val stockArr = root.optJSONArray("stock") ?: JSONArray()
        var importedStock = 0
        for (i in 0 until stockArr.length()) {
            val obj = stockArr.getJSONObject(i)
            val newTankId = tankIdMap[obj.optLong("tankId", -1L)] ?: continue
            tankDao.insertStock(
                TankStockEntity(
                    tankId = newTankId,
                    speciesId = obj.optString("speciesId"),
                    quantity = obj.optInt("quantity", 1).coerceAtLeast(1),
                    addedAt = obj.optLong("addedAt", System.currentTimeMillis())
                )
            )
            importedStock++
        }

        val logsArr = root.optJSONArray("logs") ?: JSONArray()
        var importedLogs = 0
        for (i in 0 until logsArr.length()) {
            val obj = logsArr.getJSONObject(i)
            val newTankId = tankIdMap[obj.optLong("tankId", -1L)] ?: continue
            fun optD(k: String): Double? = if (obj.has(k) && !obj.isNull(k)) obj.optDouble(k) else null
            tankDao.insertWaterLog(
                WaterLogEntity(
                    tankId = newTankId,
                    recordedAt = obj.optLong("recordedAt", System.currentTimeMillis()),
                    tempC = optD("tempC"),
                    ph = optD("ph"),
                    ammoniaPpm = optD("ammoniaPpm"),
                    nitritePpm = optD("nitritePpm"),
                    nitratePpm = optD("nitratePpm"),
                    gh = optD("gh"),
                    kh = optD("kh"),
                    tds = optD("tds"),
                    salinityPpt = optD("salinityPpt"),
                    specificGravity = optD("specificGravity"),
                    alkalinityDkh = optD("alkalinityDkh"),
                    calciumPpm = optD("calciumPpm"),
                    magnesiumPpm = optD("magnesiumPpm"),
                    phosphatePpm = optD("phosphatePpm"),
                    notes = obj.optString("notes", "")
                )
            )
            importedLogs++
        }

        val tasksArr = root.optJSONArray("tasks") ?: JSONArray()
        var importedTasks = 0
        for (i in 0 until tasksArr.length()) {
            val obj = tasksArr.getJSONObject(i)
            val newTankId = tankIdMap[obj.optLong("tankId", -1L)] ?: continue
            tankDao.insertFeedingTask(
                FeedingTaskEntity(
                    tankId = newTankId,
                    foodType = obj.optString("foodType", "Ana Yem"),
                    timeLabel = obj.optString("timeLabel", "09:00"),
                    frequencyLabel = obj.optString("frequencyLabel", "Günlük"),
                    portionNote = obj.optString("portionNote", ""),
                    isEnabled = obj.optBoolean("isEnabled", true)
                )
            )
            importedTasks++
        }

        val favArr = root.optJSONArray("favorites") ?: JSONArray()
        var importedFavs = 0
        for (i in 0 until favArr.length()) {
            val spId = favArr.optString(i)
            if (spId.isNotBlank()) {
                db.favoriteDao().addFavorite(FavoriteSpeciesEntity(spId))
                importedFavs++
            }
        }

        val calcArr = root.optJSONArray("calculatorRecords") ?: JSONArray()
        var importedCalcs = 0
        for (i in 0 until calcArr.length()) {
            val obj = calcArr.getJSONObject(i)
            db.calculatorRecordDao().insertRecord(
                CalculatorRecordEntity(
                    calcKey = obj.optString("calcKey"),
                    calcTitle = obj.optString("calcTitle"),
                    inputSummary = obj.optString("inputSummary"),
                    resultSummary = obj.optString("resultSummary"),
                    formulaUsed = obj.optString("formulaUsed"),
                    createdAt = obj.optLong("createdAt", System.currentTimeMillis())
                )
            )
            importedCalcs++
        }

        BackupSummary(tanksArr.length(), importedStock, importedLogs, importedTasks, importedFavs, importedCalcs)
    }
}
