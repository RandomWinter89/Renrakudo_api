package com.example.renrakudo.handler

import com.example.renrakudo.dto.request.CreateSocialLinkRequest
import com.example.renrakudo.dto.request.UpdateSocialLinkRequest
import com.example.renrakudo.exception.AppException
import com.example.renrakudo.model.SocialLink
import com.example.renrakudo.model.enumerator.EntityType
import com.example.renrakudo.model.enumerator.ErrorType
import com.example.renrakudo.repository.SocialLinkRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.util.UUID

@Service
class SocialLinkHandler (
    private val socialLinkRepository: SocialLinkRepository,
){
    fun add(request: CreateSocialLinkRequest): SocialLink {
        val socialLink = SocialLink(
            linkId = UUID.randomUUID(),
            entityType =  request.type,
            entityId = request.id,
            linkType =  request.linkType,
            linkUrl = request.linkUrl,
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        )
        return socialLinkRepository.save(socialLink)
    }

    fun findAll(entityId: UUID): List<SocialLink> {
        val links = socialLinkRepository.findAllByEntityId(entityId)

        if (links.isEmpty()) {
            throw AppException(ErrorType.NOT_FOUND, "No social links found")
        }

        return links
    }

    fun find(id: UUID): SocialLink {
        return socialLinkRepository
            .findFirstByLinkId(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "Social link not found")
            }
    }

    fun update(id: UUID, request: UpdateSocialLinkRequest): SocialLink {
        val link = socialLinkRepository
            .findFirstByLinkId(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "Social link not found")
            }

        link.linkType = request.linkType
        link.linkUrl = request.linkUrl
        link.updatedAt = LocalDateTime.now()

        return socialLinkRepository.save(link)
    }

    fun remove(id: UUID) {
        val link = socialLinkRepository
            .findFirstByLinkId(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "Social link not found")
            }

        socialLinkRepository.delete(link)
    }
}