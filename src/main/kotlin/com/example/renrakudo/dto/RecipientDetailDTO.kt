package com.example.renrakudo.dto

import com.example.renrakudo.model.Recipient
import java.time.LocalDateTime
import java.util.UUID

data class RecipientDetailDTO(
    val recipientId: UUID,
    val nickName: String?,
    val firstName: String?,
    val lastName: String?,
    val phoneNumber: String?,
    val email: String?,
    val company: String?,
    val position: String?,
    val about: String?,
    val addressId: UUID?,
    val avatarId: UUID?,
    val birthDate: LocalDateTime?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
)

fun Recipient.toDetailDTO() = RecipientDetailDTO(
    recipientId = recipientId,
    nickName = nickName,
    firstName = firstName,
    lastName = lastName,
    phoneNumber = phoneNumber,
    email = email,
    company = company,
    position = position,
    about = about,
    addressId = addressId,
    avatarId = avatarId,
    birthDate = birthDate,
    createdAt = createdAt!!,
    updatedAt = updatedAt!!,
)