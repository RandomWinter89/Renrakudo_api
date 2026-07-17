package com.example.renrakudo.model

import com.example.renrakudo.model.enumerator.EntityType
import com.example.renrakudo.model.enumerator.LinkType
import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "social_link")
class SocialLink(
    @Id
    @Column(name = "link_id", nullable = false)
    var linkId: UUID,

    @Column(name = "entity_type")
    var entityType: EntityType,

    @Column(name = "entity_id")
    var entityId: UUID,

    @Column(name = "link_type")
    var linkType: LinkType,

    @Column(name = "link_url")
    var linkUrl: String? = null,

    @Column(name = "created_at")
    var createdAt: LocalDateTime? = null,

    @Column(name = "updated_at")
    var updatedAt: LocalDateTime? = null,
)