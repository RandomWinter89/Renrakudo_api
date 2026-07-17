package com.example.renrakudo.dto

import java.util.UUID

data class RecipientListDTO(
    val recipientId: UUID,
    val nickName: String?,   // ← nullable
    val company: String?,    // ← nullable
    val position: String?,   // ← nullable
    val address: String?,    // ← nullable
    val country: String?,
    val state: String?,
    val city: String?
)