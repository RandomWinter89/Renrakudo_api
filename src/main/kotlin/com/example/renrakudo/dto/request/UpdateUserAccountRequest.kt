package com.example.renrakudo.dto.request

import jakarta.validation.constraints.Email
import java.time.LocalDateTime
import java.util.UUID

data class UpdateUserAccountRequest(
    val userId: UUID,
    val username : String,
    val firstname: String?,
    val lastname: String?,
    val phone: String,
    @field:Email val email: String,
    val company: String? = null,
    val position: String? = null,
    val birthDate: LocalDateTime? = null,
)
