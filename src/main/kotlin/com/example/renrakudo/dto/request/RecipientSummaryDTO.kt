package com.example.renrakudo.dto.request

import com.example.renrakudo.model.Recipient
import java.util.UUID

data class RecipientSummaryDTO(
    val recipientId: UUID,
    val nickName: String?,
    val firstName: String?,
    val lastName: String?,
    val phoneNumber: String?,
    val position: String?,
    val company: String?,
    val email: String?,
    val avatarId: UUID?,
)

fun Recipient.toSummaryDTO() = RecipientSummaryDTO(
    recipientId = recipientId,
    nickName = nickName,
    firstName = firstName,
    lastName = lastName,
    phoneNumber = phoneNumber,
    position = position,
    company = company,
    email = email,
    avatarId = avatarId,
)