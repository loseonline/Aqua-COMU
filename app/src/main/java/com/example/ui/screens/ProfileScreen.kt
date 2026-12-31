package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.local.BackupSummary
import com.example.data.local.ThemeMode
import com.example.data.local.UserPreferences
import com.example.ui.components.AuroraCard
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe
import com.example.workers.MaintenanceReminderWorker
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProfileScreen(
    prefs: UserPreferences,
    speciesCount: Int,
    tankCount: Int,
    calcRecordCount: Int,
    favoriteCount: Int,
    onSetTheme: (ThemeMode) -> Unit,
    onSetMetric: (Boolean) -> Unit,
    onSetElectricityRate: (Double) -> Unit,
    onSetReminders: (Boolean) -> Unit,
    onExportBackup: suspend () -> Result<Pair<String, BackupSummary>> = { Result.failure(UnsupportedOperationException()) },
    onImportBackup: suspend (String) -> Result<BackupSummary> = { Result.failure(UnsupportedOperationException()) }
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var rateText by remember(prefs.electricityRateTry) {
        mutableStateOf(String.format(Locale.US, "%.2f", prefs.electricityRateTry))
    }
    var permMessage by remember { mutableStateOf<String?>(null) }
    var backupMessage by remember { mutableStateOf<String?>(null) }
    var backupIsError by remember { mutableStateOf(false) }
    var isBackupBusy by remember { mutableStateOf(false) }
    var pendingTestNotif by remember { mutableStateOf(false) }

    val notifLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            if (pendingTestNotif) {
                pendingTestNotif = false
                MaintenanceReminderWorker.sendTestNotification(context)
                permMessage = "Test bildirimi gönderildi."
            } else {
                onSetReminders(true)
                MaintenanceReminderWorker.scheduleDaily(context)
                permMessage = "Günlük yemleme ve haftalık su değişimi hatırlatmaları etkinleştirildi."
            }
        } else {
            pendingTestNotif = false
            onSetReminders(false)
            permMessage = "Bildirim izni verilmedi; hatırlatıcı kapatıldı."
        }
    }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            isBackupBusy = true
            backupIsError = false
            val res = onExportBackup()
            res.onSuccess { (json, summary) ->
                val writeRes = withContext(Dispatchers.IO) {
                    runCatching {
                        context.contentResolver.openOutputStream(uri)?.use { out ->
                            out.write(json.toByteArray(Charsets.UTF_8))
                        } ?: error("Dosya açılamadı")
                    }
                }
                writeRes.onSuccess {
                    backupMessage = "Yedek kaydedildi: ${summary.tanks} tank, ${summary.stock} canlı, ${summary.logs} ölçüm, ${summary.tasks} görev, ${summary.favorites} favori, ${summary.calculations} hesaplama."
                }.onFailure { err ->
                    backupIsError = true
                    backupMessage = "Dosya yazılamadı: ${err.localizedMessage ?: "Bilinmeyen hata"}"
                }
            }.onFailure { err ->
                backupIsError = true
                backupMessage = "Yedek hazırlanamadı: ${err.localizedMessage ?: "Bilinmeyen hata"}"
            }
            isBackupBusy = false
        }
    }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            isBackupBusy = true
            backupIsError = false
            val readRes = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.openInputStream(uri)?.use { input ->
                        input.bufferedReader(Charsets.UTF_8).readText()
                    } ?: error("Dosya okunamadı")
                }
            }
            readRes.onSuccess { rawJson ->
                val importRes = onImportBackup(rawJson)
                importRes.onSuccess { summary ->
                    backupMessage = "İçe aktarma tamamlandı (mevcut verilerle birleştirildi): ${summary.tanks} tank, ${summary.stock} canlı, ${summary.logs} ölçüm, ${summary.tasks} görev eklendi."
                }.onFailure { err ->
                    backupIsError = true
                    backupMessage = "Geçersiz yedek dosyası: ${err.localizedMessage ?: "JSON okunamadı"}"
                }
            }.onFailure { err ->
                backupIsError = true
                backupMessage = "Dosya okunamadı: ${err.localizedMessage ?: "Bilinmeyen hata"}"
            }
            isBackupBusy = false
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 116.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                com.example.ui.components.LocalAsyncImage(
                    resId = com.example.R.drawable.ic_aquacomu_logo,
                    contentDescription = "AquaÇOMÜ Logo",
                    modifier = Modifier.height(52.dp).width(52.dp)
                )
                Column {
                    Text("AquaÇOMÜ", style = MaterialTheme.typography.headlineLarge)
                    Text(
                        "ÇOMÜ Öğrenci Projesi • ${prefs.selectedProvince} / ${prefs.selectedDistrict}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (prefs.lastQuizScore >= 0) {
                Spacer(Modifier.height(6.dp))
                Text(
                    "Son Zorunlu Test Skoru: ${prefs.lastQuizScore}/${prefs.lastQuizTotal} (${prefs.lastQuizRiskLabel})",
                    style = MaterialTheme.typography.labelMedium,
                    color = StatusSafe
                )
            }
        }

        // Theme Settings
        item {
            SettingsCard("Görünüm Teması") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = prefs.themeMode == ThemeMode.SYSTEM,
                        onClick = { onSetTheme(ThemeMode.SYSTEM) },
                        label = { Text("Sistem") },
                        modifier = Modifier.testTag("theme_system")
                    )
                    FilterChip(
                        selected = prefs.themeMode == ThemeMode.LIGHT,
                        onClick = { onSetTheme(ThemeMode.LIGHT) },
                        label = { Text("Açık") },
                        modifier = Modifier.testTag("theme_light")
                    )
                    FilterChip(
                        selected = prefs.themeMode == ThemeMode.DARK,
                        onClick = { onSetTheme(ThemeMode.DARK) },
                        label = { Text("Koyu") },
                        modifier = Modifier.testTag("theme_dark")
                    )
                }
            }
        }

        // Units & Electricity Rate
        item {
            SettingsCard("Birim & Maliyet Ayarları") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = prefs.useMetricLiters,
                        onClick = { onSetMetric(true) },
                        label = { Text("Litre / °C") }
                    )
                    FilterChip(
                        selected = !prefs.useMetricLiters,
                        onClick = { onSetMetric(false) },
                        label = { Text("Galon / °F") }
                    )
                }
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = rateText,
                        onValueChange = { rateText = it },
                        label = { Text("Elektrik Birim Fiyat (TL/kWh)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    Button(
                        onClick = {
                            rateText.replace(",", ".").toDoubleOrNull()?.let { onSetElectricityRate(it) }
                        }
                    ) { Text("Kaydet") }
                }
            }
        }

        // WorkManager Reminders
        item {
            SettingsCard("Akıllı Bakım Hatırlatmaları") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.NotificationsActive, contentDescription = null, tint = OceanBlue)
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text("Günlük Yem & Haftalık Su Değişimi", style = MaterialTheme.typography.titleSmall)
                            Text(
                                "Her gün aktif yemleme görevlerinizi kontrol eder; Çarşamba ve Pazar günleri su değişimi / test bildirimi gönderir.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Switch(
                        checked = prefs.remindersEnabled,
                        onCheckedChange = { enable ->
                            if (enable) {
                                val needsPerm = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                    ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                                if (needsPerm) {
                                    pendingTestNotif = false
                                    notifLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                } else {
                                    onSetReminders(true)
                                    MaintenanceReminderWorker.scheduleDaily(context)
                                    permMessage = "Günlük yemleme ve haftalık su değişimi hatırlatmaları etkinleştirildi."
                                }
                            } else {
                                onSetReminders(false)
                                MaintenanceReminderWorker.cancel(context)
                                permMessage = "Hatırlatmalar kapatıldı."
                            }
                        },
                        modifier = Modifier.testTag("reminders_switch")
                    )
                }
                Spacer(Modifier.height(10.dp))
                OutlinedButton(
                    onClick = {
                        val needsPerm = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                        if (needsPerm) {
                            pendingTestNotif = true
                            notifLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        } else {
                            MaintenanceReminderWorker.sendTestNotification(context)
                            permMessage = "Test bildirimi gönderildi."
                        }
                    },
                    modifier = Modifier.fillMaxWidth().testTag("test_notification_btn")
                ) {
                    Icon(Icons.Filled.NotificationsActive, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Test Bildirimi Gönder")
                }
                if (permMessage != null) {
                    Spacer(Modifier.height(6.dp))
                    Text(permMessage!!, style = MaterialTheme.typography.bodySmall, color = StatusSafe)
                }
            }
        }

        // Local JSON Backup & Restore (zero-permission SAF)
        item {
            SettingsCard("Yerel Yedekleme (JSON)") {
                Text(
                    "Akvaryumlarınızı, canlı listesini, su ölçümlerini, yemleme görevlerini, favorileri ve hesaplama geçmişini cihazınızda JSON dosyası olarak saklayın veya geri yükleyin.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        enabled = !isBackupBusy,
                        onClick = {
                            val stamp = SimpleDateFormat("yyyyMMdd_HHmm", Locale.US).format(Date())
                            exportLauncher.launch("aquacomu_yedek_$stamp.json")
                        },
                        modifier = Modifier.weight(1f).testTag("export_json_btn")
                    ) {
                        Icon(Icons.Filled.CloudUpload, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Dışa Aktar")
                    }
                    OutlinedButton(
                        enabled = !isBackupBusy,
                        onClick = {
                            importLauncher.launch(arrayOf("application/json", "text/*"))
                        },
                        modifier = Modifier.weight(1f).testTag("import_json_btn")
                    ) {
                        Icon(Icons.Filled.CloudDownload, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("İçe Aktar")
                    }
                }
                if (backupMessage != null) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        backupMessage!!,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (backupIsError) StatusDanger else StatusSafe
                    )
                }
            }
        }

        // Offline Database Architecture Summary
        item {
            SettingsCard("Yerel Veritabanı Durumu (Room + DataStore)") {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Storage, contentDescription = null, tint = StatusSafe)
                    Spacer(Modifier.width(8.dp))
                    Text("aquatank_local.db • Tamamen Çevrimdışı", style = MaterialTheme.typography.titleSmall, color = StatusSafe)
                }
                Spacer(Modifier.height(8.dp))
                DbStatRow("Canlı Ansiklopedisi Tür Sayısı", "$speciesCount tür (indekslenmiş arama)")
                DbStatRow("Kayıtlı Akvaryumlar", "$tankCount akvaryum")
                DbStatRow("Hesaplama Geçmişi", "$calcRecordCount kayıt")
                DbStatRow("Favori Canlılar", "$favoriteCount favori")
                DbStatRow("Tablo Mimarisi", "species, favorite_species, tanks, tank_stock, water_logs, feeding_tasks, calculator_records, disease_guide")
            }
        }

        // Scientific Sources
        item {
            SettingsCard("Bilimsel Kaynaklar & Güvenilirlik İlkesi") {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Verified, contentDescription = null, tint = OceanBlue)
                    Spacer(Modifier.width(8.dp))
                    Text("Referans Kaynak Listesi", style = MaterialTheme.typography.titleSmall)
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    "• FishBase (fishbase.se) — Taksonomi ve doğal habitat verileri\n" +
                        "• SeriouslyFish — Esaret altında bakım ve davranış rehberleri\n" +
                        "• AquaInfo — Bitki, omurgasız ve su kimyası kaynakları\n" +
                        "• Merck Veterinary Manual — Balık hastalıkları & ayırıcı belirtiler\n" +
                        "• OATA (Ornamental Aquatic Trade Association) — Refah standartları\n" +
                        "• ReefBase & Hakemli Deniz Yetiştiriciliği Yayınları",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    "Önemli Not: Doğal yaşam habitat ölçümleri doğrudan ev akvaryumu ideal değeri olarak kopyalanmaz; esaret verileri ayrı belirtilir ve eksik veriler uydurulmaz.",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
private fun SettingsCard(title: String, content: @Composable () -> Unit) {
    AuroraCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))
            content()
        }
    }
}

@Composable
private fun DbStatRow(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 3.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
        Text(value, style = MaterialTheme.typography.bodySmall)
    }
}
