package com.example.renrakudo.handler

import com.example.renrakudo.dto.request.UploadAvatarRequest
import com.example.renrakudo.exception.AppException
import com.example.renrakudo.model.Avatar
import com.example.renrakudo.model.enumerator.ErrorType
import com.example.renrakudo.repository.AvatarRepository
import com.example.renrakudo.repository.UserAccountRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.util.UUID

@Service
class AvatarHandler(
    private val imageHandler: ImageHandler,
    private val userAccountRepository: UserAccountRepository,
    private val avatarRepository: AvatarRepository,
) {
    fun find(id: UUID): Avatar {
        return avatarRepository
            .findFirstByAvatarId(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "Avatar not found")
            }
    }

    fun upload(request: UploadAvatarRequest): Avatar {
        val user = userAccountRepository.findFirstByUserId(request.user_id)
            ?: throw AppException(ErrorType.NOT_FOUND, "User ${request.user_id} not found")

        val url = imageHandler.uploadImage(request.fileContent)

        val avatar = Avatar(
            avatarId = UUID.randomUUID(),
            fileName = request.fileName,
            filePath = url,
            fileSize = request.fileSize,
            fileType = request.fileType,
            createdAt = LocalDateTime.now(),
            createdBy = user.username
        )

        return avatarRepository.save(avatar)
    }

    fun remove(id: UUID) {
        val avatar = avatarRepository
            .findFirstByAvatarId(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "Avatar not found")
            }

        imageHandler.removeImage(avatar.filePath)
        avatarRepository.delete(avatar)
    }
}