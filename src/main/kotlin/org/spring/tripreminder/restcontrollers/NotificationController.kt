package org.spring.tripreminder.restcontrollers

import org.spring.tripreminder.serivices.FcmService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class NotificationController(
    private val fcmService: FcmService
) {

    @PostMapping("/api/test-notification")
    fun sendTestNotification(@RequestParam token: String): String {
        return fcmService.sendNotification(
            targetToken = token,
            title = "Тест",
            body = "Пуш уведомления работают корректно."
        )
    }
}