// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0
// Copyright (c) 2026 Aryalleh (https://github.com/Aryalleh)
// Required Notice: keep this header in all copies. Noncommercial use only; see LICENSE and NOTICE. [id: 16a4767f-1c33-4c6a-8ed2-4b2d810d1f93]
package com.accessctl.door

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/** Opens the kiosk screen when the phone boots (or after the app is updated). */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED && intent.action != Intent.ACTION_MY_PACKAGE_REPLACED) return
        val prefs = Prefs(context)
        if (!prefs.autoStart || !prefs.configured || !prefs.kioskEnabled) return
        // Android 10+ only lets this start an activity if the app is device owner or the default
        // Home app; as Home the kiosk opens at boot anyway, so this is a best-effort extra.
        try {
            context.startActivity(Intent(context, KioskActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        } catch (_: Exception) {
        }
    }
}
