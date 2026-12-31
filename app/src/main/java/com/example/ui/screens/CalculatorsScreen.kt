package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.local.CalculatorRecordEntity
import com.example.domain.AquariumCalculators
import com.example.domain.CalcCategory
import com.example.domain.CalculatorDef
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.StatusSafe
import com.example.ui.theme.Turquoise
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CalculatorsScreen(
    recentRecords: List<CalculatorRecordEntity>,
    electricityRateTry: Double,
    onSaveRecord: (calcKey: String, calcTitle: String, inputSummary: String, resultSummary: String, formulaUsed: String) -> Unit,
    onDeleteRecord: (Long) -> Unit,
    onClearHistory: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf<CalcCategory?>(null) }
    var showHistory by remember { mutableStateOf(false) }
    var activeCalc by remember { mutableStateOf<CalculatorDef?>(null) }

    val filteredCalcs = remember(selectedCategory) {
        if (selectedCategory == null) AquariumCalculators.all
        else AquariumCalculators.all.filter { it.category == selectedCategory }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Hesaplayıcılar", style = MaterialTheme.typography.headlineLarge)
                    Text(
                        "20 bilimsel formül • Sonuçlar Room'a kaydedilir",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                FilterChip(
                    selected = showHistory,
                    onClick = { showHistory = !showHistory },
                    label = { Text("Geçmiş (${recentRecords.size})") },
                    leadingIcon = { Icon(Icons.Filled.History, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    modifier = Modifier.testTag("calc_history_toggle")
                )
            }
            if (!showHistory) {
                Spacer(Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedCategory == null,
                            onClick = { selectedCategory = null },
                            label = { Text("Tümü (20)") }
                        )
                    }
                    items(CalcCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat.labelTr) }
                        )
                    }
                }
            }
        }

        if (showHistory) {
            if (recentRecords.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(32.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Henüz kayıtlı hesaplama yok", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Bir hesaplayıcı açıp 'Geçmişe Kaydet' dediğinizde çevrimdışı Room veritabanında saklanır.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                val dateFmt = remember { SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()) }
                LazyColumn(
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 116.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            TextButton(onClick = onClearHistory) { Text("Tüm Geçmişi Temizle") }
                        }
                    }
                    items(recentRecords, key = { it.id }) { rec ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(rec.calcTitle, style = MaterialTheme.typography.titleSmall)
                                    Text(rec.resultSummary, style = MaterialTheme.typography.bodyMedium, color = StatusSafe, fontWeight = FontWeight.SemiBold)
                                    Text(rec.inputSummary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text(dateFmt.format(Date(rec.createdAt)), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                IconButton(onClick = { onDeleteRecord(rec.id) }) {
                                    Icon(Icons.Filled.Delete, contentDescription = "Sil")
                                }
                            }
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 116.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredCalcs, key = { it.key }) { calc ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("calc_card_${calc.key}"),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        tonalElevation = 1.dp,
                        onClick = { activeCalc = calc }
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = OceanBlue.copy(alpha = 0.14f),
                                modifier = Modifier.size(44.dp)
                            ) {
                                Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        "${calc.index}",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = OceanBlue,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(calc.title, style = MaterialTheme.typography.titleMedium)
                                Text(
                                    calc.shortDesc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(Icons.Filled.Calculate, contentDescription = "Aç", tint = Turquoise)
                        }
                    }
                }
            }
        }
    }

    activeCalc?.let { calc ->
        CalculatorDialog(
            calc = calc,
            electricityRateTry = electricityRateTry,
            onDismiss = { activeCalc = null },
            onSave = { inputs, res, formula ->
                onSaveRecord(calc.key, calc.title, inputs, res, formula)
                activeCalc = null
            }
        )
    }
}

@Composable
private fun CalculatorDialog(
    calc: CalculatorDef,
    electricityRateTry: Double,
    onDismiss: () -> Unit,
    onSave: (String, String, String) -> Unit
) {
    val fieldValues = remember(calc.key) {
        mutableStateMapOf<String, String>().apply {
            calc.fields.forEach { f ->
                val initial = if (calc.key == "electric_cost" && f.key == "rateTry") {
                    String.format(Locale.US, "%.2f", electricityRateTry)
                } else f.defaultValue
                put(f.key, initial)
            }
        }
    }

    val numericMap = calc.fields.associate { f ->
        f.key to (fieldValues[f.key]?.replace(",", ".")?.toDoubleOrNull() ?: f.defaultValue.toDoubleOrNull() ?: 0.0)
    }
    val output = remember(numericMap) { calc.compute(numericMap) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("${calc.index}. ${calc.title}") },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (calc.key == "gross_net_volume") {
                    val l = (numericMap["length"] ?: 60.0).coerceAtLeast(10.0)
                    val w = (numericMap["width"] ?: 30.0).coerceAtLeast(10.0)
                    val h = (numericMap["height"] ?: 35.0).coerceAtLeast(10.0)
                    val sub = (numericMap["substrate"] ?: 4.0).coerceAtLeast(0.0)
                    val dec = (numericMap["decorPct"] ?: 12.0).coerceIn(0.0, 80.0)
                    val grossL = (l * w * h) / 1000.0
                    val usableH = (h - sub - 2.0).coerceAtLeast(1.0)
                    val netL = ((l * w * usableH) / 1000.0) * (1.0 - dec / 100.0)
                    val fillFrac = (netL / grossL.coerceAtLeast(1.0)).toFloat().coerceIn(0.18f, 0.92f)
                    com.example.ui.components.AquaTankFillVisual(
                        fillFraction = fillFrac,
                        netLitersLabel = "${netL.toInt()} L",
                        subtitleLabel = "Brüt ${grossL.toInt()} L • Net tahmini",
                        height = 148.dp
                    )
                }
                calc.fields.forEach { f ->
                    OutlinedTextField(
                        value = fieldValues[f.key].orEmpty(),
                        onValueChange = { fieldValues[f.key] = it },
                        label = { Text("${f.label} (${f.unit})") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Spacer(Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = StatusSafe.copy(alpha = 0.14f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            output.headlineResult,
                            style = MaterialTheme.typography.titleMedium,
                            color = StatusSafe,
                            fontWeight = FontWeight.Bold
                        )
                        Text(output.detailText, style = MaterialTheme.typography.bodySmall)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Formül: ${output.formula}",
                            style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMono),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            "Varsayım: ${output.assumptions}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val inputSummary = calc.fields.joinToString(", ") { "${it.label}: ${fieldValues[it.key]} ${it.unit}" }
                    onSave(inputSummary, output.headlineResult, output.formula)
                },
                modifier = Modifier.testTag("save_calc_btn")
            ) {
                Icon(Icons.Filled.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text("Kaydet")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Kapat") }
        }
    )
}
