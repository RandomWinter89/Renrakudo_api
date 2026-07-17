package com.example.renrakudo.model

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "avatar")
class Avatar(
    @Id
    @Column(name = "avatar_id", nullable = false)
    var avatarId: UUID,

    @Column(name = "file_name", nullable = false)
    var fileName: String,

    @Column(name = "file_path", nullable = false)
    var filePath: String,

    @Column(name = "file_size", nullable = false)
    var fileSize: Int,

    @Column(name = "file_type", nullable = false)
    var fileType: String,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime,

    @Column(name = "created_by", nullable = false)
    var createdBy: String?
)