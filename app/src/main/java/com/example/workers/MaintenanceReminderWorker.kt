package com.example.workers

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.example.R
import com.example.data.local.AquaTankDatabase
import java.util.Calendar
import java.util.concurrent.TimeUnit

class MaintenanceReminderWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val db = AquaTankDatabase.getInstance(applicationContext)
        val tanks = db.tankDao().getAllTanksSnapshot()
        val activeTasks = db.tankDao().getAllTasksSnapshot().count { it.isEnabled }
        val isSundayOrWednesday = Calendar.getInstance().get(Calendar.DAY_OF_WEEK) in listOf(
            Calendar.SUNDAY, Calendar.WEDNESDAY
        )

        val message = when {
            tanks.isEmpty() ->
                "İlk akvaryumunuzu kurmaya hazır mısınız? Kurulum sihirbazıyla planlayın."
            isSundayOrWednesday ->
                "${tanks.size} akvaryum • $activeTasks aktif yemleme görevi. Haftalık su testi (NH3/NO2/NO3) ve %20–30 su değişimini kontrol edin!"
            activeTasks > 0 ->
                "${tanks.size} akvaryumunuzda bugün $activeTasks aktif yemleme/bakım görevi var."
            else ->
                "${tanks.size} akvaryumunuzun sıcaklığını ve filtre akışını kontrol etmeyi unutmayın."
        }

        postNotification(
            applicationContext,
            title = if (isSundayOrWednesday) "AquaÇOMÜ Su Değişimi & Test Günü" else "AquaÇOMÜ Günlük Bakım & Yem",
            body = message,
            notifId = NOTIF_ID
        )
        return Result.success()
    }

    companion object {
        private const val CHANNEL_ID = "aquatank_maintenance"
        private const val WORK_NAME = "aquatank_daily_reminder"
        private const val WEEKLY_LEGACY_WORK_NAME = "aquatank_weekly_reminder"
        private const val NOTIF_ID = 1007
        private const val TEST_NOTIF_ID = 1008

        private fun ensureChannel(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val channel = NotificationChannel(
                    CHANNEL_ID,
                    "Akvaryum Bakım Hatırlatmaları",
                    NotificationManager.IMPORTANCE_DEFAULT
                ).apply {
                    description = "Günlük yemleme, haftalık su değişimi ve su testi hatırlatmaları"
                }
                val mgr = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                mgr.createNotificationChannel(channel)
            }
        }

        private fun postNotification(context: Context, title: String, body: String, notifId: Int) {
            ensureChannel(context)
            val hasPerm = Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
            if (!hasPerm) return

            val notification = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_launcher_monochrome)
                .setContentTitle(title)
                .setContentText(body)
                .setStyle(NotificationCompat.BigTextStyle().bigText(body))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .build()

            NotificationManagerCompat.from(context).notify(notifId, notification)
        }

        fun sendTestNotification(context: Context) {
            postNotification(
                context,
                title = "AquaÇOMÜ Hatırlatıcı Aktif",
                body = "Yemleme görevleriniz ve haftalık su değişimi hatırlatmalarınız yerel bildirim olarak gönderilecek.",
                notifId = TEST_NOTIF_ID
            )
        }

        fun scheduleDaily(context: Context) {
            val req = PeriodicWorkRequestBuilder<MaintenanceReminderWorker>(1, TimeUnit.DAYS)
                .build()
            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                WORK_NAME,
                ExistingPeriodicWorkPolicy.UPDATE,
                req
            )
        }

        fun scheduleWeekly(context: Context) = scheduleDaily(context)

        fun cancel(context: Context) {
            val wm = WorkManager.getInstance(context)
            wm.cancelUniqueWork(WORK_NAME)
            wm.cancelUniqueWork(WEEKLY_LEGACY_WORK_NAME)
        }
    }
}
