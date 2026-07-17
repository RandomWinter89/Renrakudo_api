package com.example.renrakudo.dto

import java.time.LocalDateTime

data class AvatarDTO(
    var fileName: String,
    var filePath: String,
    var fileSize: Long,
    var fileType: String,
    var createdAt: LocalDateTime,
)
