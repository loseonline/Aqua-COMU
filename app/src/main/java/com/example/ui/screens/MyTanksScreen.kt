package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.TankEntity
import com.example.domain.CompatibilityEngine
import com.example.ui.components.GradientBannerCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.WaterSystemBadge
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.PlantAccent
import com.example.ui.theme.Turquoise

@Composable
fun MyTanksScreen(
    tanks: List<TankEntity>,
    onStartWizard: () -> Unit,
    onOpenTank: (Long) -> Unit
) {
    val freshTanks = tanks.filter { it.systemType == "FRESH" || it.systemType == "COLD" || it.systemType == "BRACKISH" }
    val saltTanks = tanks.filter { it.systemType == "SALT" }

    Scaffold(
        containerColor = androidx.compose.ui.graphics.Color.Transparent,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onStartWizard,
                containerColor = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .padding(bottom = 88.dp)
                    .testTag("create_tank_fab")
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Yeni akvaryum kur")
            }
        }
    ) { innerPad ->
        if (tanks.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPad)
                    .padding(20.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                GradientBannerCard(
                    imageRes = R.drawable.img_wizard_setup,
                    title = "Henüz akvaryumunuz yok",
                    subtitle = "İlk akvaryumunuzu 8 adımlı akıllı sihirbazla kurun ve tüm su değerlerini çevrimdışı takip edin.",
                    badge = "BAŞLANGIÇ",
                    height = 220.dp
                )
                Spacer(Modifier.height(18.dp))
                Button(
                    onClick = onStartWizard,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.testTag("empty_start_wizard_btn")
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("İlk Akvaryumumu Kur")
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPad),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 116.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text("Akvaryumlarım", style = MaterialTheme.typography.headlineLarge)
                    Text(
                        "Tatlı su ve tuzlu su sistemleri ayrı parametre modülleriyle yönetilir.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (freshTanks.isNotEmpty()) {
                    item { SectionHeader("Tatlı Su / Acı Su / Soğuk Su", "pH, GH, KH, TDS, NH3, NO2, NO3") }
                    items(freshTanks, key = { "fresh_${it.id}" }) { tank ->
                        TankSummaryCard(tank, PlantAccent) { onOpenTank(tank.id) }
                    }
                }

                if (saltTanks.isNotEmpty()) {
                    item { SectionHeader("Deniz & Resif Modülü", "Tuzluluk, SG, dKH, Ca, Mg, PO4, RO/DI") }
                    items(saltTanks, key = { "salt_${it.id}" }) { tank ->
                        TankSummaryCard(tank, OceanBlue) { onOpenTank(tank.id) }
                    }
                }
            }
        }
    }
}

@Composable
private fun TankSummaryCard(
    tank: TankEntity,
    accent: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("tank_item_${tank.id}"),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 1.dp,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(accent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.WaterDrop, contentDescription = null, tint = accent)
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(tank.name, style = MaterialTheme.typography.titleMedium)
                Text(
                    "${tank.subCategory} • ${tank.netLiters.toInt()} L net (${tank.lengthCm.toInt()}×${tank.widthCm.toInt()}×${tank.heightCm.toInt()} cm)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    WaterSystemBadge(tank.systemType)
                    Text(
                        "Döngü: ${tank.cycleStage}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Turquoise
                    )
                }
            }
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Aç")
        }
    }
}
