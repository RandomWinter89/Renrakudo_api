package com.example.renrakudo.model

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "recipients")
class Recipient(
    @Id
    @Column(name = "recipient_id", nullable = false)
    var recipientId: UUID,

    @Column(name = "user_id", nullable = false)
    var userId: UUID,

    @Column(name = "nick_name")
    var nickName: String? = null,

    @Column(name = "first_name")
    var firstName: String? = null,

    @Column(name = "last_name")
    var lastName: String? = null,

    @Column(name = "phone_number")
    var phoneNumber: String? = null,

    @Column(name = "email")
    var email: String? = null,

    @Column(name = "company")
    var company: String? = null,

    @Column(name = "position")
    var position: String? = null,

    @Column(name = "about")
    var about: String? = null,

    @Column(name = "address_id", insertable = false, updatable = false)  // ← add these
    var addressId: UUID?,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id")
    val address: Address? = null,

    @Column(name = "avatar_id")
    var avatarId: UUID? = null,

    @Column(name = "birth_date")
    var birthDate: LocalDateTime? = null,

    @Column(name = "created_at")
    var createdAt: LocalDateTime? = null,

    @Column(name = "updated_at")
    var updatedAt: LocalDateTime? = null,
)