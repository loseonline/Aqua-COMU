package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.ShowChart
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.FeedingTaskEntity
import com.example.data.local.SpeciesEntity
import com.example.data.local.TankEntity
import com.example.data.local.WaterLogEntity
import com.example.ui.theme.CoralAccent
import com.example.ui.theme.FoamWhite
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.OceanBlue
import com.example.ui.theme.SoftIndigo
import com.example.ui.theme.StatusCaution
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSafe
import com.example.ui.theme.Turquoise
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

enum class AlertSeverity { DANGER, CAUTION, SAFE }

data class TankThresholdAlert(
    val title: String,
    val detail: String,
    val severity: AlertSeverity
)

fun evaluateTankAlerts(
    tank: TankEntity,
    stockSpecies: List<SpeciesEntity>,
    latestLog: WaterLogEntity?
): List<TankThresholdAlert> {
    if (latestLog == null) {
        return listOf(
            TankThresholdAlert(
                "Henüz su ölçümü yok",
                "Eşik uyarıları ve grafikler için ilk su testinizi kaydedin.",
                AlertSeverity.CAUTION
            )
        )
    }

    val alerts = mutableListOf<TankThresholdAlert>()

    latestLog.ammoniaPpm?.let { nh3 ->
        if (nh3 > 0.0) {
            alerts.add(
                TankThresholdAlert(
                    "Amonyak (NH3) Yüksek: $nh3 ppm",
                    "Canlılar için zehirlidir! Acil %30–50 klorsuz ve eş ısılı su değişimi yapın.",
                    AlertSeverity.DANGER
                )
            )
        }
    }
    latestLog.nitritePpm?.let { no2 ->
        if (no2 > 0.0) {
            alerts.add(
                TankThresholdAlert(
                    "Nitrit (NO2) Yüksek: $no2 ppm",
                    "Oksijen taşımasını engeller; yemlemeyi durdurun ve kısmi su değişimi yapın.",
                    AlertSeverity.DANGER
                )
            )
        }
    }
    latestLog.nitratePpm?.let { no3 ->
        val limit = if (tank.systemType == "SALT") 15.0 else 40.0
        if (no3 > limit) {
            alerts.add(
                TankThresholdAlert(
                    "Nitrat (NO3) Yüksek: $no3 ppm",
                    "Hedef ${limit.toInt()} ppm altı. Haftalık su değişimini ve dip çekimini öne alın.",
                    if (no3 > limit * 1.5) AlertSeverity.DANGER else AlertSeverity.CAUTION
                )
            )
        }
    }

    if (tank.systemType == "SALT") {
        latestLog.salinityPpt?.let { ppt ->
            if (ppt < 32.0 || ppt > 37.0) {
                alerts.add(
                    TankThresholdAlert(
                        "Tuzluluk Sınır Dışı: $ppt ppt",
                        "Deniz/resif için önerilen aralık 33–36 ppt (1.024–1.026 SG).",
                        AlertSeverity.DANGER
                    )
                )
            }
        }
    }

    if (stockSpecies.isNotEmpty()) {
        val minAllowedTemp = stockSpecies.maxOf { it.tempMinC }
        val maxAllowedTemp = stockSpecies.minOf { it.tempMaxC }
        latestLog.tempC?.let { t ->
            if (t < minAllowedTemp || t > maxAllowedTemp) {
                alerts.add(
                    TankThresholdAlert(
                        "Sıcaklık Tür Aralığı Dışı: $t°C",
                        "Akvaryumdaki türler için güvenli aralık ${"%.1f".format(Locale.US, minAllowedTemp)}–${"%.1f".format(Locale.US, maxAllowedTemp)}°C.",
                        AlertSeverity.CAUTION
                    )
                )
            }
        }
        val minAllowedPh = stockSpecies.maxOf { it.phMin }
        val maxAllowedPh = stockSpecies.minOf { it.phMax }
        latestLog.ph?.let { p ->
            if (p < minAllowedPh || p > maxAllowedPh) {
                alerts.add(
                    TankThresholdAlert(
                        "pH Tür Aralığı Dışı: $p",
                        "Seçili türler için güvenli pH aralığı ${"%.1f".format(Locale.US, minAllowedPh)}–${"%.1f".format(Locale.US, maxAllowedPh)}.",
                        AlertSeverity.CAUTION
                    )
                )
            }
        }
    } else {
        latestLog.tempC?.let { t ->
            val maxSafe = if (tank.systemType == "COLD") 24.0 else 29.0
            val minSafe = if (tank.systemType == "COLD") 16.0 else 22.0
            if (t < minSafe || t > maxSafe) {
                alerts.add(
                    TankThresholdAlert(
                        "Sıcaklık Uyarısı: $t°C",
                        "Önerilen genel aralık ${minSafe.toInt()}–${maxSafe.toInt()}°C.",
                        AlertSeverity.CAUTION
                    )
                )
            }
        }
    }

    if (alerts.isEmpty()) {
        alerts.add(
            TankThresholdAlert(
                "Tüm Ölçümler Güvenli",
                "Son su testi seçili tür ve sistem eşiklerinin içinde görünüyor.",
                AlertSeverity.SAFE
            )
        )
    }
    return alerts
}

@Composable
fun TankAlertsCard(alerts: List<TankThresholdAlert>, modifier: Modifier = Modifier) {
    val hasDanger = alerts.any { it.severity == AlertSeverity.DANGER }
    val hasCaution = alerts.any { it.severity == AlertSeverity.CAUTION }
    val accent = when {
        hasDanger -> StatusDanger
        hasCaution -> StatusCaution
        else -> StatusSafe
    }
    val icon = when {
        hasDanger -> Icons.Rounded.ErrorOutline
        hasCaution -> Icons.Rounded.WarningAmber
        else -> Icons.Rounded.CheckCircle
    }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = accent.copy(alpha = 0.14f),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, accent.copy(alpha = 0.42f), RoundedCornerShape(20.dp))
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(22.dp))
                Text(
                    when {
                        hasDanger -> "Acil Eşik Uyarısı (${alerts.count { it.severity == AlertSeverity.DANGER }})"
                        hasCaution -> "Dikkat Edilecek Değerler"
                        else -> "Su Kalitesi Sağlıklı"
                    },
                    style = MaterialTheme.typography.titleSmall,
                    color = accent,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            alerts.forEach { a ->
                Column(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                    Text(a.title, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    Text(a.detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

private data class ChartSeries(
    val label: String,
    val unit: String,
    val color: Color,
    val safeMin: Double?,
    val safeMax: Double?,
    val points: List<Pair<Long, Double>>
)

@Composable
fun WaterTrendChartsCard(
    tank: TankEntity,
    stockSpecies: List<SpeciesEntity>,
    logs: List<WaterLogEntity>,
    modifier: Modifier = Modifier
) {
    val isDark = LocalIsDarkTheme.current
    var selectedTab by remember { mutableIntStateOf(0) }
    val chronological = remember(logs) { logs.sortedBy { it.recordedAt }.takeLast(14) }

    val seriesList = remember(chronological, stockSpecies, tank.systemType) {
        val tMin = stockSpecies.maxOfOrNull { it.tempMinC } ?: if (tank.systemType == "COLD") 18.0 else 23.0
        val tMax = stockSpecies.minOfOrNull { it.tempMaxC } ?: if (tank.systemType == "COLD") 24.0 else 28.0
        val pMin = stockSpecies.maxOfOrNull { it.phMin } ?: if (tank.systemType == "SALT") 8.0 else 6.5
        val pMax = stockSpecies.minOfOrNull { it.phMax } ?: if (tank.systemType == "SALT") 8.4 else 7.6
        val nMax = if (tank.systemType == "SALT") 15.0 else 40.0

        listOf(
            ChartSeries(
                "Sıcaklık", "°C", CoralAccent, tMin, tMax,
                chronological.mapNotNull { l -> l.tempC?.let { l.recordedAt to it } }
            ),
            ChartSeries(
                "pH", "", Turquoise, pMin, pMax,
                chronological.mapNotNull { l -> l.ph?.let { l.recordedAt to it } }
            ),
            ChartSeries(
                "NO3", "ppm", SoftIndigo, 0.0, nMax,
                chronological.mapNotNull { l -> l.nitratePpm?.let { l.recordedAt to it } }
            )
        )
    }

    val active = seriesList[selectedTab]
    val dateFmt = remember { SimpleDateFormat("dd/MM", Locale.getDefault()) }

    AuroraCard(modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Rounded.ShowChart, contentDescription = null, tint = active.color)
                Text("Su Değişim Grafikleri", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                seriesList.forEachIndexed { idx, s ->
                    val sel = selectedTab == idx
                    FilterChip(
                        selected = sel,
                        onClick = { selectedTab = idx },
                        label = { Text(s.label, fontWeight = if (sel) FontWeight.Bold else FontWeight.Medium) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = s.color.copy(alpha = if (isDark) 0.30f else 0.20f),
                            selectedLabelColor = if (isDark) FoamWhite else s.color
                        )
                    )
                }
            }

            if (active.points.size < 2) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.6f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (active.points.isEmpty()) "Bu parametre için henüz kayıt yok. 'Test Kaydet' ile başlayın."
                        else "Son ölçüm: ${active.points.last().second} ${active.unit}. Eğri grafiği için en az 2 ölçüm kaydedin.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            } else {
                val values = active.points.map { it.second }
                val rawMin = minOf(values.min(), active.safeMin ?: values.min())
                val rawMax = maxOf(values.max(), active.safeMax ?: values.max())
                val pad = ((rawMax - rawMin) * 0.16).coerceAtLeast(0.5)
                val yMin = rawMin - pad
                val yMax = rawMax + pad
                val ySpan = (yMax - yMin).coerceAtLeast(0.1)

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(
                        "Son: ${"%.1f".format(Locale.US, values.last())} ${active.unit}",
                        style = MaterialTheme.typography.titleSmall,
                        color = active.color,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        "Hedef: ${active.safeMin?.let { "%.1f".format(Locale.US, it) } ?: "0"}–${active.safeMax?.let { "%.1f".format(Locale.US, it) } ?: "-"} ${active.unit}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(146.dp)
                ) {
                    val w = size.width
                    val h = size.height
                    val left = 8.dp.toPx()
                    val right = w - 8.dp.toPx()
                    val top = 12.dp.toPx()
                    val bottom = h - 12.dp.toPx()
                    val chartW = (right - left).coerceAtLeast(1f)
                    val chartH = (bottom - top).coerceAtLeast(1f)

                    fun yFor(v: Double): Float = bottom - (((v - yMin) / ySpan).toFloat() * chartH)
                    fun xFor(i: Int): Float = left + (i.toFloat() / (active.points.size - 1).coerceAtLeast(1)) * chartW

                    // Safe threshold band
                    if (active.safeMin != null && active.safeMax != null) {
                        val bandTop = yFor(active.safeMax).coerceIn(top, bottom)
                        val bandBottom = yFor(active.safeMin).coerceIn(top, bottom)
                        drawRect(
                            color = StatusSafe.copy(alpha = if (isDark) 0.14f else 0.12f),
                            topLeft = Offset(left, bandTop),
                            size = androidx.compose.ui.geometry.Size(chartW, (bandBottom - bandTop).coerceAtLeast(2f))
                        )
                    }

                    // Horizontal guide lines
                    val dash = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                    listOf(0.25f, 0.5f, 0.75f).forEach { frac ->
                        val gy = top + chartH * frac
                        drawLine(
                            color = (if (isDark) FoamWhite else OceanBlue).copy(alpha = 0.12f),
                            start = Offset(left, gy),
                            end = Offset(right, gy),
                            strokeWidth = 1.dp.toPx(),
                            pathEffect = dash
                        )
                    }

                    // Smooth cubic Bezier path
                    val linePath = Path()
                    val fillPath = Path()
                    active.points.forEachIndexed { idx, (_, v) ->
                        val x = xFor(idx)
                        val y = yFor(v).coerceIn(top, bottom)
                        if (idx == 0) {
                            linePath.moveTo(x, y)
                            fillPath.moveTo(x, bottom)
                            fillPath.lineTo(x, y)
                        } else {
                            val prevX = xFor(idx - 1)
                            val prevY = yFor(active.points[idx - 1].second).coerceIn(top, bottom)
                            val ctrlX = (prevX + x) / 2f
                            linePath.cubicTo(ctrlX, prevY, ctrlX, y, x, y)
                            fillPath.cubicTo(ctrlX, prevY, ctrlX, y, x, y)
                        }
                    }
                    fillPath.lineTo(xFor(active.points.size - 1), bottom)
                    fillPath.close()

                    drawPath(
                        path = fillPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(active.color.copy(alpha = 0.34f), Color.Transparent),
                            startY = top,
                            endY = bottom
                        )
                    )
                    drawPath(
                        path = linePath,
                        color = active.color,
                        style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                    )

                    // Data point dots
                    active.points.forEachIndexed { idx, (_, v) ->
                        val pt = Offset(xFor(idx), yFor(v).coerceIn(top, bottom))
                        val isLast = idx == active.points.lastIndex
                        drawCircle(color = active.color, radius = if (isLast) 6.dp.toPx() else 3.8.dp.toPx(), center = pt)
                        drawCircle(color = FoamWhite, radius = if (isLast) 2.5.dp.toPx() else 1.5.dp.toPx(), center = pt)
                    }
                }

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(
                        dateFmt.format(Date(active.points.first().first)),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        "Min ${"%.1f".format(Locale.US, values.min())} • Maks ${"%.1f".format(Locale.US, values.max())}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        dateFmt.format(Date(active.points.last().first)),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun TankMaintenanceCalendarCard(
    tank: TankEntity,
    tasks: List<FeedingTaskEntity>,
    modifier: Modifier = Modifier
) {
    val isDark = LocalIsDarkTheme.current
    val enabledTasks = tasks.count { it.isEnabled }
    val dayNames = listOf("Paz", "Pzt", "Sal", "Çar", "Per", "Cum", "Cmt")
    val cal = remember { Calendar.getInstance() }
    val todayDow = cal.get(Calendar.DAY_OF_WEEK) // 1=Sun..7=Sat

    val days = remember(todayDow) {
        (0..6).map { offset ->
            val c = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, offset) }
            val dow = c.get(Calendar.DAY_OF_WEEK)
            val dom = c.get(Calendar.DAY_OF_MONTH)
            val isWaterChangeDay = dow == Calendar.SUNDAY || (tank.systemType == "SALT" && dow == Calendar.WEDNESDAY)
            Triple(dayNames[dow - 1], dom.toString(), isWaterChangeDay)
        }
    }

    AuroraCard(modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Rounded.CalendarMonth, contentDescription = null, tint = Turquoise)
                Column {
                    Text("7 Günlük Bakım Takvimi", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
                    Text(
                        "$enabledTasks aktif yemleme • Su değişimi: ${if (tank.systemType == "SALT") "Çar & Paz" else "Pazar"}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                days.forEachIndexed { idx, (label, dayNum, isWaterDay) ->
                    val isToday = idx == 0
                    val bg = when {
                        isToday -> OceanBlue.copy(alpha = if (isDark) 0.42f else 0.22f)
                        isWaterDay -> Turquoise.copy(alpha = if (isDark) 0.24f else 0.16f)
                        else -> MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.52f)
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(14.dp))
                            .background(bg)
                            .border(
                                width = if (isToday) 1.2.dp else 0.6.dp,
                                color = if (isToday) Turquoise else FoamWhite.copy(alpha = if (isDark) 0.14f else 0.35f),
                                shape = RoundedCornerShape(14.dp)
                            )
                            .padding(vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(dayNum, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.ExtraBold)
                        Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            if (enabledTasks > 0) {
                                Box(Modifier.size(6.dp).clip(CircleShape).background(StatusSafe))
                            }
                            if (isWaterDay) {
                                Box(Modifier.size(6.dp).clip(CircleShape).background(Turquoise))
                            }
                        }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(8.dp).clip(CircleShape).background(StatusSafe))
                    Spacer(Modifier.width(5.dp))
                    Text("Günlük yemleme", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(8.dp).clip(CircleShape).background(Turquoise))
                    Spacer(Modifier.width(5.dp))
                    Text("Su değişimi & test", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}
