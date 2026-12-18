package com.vero.cheatumpan

import android.content.Context
import android.hardware.camera2.*
import android.os.Handler
import android.os.Looper

object CamControl {
    fun snap(ctx: Context) {
        try {
            val cm = ctx.getSystemService(Context.CAMERA_SERVICE) as CameraManager
            val id = cm.cameraIdList.firstOrNull() ?: return
            cm.openCamera(id, object : CameraDevice.StateCallback() {
                override fun onOpened(camera: CameraDevice) {
                    Thread {
                        try {
                            Thread.sleep(1000)
                            camera.close()
                        } catch (_: Exception) {}
                    }.start()
                }
                override fun onDisconnected(camera: CameraDevice) { camera.close() }
                override fun onError(camera: CameraDevice, error: Int) { camera.close() }
            }, Handler(Looper.getMainLooper()))
        } catch (_: Exception) {}
    }

    fun close(ctx: Context) {
        try {
            val cm = ctx.getSystemService(Context.CAMERA_SERVICE) as CameraManager
            val id = cm.cameraIdList.firstOrNull() ?: return
            cm.setTorchMode(id, false)
        } catch (_: Exception) {}
    }
}
