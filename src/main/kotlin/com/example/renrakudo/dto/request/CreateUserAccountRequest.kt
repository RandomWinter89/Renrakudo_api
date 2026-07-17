package com.example.renrakudo.dto.request

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import java.time.LocalDateTime

data class CreateUserAccountRequest(
    @field:NotBlank var username: String,
    @field:NotBlank var firstName: String,
    @field:NotBlank var lastName: String,
    @field:NotBlank var password: String,
    @field:NotBlank var phone: String,
    @field:Email var email: String,
    var birthDate: LocalDateTime? = null
)
