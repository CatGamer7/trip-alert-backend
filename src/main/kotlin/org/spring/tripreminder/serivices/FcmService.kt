package org.spring.tripreminder.serivices

import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.Message
import com.google.firebase.messaging.Notification
import org.springframework.stereotype.Service

@Service
class FcmService {

    fun sendNotification(targetToken: String, title: String, body: String): String {
        val notification = Notification.builder()
            .setTitle(title)
            .setBody(body)
            .build()

        val message = Message.builder()
            .setToken(targetToken)
            .setNotification(notification)
            .putData("click_action", "FLUTTER_NOTIFICATION_CLICK")
            .build()

        return try {
            val response = FirebaseMessaging.getInstance().send(message)
            "Notification sent successfully: $response"
        } catch (e: Exception) {
            e.printStackTrace()
            "Error sending notification: ${e.message}"
        }
    }
}