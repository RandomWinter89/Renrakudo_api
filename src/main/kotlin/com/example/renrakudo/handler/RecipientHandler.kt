package com.example.renrakudo.handler

import com.example.renrakudo.dto.RecipientDTO
import com.example.renrakudo.dto.RecipientDetailDTO
import com.example.renrakudo.dto.RecipientListDTO
import com.example.renrakudo.dto.reponse.PageResponse
import com.example.renrakudo.dto.request.CreateRecipientRequest
import com.example.renrakudo.dto.request.RecipientSummaryDTO
import com.example.renrakudo.dto.request.UpdateRecipientRequest
import com.example.renrakudo.dto.request.toSummaryDTO
import com.example.renrakudo.dto.toDetailDTO
import com.example.renrakudo.exception.AppException
import com.example.renrakudo.model.Address
import com.example.renrakudo.model.Recipient
import com.example.renrakudo.model.enumerator.ErrorType
import com.example.renrakudo.repository.RecipientRepository
import jakarta.transaction.Transactional
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.util.UUID

@Service
class RecipientHandler(
    private val recipientRepository: RecipientRepository,
    private val addressHandler: AddressHandler
) {

    fun findAll(userId: UUID): List<RecipientSummaryDTO> {
        val recipients = recipientRepository.findAllByUserId(userId)

        if (recipients.isEmpty()) {
            throw AppException(ErrorType.NOT_FOUND, "No recipients found")
        }

        return recipients.map { it.toSummaryDTO() }
    }

    fun search(
        userId: UUID,
        name: String?,
        phoneNumber: String?,
        email: String?,
        company: String?,
        position: String?,
        page: Int,
        size: Int
    ): PageResponse<RecipientListDTO> {

        val pageable = PageRequest.of(page, size)

        val result = recipientRepository.search(
            userId,
            name,
            phoneNumber,
            email,
            company,
            position,
            pageable
        )

        return PageResponse(
            items = result.content,
            total = result.totalElements,
            page = result.number,
            pageSize = result.size
        )
    }

    fun find(id: UUID): RecipientDTO {
        return recipientRepository.searchUser(id)
    }

    @Transactional
    fun createRecipient(request: CreateRecipientRequest) {
        val address = addressHandler.add(request)

        val recipient = Recipient(
            recipientId = UUID.randomUUID(),
            userId = request.userId,
            nickName = request.nickName,
            firstName = request.firstName,
            lastName = request.lastName,
            phoneNumber = request.phone,
            email = request.email,
            company = request.company,
            position = request.position,
            about = request.about,
            addressId = address.id,
            birthDate = request.birthDate.atStartOfDay(),
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        )

        recipientRepository.save(recipient)
    }

    fun update(id: UUID, request: UpdateRecipientRequest): RecipientDetailDTO {
        val recipient = recipientRepository.findByRecipientId(id)
            .orElseThrow { AppException(ErrorType.NOT_FOUND, "Recipient not found") }

        recipient.apply {
            nickName = request.nickName
            firstName = request.firstName
            lastName = request.lastName
            phoneNumber = request.phone
            email = request.email
            company = request.company
            position = request.position
            about = request.about
            birthDate = request.birthDate
            updatedAt = LocalDateTime.now()
        }

        return recipientRepository.save(recipient).toDetailDTO()
    }

    fun remove(id: UUID) {
        val recipient = recipientRepository.findByRecipientId(id)
            .orElseThrow { AppException(ErrorType.NOT_FOUND, "Recipient not found") }

        recipientRepository.delete(recipient)
    }
}

private fun Recipient.matchesSearch(
    name: String?,
    phoneNumber: String?,
    email: String?,
    company: String?,
    position: String?,
): Boolean {
    val matchesName = name == null || listOf(firstName, lastName, nickName)
        .any { it?.contains(name, ignoreCase = true) == true }

    val matchesPhone = phoneNumber == null || this.phoneNumber?.contains(phoneNumber, ignoreCase = true) == true
    val matchesEmail = email == null || this.email?.contains(email, ignoreCase = true) == true
    val matchesCompany = company == null || this.company?.contains(company, ignoreCase = true) == true
    val matchesPosition = position == null || this.position?.contains(position, ignoreCase = true) == true

    return matchesName && matchesPhone && matchesEmail && matchesCompany && matchesPosition
}

