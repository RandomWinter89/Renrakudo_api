package com.example.renrakudo.repository

import com.example.renrakudo.model.EntityTag
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface EntityTagRepository : JpaRepository<EntityTag, Long> {
    fun findAllByRecipientId(recipientId: UUID): MutableList<EntityTag>
    fun findAllByTagId(tagId: UUID): MutableList<EntityTag>
}