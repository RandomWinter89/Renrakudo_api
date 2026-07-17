package com.example.renrakudo.dto.request

import com.example.renrakudo.model.enumerator.EntityType
import com.example.renrakudo.model.enumerator.LinkType
import java.util.UUID

data class CreateSocialLinkRequest(
    var type: EntityType,
    var id: UUID,
    var linkType: LinkType,
    var linkUrl: String,
)
