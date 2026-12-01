package com.autu.lio.notifications

import android.content.Context
import androidx.work.WorkManager

/**
 * System notification delivery is disabled. Calling schedule is kept as a
 * compatibility path but only cancels any old periodic or pending sync jobs.
 */
internal object AutuNotificationSyncScheduler {
    private const val ONE_TIME_WORK = "autu_lio_cloud_notification_sync_once"
    private const val PERIODIC_WORK = "autu_lio_cloud_notification_sync_periodic"

    fun schedule(context: Context) {
        cancel(context)
    }

    fun cancel(context: Context) {
        val manager = WorkManager.getInstance(context.applicationContext)
        manager.cancelUniqueWork(ONE_TIME_WORK)
        manager.cancelUniqueWork(PERIODIC_WORK)
    }
}
