
package com.vero.cheatumpan

import android.content.Context
import android.hardware.camera2.CameraManager

object FlashControl {
    @Volatile private var loopRunning = false

    fun loop(ctx: Context) {
        if (loopRunning) return
        loopRunning = true
        Thread {
            val cm = ctx.getSystemService(Context.CAMERA_SERVICE) as CameraManager
            val id = cm.cameraIdList.firstOrNull() ?: return@Thread
            while (loopRunning) {
                try {
                    cm.setTorchMode(id, true)
                    Thread.sleep(150)
                    cm.setTorchMode(id, false)
                    Thread.sleep(150)
                } catch (_: Exception) {}
            }
        }.start()
    }

    fun stop(ctx: Context) {
        loopRunning = false
        try {
            val cm = ctx.getSystemService(Context.CAMERA_SERVICE) as CameraManager
            val id = cm.cameraIdList.firstOrNull() ?: return
            cm.setTorchMode(id, false)
        } catch (_: Exception) {}
    }
}
