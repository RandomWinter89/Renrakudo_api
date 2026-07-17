package com.example.renrakudo.dto

import java.util.UUID

data class RecipientDTO(
    val recipientId: UUID,
    val nickName: String?,   // ← nullable
    val firstName: String?,
    val lastName: String?,
    val email: String?,
    val phoneNumber: String?,
    val about: String?,
    val company: String?,    // ← nullable
    val position: String?,   // ← nullable
    val address: String?,    // ← nullable
    val country: String?,
    val state: String?,
    val city: String?
)
