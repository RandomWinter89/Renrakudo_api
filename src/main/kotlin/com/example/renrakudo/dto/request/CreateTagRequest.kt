package com.example.renrakudo.dto.request

import java.util.UUID

data class CreateTagRequest(
    var userId: UUID,
    var name: String,
    var color: String
)

