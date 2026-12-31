package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.local.SpeciesEntity
import com.example.domain.CompatibilityEngine
import com.example.domain.CompatibilityStatus
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CompatibilityScreen(
    allSpecies: List<SpeciesEntity>,
    onBack: () -> Unit
) {
    val pickedIds = remember { mutableStateListOf("neon_tetra", "corydoras") }
    var litersText by remember { mutableStateOf("80") }
    var systemFilter by remember { mutableStateOf("ALL") }

    val visibleSpecies = remember(allSpecies, systemFilter) {
        if (systemFilter == "ALL") allSpecies else allSpecies.filter { it.waterSystem == systemFilter }
    }
    val selectedSpecies = allSpecies.filter { it.id in pickedIds }
    val liters = litersText.toDoubleOrNull()?.coerceAtLeast(1.0)
    val report = remember(selectedSpecies, liters) {
        CompatibilityEngine.evaluateCombination(selectedSpecies, liters)
    }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                title = { Text("Canlı Uyumluluk Motoru") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
                    actionIconContentColor = MaterialTheme.colorScheme.onBackground
                ),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Geri")
                    }
                }
            )
        }
    ) { innerPad ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                val color = when (report.overall) {
                    CompatibilityStatus.SUITABLE -> StatusSafe
                    CompatibilityStatus.CONDITIONAL -> StatusCaution
                    CompatibilityStatus.INCOMPATIBLE -> StatusDanger
                }
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = color.copy(alpha = 0.14f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            "Sonuç: ${report.overall.labelTr}",
                            style = MaterialTheme.typography.headlineMedium,
                            color = color,
                            fontWeight = FontWeight.Bold
                        )
                        Text(report.summary, style = MaterialTheme.typography.bodySmall)
                        Spacer(Modifier.height(4.dp))
                        report.issues.forEach { issue ->
                            val iColor = when (issue.severity) {
                                CompatibilityStatus.SUITABLE -> StatusSafe
                                CompatibilityStatus.CONDITIONAL -> StatusCaution
                                CompatibilityStatus.INCOMPATIBLE -> StatusDanger
                            }
                            Text("• ${issue.title}: ${issue.detail}", style = MaterialTheme.typography.bodySmall, color = iColor)
                        }
                    }
                }
            }
            item {
                OutlinedTextField(
                    value = litersText,
                    onValueChange = { litersText = it },
                    label = { Text("Akvaryum Net Hacmi (L)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("ALL" to "Tümü", "FRESH" to "Tatlı", "SALT" to "Deniz", "BRACKISH" to "Acı", "COLD" to "Soğuk").forEach { (k, l) ->
                        FilterChip(selected = systemFilter == k, onClick = { systemFilter = k }, label = { Text(l) })
                    }
                }
            }
            item {
                Text("Karşılaştırılacak Canlıları Seç (${pickedIds.size} seçili)", style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(6.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    visibleSpecies.forEach { sp ->
                        val picked = sp.id in pickedIds
                        FilterChip(
                            selected = picked,
                            onClick = { if (picked) pickedIds.remove(sp.id) else pickedIds.add(sp.id) },
                            label = { Text(sp.nameTr) }
                        )
                    }
                }
            }
        }
    }
}
