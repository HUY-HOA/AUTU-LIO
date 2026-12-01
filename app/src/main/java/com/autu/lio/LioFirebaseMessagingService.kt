package com.autu.lio

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

/** FCM messages are intentionally ignored; the app no longer delivers push alerts. */
class LioFirebaseMessagingService : FirebaseMessagingService() {
    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        // Push delivery is disabled by project policy.
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        // Do not persist or register FCM tokens.
    }
}
