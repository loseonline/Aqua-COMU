package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.local.FeedingTaskEntity
import com.example.data.local.SpeciesEntity
import com.example.data.local.TankEntity
import com.example.data.local.TankStockEntity
import com.example.data.local.WaterLogEntity
import com.example.domain.CompatibilityEngine
import com.example.domain.CompatibilityStatus
import com.example.ui.components.SectionHeader
import com.example.ui.components.TankAlertsCard
import com.example.ui.components.TankMaintenanceCalendarCard
import com.example.ui.components.TankThresholdAlert
import com.example.ui.components.WaterSystemBadge
import com.example.ui.components.WaterTrendChartsCard
import com.example.ui.components.evaluateTankAlerts
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TankDetailScreen(
    tank: TankEntity?,
    stock: List<TankStockEntity>,
    logs: List<WaterLogEntity>,
    tasks: List<FeedingTaskEntity>,
    allSpecies: List<SpeciesEntity>,
    onBack: () -> Unit,
    onDeleteTank: () -> Unit,
    onUpdateCycleStage: (String) -> Unit,
    onAddStock: (String, Int) -> Unit,
    onUpdateStockQty: (TankStockEntity, Int) -> Unit,
    onAddLog: (WaterLogEntity) -> Unit,
    onToggleTask: (Long, Boolean) -> Unit,
    onAddTask: (FeedingTaskEntity) -> Unit,
    onOpenSpecies: (String) -> Unit
) {
    val context = LocalContext.current
    var showLogDialog by remember { mutableStateOf(false) }
    var showAddStockDialog by remember { mutableStateOf(false) }
    var showAddTaskDialog by remember { mutableStateOf(false) }
    val speciesMap = remember(allSpecies) { allSpecies.associateBy { it.id } }
    val stockSpeciesList = remember(stock, speciesMap) { stock.mapNotNull { speciesMap[it.speciesId] } }
    val alerts = remember(tank, stockSpeciesList, logs) {
        if (tank == null) emptyList() else evaluateTankAlerts(tank, stockSpeciesList, logs.firstOrNull())
    }
    val dateFmt = remember { SimpleDateFormat("dd.MM HH:mm", Locale.getDefault()) }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
                    actionIconContentColor = MaterialTheme.colorScheme.onBackground
                ),
                title = { Text(tank?.name ?: "Akvaryum") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Geri")
                    }
                },
                actions = {
                    if (tank != null) {
                        IconButton(
                            onClick = {
                                val summaryText = buildTankSummaryText(
                                    tank = tank,
                                    stock = stock,
                                    speciesMap = speciesMap,
                                    logs = logs,
                                    alerts = alerts,
                                    tasks = tasks,
                                    dateFmt = dateFmt
                                )
                                val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_SUBJECT, "${tank.name} — AquaÇOMÜ Akvaryum Özeti")
                                    putExtra(Intent.EXTRA_TEXT, summaryText)
                                }
                                context.startActivity(
                                    Intent.createChooser(sendIntent, "Akvaryum Özetini Paylaş")
                                )
                            },
                            modifier = Modifier.testTag("share_tank_summary_btn")
                        ) {
                            Icon(Icons.Filled.Share, contentDescription = "Özeti paylaş")
                        }
                        IconButton(onClick = { onDeleteTank(); onBack() }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Akvaryumu sil")
                        }
                    }
                }
            )
        }
    ) { innerPad ->
        if (tank == null) {
            Box(Modifier.fillMaxSize().padding(innerPad), contentAlignment = Alignment.Center) {
                Text("Akvaryum bulunamadı.")
            }
            return@Scaffold
        }

        val compat = remember(stockSpeciesList, tank.netLiters, tank.systemType) {
            CompatibilityEngine.evaluateCombination(stockSpeciesList, tank.netLiters, tank.systemType)
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Summary Card
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            WaterSystemBadge(tank.systemType)
                            Text(tank.subCategory, style = MaterialTheme.typography.titleSmall)
                        }
                        Text(
                            "${tank.netLiters.toInt()} L Net (${tank.grossLiters.toInt()} L Brüt) • ${tank.lengthCm.toInt()}×${tank.widthCm.toInt()}×${tank.heightCm.toInt()} cm",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text("Filtre: ${tank.filterSpec}", style = MaterialTheme.typography.bodySmall)
                        Text("Taban: ${tank.substrate} • Isıtıcı: ${if (tank.heaterWatt > 0) "${tank.heaterWatt} W" else "Gerekmez"}", style = MaterialTheme.typography.bodySmall)
                        Spacer(Modifier.height(4.dp))
                        Text("Azot Döngüsü Aşaması:", style = MaterialTheme.typography.labelMedium)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("KURULUM", "AMONYAK", "NITRIT", "TAMAMLANDI").forEach { stage ->
                                FilterChip(
                                    selected = tank.cycleStage == stage,
                                    onClick = { onUpdateCycleStage(stage) },
                                    label = { Text(stage, style = MaterialTheme.typography.labelSmall) }
                                )
                            }
                        }
                    }
                }
            }

            // Dynamic Threshold Alerts & Water Trend Curve Charts
            item {
                TankAlertsCard(alerts = alerts)
            }
            item {
                WaterTrendChartsCard(
                    tank = tank,
                    stockSpecies = stockSpeciesList,
                    logs = logs
                )
            }

            // Compatibility status
            if (stockSpeciesList.isNotEmpty()) {
                item {
                    val color = when (compat.overall) {
                        CompatibilityStatus.SUITABLE -> StatusSafe
                        CompatibilityStatus.CONDITIONAL -> StatusCaution
                        CompatibilityStatus.INCOMPATIBLE -> StatusDanger
                    }
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = color.copy(alpha = 0.14f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Text("Mevcut Canlı Uyumu: ${compat.overall.labelTr}", color = color, fontWeight = FontWeight.Bold)
                            Text(compat.summary, style = MaterialTheme.typography.bodySmall)
                            compat.issues.forEach {
                                Text("• ${it.title}: ${it.detail}", style = MaterialTheme.typography.bodySmall, color = color)
                            }
                        }
                    }
                }
            }

            // Stock list
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    SectionHeader("Akvaryum Canlıları (${stock.sumOf { it.quantity }})", modifier = Modifier.weight(1f))
                    OutlinedButton(onClick = { showAddStockDialog = true }) {
                        Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Canlı Ekle")
                    }
                }
            }
            if (stock.isEmpty()) {
                item { Text("Henüz canlı eklenmedi. Döngü tamamlandıktan sonra ekleyin.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
            } else {
                items(stock, key = { "stock_${it.id}" }) { st ->
                    val sp = speciesMap[st.speciesId]
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        onClick = { sp?.let { onOpenSpecies(it.id) } }
                    ) {
                        Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(sp?.nameTr ?: st.speciesId, style = MaterialTheme.typography.titleSmall)
                                Text("${sp?.scientificName.orEmpty()} • Min ${sp?.minTankLiters ?: 0} L", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(onClick = { onUpdateStockQty(st, -1) }) { Icon(Icons.Filled.Remove, contentDescription = "Azalt") }
                            Text("${st.quantity}", fontWeight = FontWeight.Bold)
                            IconButton(onClick = { onUpdateStockQty(st, 1) }) { Icon(Icons.Filled.Add, contentDescription = "Artır") }
                        }
                    }
                }
            }

            // Water Logs (Freshwater vs Saltwater specialized fields!)
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    SectionHeader(
                        if (tank.systemType == "SALT") "Deniz / Resif Su Testleri" else "Su Parametre Ölçümleri",
                        modifier = Modifier.weight(1f)
                    )
                    Button(onClick = { showLogDialog = true }) {
                        Text("Test Kaydet")
                    }
                }
            }
            if (logs.isEmpty()) {
                item { Text("Henüz su ölçümü yok. İlk testinizi kaydedin.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
            } else {
                items(logs.take(10), key = { "log_${it.id}" }) { log ->
                    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                        Column(Modifier.padding(12.dp).fillMaxWidth()) {
                            Text(dateFmt.format(Date(log.recordedAt)), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            val line = if (tank.systemType == "SALT") {
                                "Isı: ${log.tempC ?: "-"}°C | pH: ${log.ph ?: "-"} | Tuzluluk: ${log.salinityPpt ?: "-"} ppt (SG ${log.specificGravity ?: "-"}) | dKH: ${log.alkalinityDkh ?: "-"} | Ca: ${log.calciumPpm ?: "-"} | Mg: ${log.magnesiumPpm ?: "-"} | PO4: ${log.phosphatePpm ?: "-"} | NO3: ${log.nitratePpm ?: "-"}"
                            } else {
                                "Isı: ${log.tempC ?: "-"}°C | pH: ${log.ph ?: "-"} | NH3: ${log.ammoniaPpm ?: "-"} | NO2: ${log.nitritePpm ?: "-"} | NO3: ${log.nitratePpm ?: "-"} | GH: ${log.gh ?: "-"} | KH: ${log.kh ?: "-"} | TDS: ${log.tds ?: "-"}"
                            }
                            Text(line, style = MaterialTheme.typography.bodySmall)
                            if (log.notes.isNotBlank()) Text(log.notes, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            // 7-Day Maintenance Calendar & Feeding Schedule
            item {
                TankMaintenanceCalendarCard(tank = tank, tasks = tasks)
            }
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    SectionHeader("Yemleme Takvimi", modifier = Modifier.weight(1f))
                    TextButton(onClick = { showAddTaskDialog = true }) { Text("+ Öğün Ekle") }
                }
            }
            items(tasks, key = { "task_${it.id}" }) { t ->
                Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("${t.timeLabel} • ${t.foodType}", style = MaterialTheme.typography.titleSmall)
                            Text("${t.frequencyLabel} — ${t.portionNote}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(checked = t.isEnabled, onCheckedChange = { onToggleTask(t.id, it) })
                    }
                }
            }
            item { Spacer(Modifier.height(20.dp)) }
        }
    }

    if (showLogDialog && tank != null) {
        AddWaterLogDialog(
            tankId = tank.id,
            isSalt = tank.systemType == "SALT",
            onDismiss = { showLogDialog = false },
            onSave = { log ->
                onAddLog(log)
                showLogDialog = false
            }
        )
    }

    if (showAddStockDialog && tank != null) {
        AlertDialog(
            onDismissRequest = { showAddStockDialog = false },
            title = { Text("Canlı Ekle") },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    allSpecies.forEach { sp ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            onClick = {
                                onAddStock(sp.id, sp.schoolingMinCount.coerceAtLeast(1))
                                showAddStockDialog = false
                            }
                        ) {
                            Row(Modifier.padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(sp.nameTr, style = MaterialTheme.typography.bodyMedium)
                                Text("${sp.minTankLiters}L+", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showAddStockDialog = false }) { Text("Kapat") } }
        )
    }

    if (showAddTaskDialog && tank != null) {
        var food by remember { mutableStateOf("Spirulina / Dip Tableti") }
        var time by remember { mutableStateOf("20:00") }
        var freq by remember { mutableStateOf("Günlük") }
        AlertDialog(
            onDismissRequest = { showAddTaskDialog = false },
            title = { Text("Yemleme Öğünü Ekle") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(food, { food = it }, label = { Text("Yem Türü") }, singleLine = true)
                    OutlinedTextField(time, { time = it }, label = { Text("Saat (ör. 09:00)") }, singleLine = true)
                    OutlinedTextField(freq, { freq = it }, label = { Text("Sıklık") }, singleLine = true)
                }
            },
            confirmButton = {
                Button(onClick = {
                    onAddTask(FeedingTaskEntity(tankId = tank.id, foodType = food, timeLabel = time, frequencyLabel = freq, portionNote = "Aşırı yemlemeden kaçının"))
                    showAddTaskDialog = false
                }) { Text("Ekle") }
            },
            dismissButton = { TextButton(onClick = { showAddTaskDialog = false }) { Text("İptal") } }
        )
    }
}

@Composable
private fun AddWaterLogDialog(
    tankId: Long,
    isSalt: Boolean,
    onDismiss: () -> Unit,
    onSave: (WaterLogEntity) -> Unit
) {
    var temp by remember { mutableStateOf("25.0") }
    var ph by remember { mutableStateOf(if (isSalt) "8.2" else "7.0") }
    var nh3 by remember { mutableStateOf("0") }
    var no2 by remember { mutableStateOf("0") }
    var no3 by remember { mutableStateOf("10") }
    var gh by remember { mutableStateOf("8") }
    var kh by remember { mutableStateOf(if (isSalt) "8.5" else "4") }
    var tds by remember { mutableStateOf("180") }
    var salinity by remember { mutableStateOf("35") }
    var ca by remember { mutableStateOf("420") }
    var mg by remember { mutableStateOf("1320") }
    var po4 by remember { mutableStateOf("0.05") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isSalt) "Deniz/Resif Ölçümü Ekle" else "Tatlı Su Ölçümü Ekle") },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(temp, { temp = it }, label = { Text("Sıcaklık (°C)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                OutlinedTextField(ph, { ph = it }, label = { Text("pH") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                OutlinedTextField(nh3, { nh3 = it }, label = { Text("Amonyak NH3 (ppm)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                OutlinedTextField(no2, { no2 = it }, label = { Text("Nitrit NO2 (ppm)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                OutlinedTextField(no3, { no3 = it }, label = { Text("Nitrat NO3 (ppm)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                if (isSalt) {
                    OutlinedTextField(salinity, { salinity = it }, label = { Text("Tuzluluk (ppt)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                    OutlinedTextField(kh, { kh = it }, label = { Text("Alkalinite (dKH)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                    OutlinedTextField(ca, { ca = it }, label = { Text("Kalsiyum (ppm)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                    OutlinedTextField(mg, { mg = it }, label = { Text("Magnezyum (ppm)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                    OutlinedTextField(po4, { po4 = it }, label = { Text("Fosfat PO4 (ppm)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                } else {
                    OutlinedTextField(gh, { gh = it }, label = { Text("GH (dGH)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                    OutlinedTextField(kh, { kh = it }, label = { Text("KH (dKH)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                    OutlinedTextField(tds, { tds = it }, label = { Text("TDS (ppm)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), singleLine = true)
                }
            }
        },
        confirmButton = {
            Button(onClick = {
                val ppt = salinity.toDoubleOrNull()
                onSave(
                    WaterLogEntity(
                        tankId = tankId,
                        tempC = temp.toDoubleOrNull(),
                        ph = ph.toDoubleOrNull(),
                        ammoniaPpm = nh3.toDoubleOrNull(),
                        nitritePpm = no2.toDoubleOrNull(),
                        nitratePpm = no3.toDoubleOrNull(),
                        gh = if (isSalt) null else gh.toDoubleOrNull(),
                        kh = if (isSalt) null else kh.toDoubleOrNull(),
                        tds = if (isSalt) null else tds.toDoubleOrNull(),
                        salinityPpt = if (isSalt) ppt else null,
                        specificGravity = if (isSalt && ppt != null) 1.0 + (ppt * 0.00072) else null,
                        alkalinityDkh = if (isSalt) kh.toDoubleOrNull() else null,
                        calciumPpm = if (isSalt) ca.toDoubleOrNull() else null,
                        magnesiumPpm = if (isSalt) mg.toDoubleOrNull() else null,
                        phosphatePpm = if (isSalt) po4.toDoubleOrNull() else null
                    )
                )
            }) { Text("Kaydet") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("İptal") } }
    )
}

private fun buildTankSummaryText(
    tank: TankEntity,
    stock: List<TankStockEntity>,
    speciesMap: Map<String, SpeciesEntity>,
    logs: List<WaterLogEntity>,
    alerts: List<TankThresholdAlert>,
    tasks: List<FeedingTaskEntity>,
    dateFmt: SimpleDateFormat
): String = buildString {
    appendLine("AquaÇOMÜ — Akvaryum Bakım & Ölçüm Özeti")
    appendLine("Tank: ${tank.name} (${tank.systemType} • ${tank.subCategory})")
    appendLine("Hacim: ${tank.netLiters.toInt()} L Net (${tank.grossLiters.toInt()} L Brüt) | Ölçü: ${tank.lengthCm.toInt()}×${tank.widthCm.toInt()}×${tank.heightCm.toInt()} cm")
    appendLine("Döngü Aşaması: ${tank.cycleStage}")
    appendLine("Ekipman: ${tank.filterSpec} | Taban: ${tank.substrate} | Isıtıcı: ${if (tank.heaterWatt > 0) "${tank.heaterWatt} W" else "Gerekmez"}")
    appendLine()

    appendLine("Canlılar (${stock.sumOf { it.quantity }} adet):")
    if (stock.isEmpty()) {
        appendLine("• Henüz canlı eklenmedi.")
    } else {
        stock.forEach { st ->
            val sp = speciesMap[st.speciesId]
            appendLine("• ${sp?.nameTr ?: st.speciesId} ×${st.quantity}")
        }
    }
    appendLine()

    appendLine("Son Su Ölçümü:")
    val latest = logs.firstOrNull()
    if (latest == null) {
        appendLine("• Henüz su ölçümü kaydedilmedi.")
    } else {
        appendLine("• Tarih: ${dateFmt.format(Date(latest.recordedAt))}")
        if (tank.systemType == "SALT") {
            appendLine("• Isı: ${latest.tempC ?: "-"} °C | pH: ${latest.ph ?: "-"} | Tuzluluk: ${latest.salinityPpt ?: "-"} ppt (SG ${latest.specificGravity ?: "-"})")
            appendLine("• dKH: ${latest.alkalinityDkh ?: "-"} | Ca: ${latest.calciumPpm ?: "-"} | Mg: ${latest.magnesiumPpm ?: "-"} | PO4: ${latest.phosphatePpm ?: "-"} | NO3: ${latest.nitratePpm ?: "-"}")
        } else {
            appendLine("• Isı: ${latest.tempC ?: "-"} °C | pH: ${latest.ph ?: "-"} | NH3: ${latest.ammoniaPpm ?: "-"} ppm | NO2: ${latest.nitritePpm ?: "-"} ppm | NO3: ${latest.nitratePpm ?: "-"} ppm")
            appendLine("• GH: ${latest.gh ?: "-"} | KH: ${latest.kh ?: "-"} | TDS: ${latest.tds ?: "-"} ppm")
        }
        if (latest.notes.isNotBlank()) appendLine("• Not: ${latest.notes}")
    }
    appendLine()

    appendLine("Parametre Uyarıları:")
    alerts.forEach { a ->
        appendLine("• [${a.severity.name}] ${a.title}: ${a.detail}")
    }
    appendLine()

    val activeTasks = tasks.filter { it.isEnabled }
    appendLine("Aktif Yemleme & Bakım Görevleri (${activeTasks.size}):")
    if (activeTasks.isEmpty()) {
        appendLine("• Aktif görev yok.")
    } else {
        activeTasks.forEach { t ->
            appendLine("• ${t.timeLabel} (${t.frequencyLabel}) — ${t.foodType}: ${t.portionNote}")
        }
    }
}
