package com.example.renrakudo.config

import com.cloudinary.Cloudinary
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class CloudinaryConfig(
    @Value("\${cloudinary.cloud-name}") val cloudName: String,
    @Value("\${cloudinary.api-key}") val apiKey: String,
    @Value("\${cloudinary.api-secret}") val apiSecret: String
) {
    @Bean
    fun cloudinary(): Cloudinary = Cloudinary(mapOf(
        "cloud_name" to cloudName,
        "api_key" to apiKey,
        "api_secret" to apiSecret
    ))
}