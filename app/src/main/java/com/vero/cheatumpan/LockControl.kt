package com.vero.cheatumpan

import android.app.admin.DevicePolicyManager
import android.content.Context

object LockControl {
    fun lockNow(ctx: Context) {
        val dpm = ctx.getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
        try { dpm.lockNow() } catch (_: Exception) {}
    }
}
