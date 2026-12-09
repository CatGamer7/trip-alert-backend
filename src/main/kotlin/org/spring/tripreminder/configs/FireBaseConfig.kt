package com.tripalert.config

import com.google.auth.oauth2.GoogleCredentials
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import org.spring.tripreminder.exceptions.FireBaseConfigNotFound
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.io.ClassPathResource
import java.io.IOException

@Configuration
class FireBaseConfig(
    @param:Value("\${app.firebase-configuration-file}")
    private val firebaseConfigPath: String
) {

    @Bean
    @Throws(IOException::class)
    fun firebaseApp(): FirebaseApp {
        val resource = ClassPathResource(firebaseConfigPath)

        if (!resource.exists()) {
            throw FireBaseConfigNotFound("Firebase config file not found: $firebaseConfigPath")
        }

        return resource.inputStream.use { inputStream ->
            val options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(inputStream))
                .build()

            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options)
            } else {
                FirebaseApp.getInstance()
            }
        }
    }
}