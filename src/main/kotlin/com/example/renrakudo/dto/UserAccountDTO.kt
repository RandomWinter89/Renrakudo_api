package com.example.renrakudo.dto

import com.example.renrakudo.model.UserAccount
import java.time.LocalDateTime
import java.util.UUID

data class UserAccountDTO(
    val id: UUID,
    val username: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val email: String,
    val company: String?,
    val position: String?,
    val birthDate: LocalDateTime?,
    val address: AddressDTO?,
    val avatar: AvatarDTO?,
    val createdAt: LocalDateTime?,
    val updatedAt: LocalDateTime?,
) {
    companion object {
        fun fromEntity(entity: UserAccount): UserAccountDTO = UserAccountDTO(
            id = entity.userId,
            username = entity.username,
            firstName = entity.firstName,
            lastName = entity.lastName,
            phone = entity.phoneNumber,
            email = entity.email,
            company = entity.company,
            position = entity.position,
            birthDate = entity.birthDate,
            address = null,
            avatar = null,
            createdAt = entity.createdAt,
            updatedAt = entity.updatedAt
        )
    }
}
