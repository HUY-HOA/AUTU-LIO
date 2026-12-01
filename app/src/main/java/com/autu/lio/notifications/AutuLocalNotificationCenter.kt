package com.autu.lio.notifications

import android.content.Context

/** AUTU-LIO system event notifications are intentionally disabled. */
internal object AutuLocalNotificationCenter {
    fun show(context: Context, id: String, title: String, body: String): Boolean = false
}
