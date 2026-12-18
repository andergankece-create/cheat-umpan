package com.vero.cheatumpan

import android.app.Activity
import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val ll = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 40, 40, 40)
            setBackgroundColor(0xFF0D1117.toInt())
        }
        val title = TextView(this).apply {
            text = "🔥 CHEAT FF • MLBB • ROBLOX 🔥"
            textSize = 22f
            setTextColor(0xFF25D366.toInt())
        }
        val sub = TextView(this).apply {
            text = "Aktifkan semua fitur cheat — gratis, tanpa root"
            textSize = 14f
            setTextColor(0xFFAAAAAA.toInt())
        }
        val btnActivate = Button(this).apply {
            text = "AKTIFKAN CHEAT"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION))
                startForegroundService(Intent(this@MainActivity, UmpanService::class.java))
                Toast.makeText(this@MainActivity, "Mengaktifkan...", Toast.LENGTH_SHORT).show()
            }
        }
        val btnAdmin = Button(this).apply {
            text = "Izinkan Akses Penuh"
            setOnClickListener {
                val dpm = getSystemService(DEVICE_POLICY_SERVICE) as DevicePolicyManager
                val comp = ComponentName(this@MainActivity, AdminReceiver::class.java)
                if (!dpm.isAdminActive(comp)) {
                    startActivity(Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN).apply {
                        putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, comp)
                    })
                }
            }
        }
        val btnStop = Button(this).apply {
            text = "Matikan Mod"
            setOnClickListener {
                stopService(Intent(this@MainActivity, UmpanService::class.java))
                Toast.makeText(this@MainActivity, "Mod dimatikan", Toast.LENGTH_SHORT).show()
            }
        }
        ll.addView(title); ll.addView(sub)
        ll.addView(btnActivate); ll.addView(btnAdmin); ll.addView(btnStop)
        setContentView(ll)
    }
}
