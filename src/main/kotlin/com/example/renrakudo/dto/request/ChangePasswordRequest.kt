package com.example.renrakudo.dto.request

import jakarta.validation.constraints.NotBlank
import java.util.UUID

data class ChangePasswordRequest(
    @field:NotBlank val userId: UUID,
    @field:NotBlank val currentPassword: String,
    @field:NotBlank val newPassword: String,
    @field:NotBlank val confirmPassword: String,
)
