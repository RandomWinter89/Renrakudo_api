package com.example.renrakudo.handler

import com.example.renrakudo.dto.request.CreateEntityTagRequest
import com.example.renrakudo.exception.AppException
import com.example.renrakudo.model.EntityTag
import com.example.renrakudo.model.enumerator.ErrorType
import com.example.renrakudo.repository.EntityTagRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.util.UUID

@Service
class EntityTagHandler (
    private val entityTagRepository: EntityTagRepository,
){
    fun findAll(recipientId: UUID?, tagId: UUID?): List<EntityTag> {
        val result = when {
            recipientId != null -> entityTagRepository.findAllByRecipientId(recipientId)
            tagId != null -> entityTagRepository.findAllByTagId(tagId)
            else -> throw AppException(ErrorType.BAD_REQUEST, "recipientId or tagId is required")
        }

        if (result.isEmpty()) {
            throw AppException(ErrorType.NOT_FOUND, "No entity tags found")
        }

        return result
    }

    fun add(request: CreateEntityTagRequest): EntityTag {
        val entityTag = EntityTag(
            recipientId = request.recipientId,
            tagId = request.tagId,
            createdAt = LocalDateTime.now()
        )
        return entityTagRepository.save(entityTag)
    }

    fun remove(id: Long) {
        val entityTag = entityTagRepository
            .findById(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "Entity tag not found")
            }

        entityTagRepository.delete(entityTag)
    }
}