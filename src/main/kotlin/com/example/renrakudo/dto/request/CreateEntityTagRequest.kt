package com.example.renrakudo.dto.request

import java.util.UUID

data class CreateEntityTagRequest(
    var recipientId: UUID,
    var tagId: UUID,
)
