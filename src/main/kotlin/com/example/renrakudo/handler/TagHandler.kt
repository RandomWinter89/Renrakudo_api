package com.example.renrakudo.handler

import com.example.renrakudo.dto.request.CreateTagRequest
import com.example.renrakudo.dto.request.UpdateTagRequest
import com.example.renrakudo.exception.AppException
import com.example.renrakudo.model.Tag
import com.example.renrakudo.model.enumerator.ErrorType
import com.example.renrakudo.repository.TagRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.util.UUID

@Service
class TagHandler(
    private val tagRepository: TagRepository,
) {
    fun add(request: CreateTagRequest): Tag {
        val tag = Tag(
            id = UUID.randomUUID(),
            userId = request.userId,
            name = request.name,
            color = request.color,
            createdAt = LocalDateTime.now()
        )
        return tagRepository.save(tag)
    }

    fun findAll(userId: UUID): List<Tag> {
        val tags = tagRepository.findAllByUserId(userId)

        if (tags.isEmpty()) {
            throw AppException(ErrorType.NOT_FOUND, "No tags found")
        }

        return tags
    }

    fun update(id: UUID, request: UpdateTagRequest): Tag {
        val tag = tagRepository
            .getById(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "Tag not found")
            }

        tag.name = request.name
        tag.color = request.color

        return tagRepository.save(tag)
    }

    fun remove(id: UUID) {
        val tag = tagRepository
            .getById(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "Tag not found")
            }

        tagRepository.delete(tag)
    }
}