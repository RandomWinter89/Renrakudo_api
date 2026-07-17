package com.example.renrakudo.dto

import com.example.renrakudo.model.enumerator.LinkType
import java.time.LocalDateTime

data class SocialLinkDTO(
    var linkType: LinkType,
    var linkUrl: String,
    var createdAt: LocalDateTime,
    var updatedAt: LocalDateTime
)
