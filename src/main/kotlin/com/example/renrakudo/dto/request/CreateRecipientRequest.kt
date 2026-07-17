package com.example.renrakudo.dto.request

import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

data class CreateRecipientRequest(
    var userId: UUID,
    var nickName: String,
    var firstName: String,
    var lastName: String,
    var phone: String,
    var email: String,
    var company: String,
    var position: String,
    var about: String,
    var birthDate: LocalDate,
    var addressLineOne: String,
    var addressLineTwo: String?,
    var addressLineThree: String?,
    var country: Int,
    var state: Int,
    var city: Int,
    var postcode: String
)
