package com.example.renrakudo.dto.request

import com.example.renrakudo.model.enumerator.LinkType

data class UpdateSocialLinkRequest(
    var linkUrl: String,
    var linkType: LinkType,
)
