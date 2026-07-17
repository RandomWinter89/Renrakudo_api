package com.example.renrakudo.dto.reponse

import java.time.Instant

data class ApiResponse<T>(
    val status: Int,
    val data: T,
    val timestamp: Instant = Instant.now()
)
