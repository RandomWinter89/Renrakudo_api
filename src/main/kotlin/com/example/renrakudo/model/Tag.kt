package com.example.renrakudo.model

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "tags")
class Tag(
    @Id
    @Column(name = "tag_id", nullable = false)
    var id: UUID,

    @Column(name = "user_id", nullable = false)
    var userId: UUID,
    
    @Column(name = "tag_name", nullable = false)
    var name: String,

    @Column(name = "tag_color", nullable = false)
    var color: String,

    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime,
)