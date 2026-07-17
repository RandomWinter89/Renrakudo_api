package com.example.renrakudo.model

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "entity_tags")
class EntityTag(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(name = "entity_id", nullable = false)
    val recipientId: UUID,

    @Column(name = "tag_id", nullable = false)
    val tagId: UUID,

    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime,
)