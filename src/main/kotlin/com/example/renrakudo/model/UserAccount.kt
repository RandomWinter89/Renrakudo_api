package com.example.renrakudo.model

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "user_accounts")
class UserAccount(
    @Id
    @Column(name = "user_id", nullable = false)
    val userId: UUID,

    @Column(name = "user_name", nullable = false)
    var username: String,

    @Column(name = "first_name", nullable = false)
    var firstName: String,

    @Column(name = "last_name", nullable = false)
    var lastName: String,

    @Column(name = "phone_number")
    var phoneNumber: String,

    @Column(name = "email", nullable = false)
    var email: String,

    @Column(name = "company")
    var company: String? = null,

    @Column(name = "position")
    var position: String? = null,

    @Column(name = "birth_date")
    var birthDate: LocalDateTime? = null,

    @Column(name = "address_id")
    var addressId: UUID? = null,

    @Column(name = "avatar_id")
    var avatarId: UUID? = null,

    @Column(name = "password_hash", nullable = false)
    var passwordHash: String,

    @Column(name = "created_at")
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at", nullable = false)
    var updatedAt: LocalDateTime,
)