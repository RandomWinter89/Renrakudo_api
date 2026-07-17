package com.example.renrakudo.dto.request

import jakarta.validation.constraints.NotBlank
import java.util.UUID

data class DeleteUserAccountRequest(
    @field:NotBlank val userId: UUID,
    @field:NotBlank val email: String,
    @field:NotBlank val password: String,
    val reason: String? = null,
)
