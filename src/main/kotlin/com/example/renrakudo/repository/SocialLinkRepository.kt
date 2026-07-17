package com.example.renrakudo.repository

import com.example.renrakudo.model.SocialLink
import com.example.renrakudo.model.enumerator.EntityType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.web.bind.annotation.PathVariable
import java.util.Optional
import java.util.UUID

interface SocialLinkRepository : JpaRepository<SocialLink, Long> {
    fun findFirstByLinkId(linkId: UUID): Optional<SocialLink>
    fun findAllByEntityId(entityId: UUID): MutableList<SocialLink>
}