package com.example.renrakudo.dto.request

import java.time.LocalDateTime
import java.util.UUID

data class UpdateRecipientRequest(
    var id: UUID,
    var nickName: String,
    var firstName: String,
    var lastName: String,
    var phone: String,
    var email: String,
    var company: String,
    var position: String,
    var about: String,
    var birthDate: LocalDateTime,
)
