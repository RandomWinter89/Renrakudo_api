package com.example.renrakudo.controller

import com.example.renrakudo.dto.RecipientDTO
import com.example.renrakudo.dto.RecipientDetailDTO
import com.example.renrakudo.dto.RecipientListDTO
import com.example.renrakudo.dto.reponse.ApiResponse
import com.example.renrakudo.dto.reponse.PageResponse
import com.example.renrakudo.dto.request.CreateRecipientRequest
import com.example.renrakudo.dto.request.RecipientSummaryDTO
import com.example.renrakudo.dto.request.UpdateRecipientRequest
import com.example.renrakudo.handler.RecipientHandler
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/recipients")
class RecipientController(
    private val recipientHandler: RecipientHandler,
) {
    @GetMapping
    fun all(@RequestParam userId: UUID): ResponseEntity<ApiResponse<List<RecipientSummaryDTO>>> {
        return ResponseEntity.ok(ApiResponse(200, recipientHandler.findAll(userId)))
    }

    @GetMapping("/search")
    fun search(
        @RequestParam userId: UUID,
        @RequestParam(required = false) name: String?,
        @RequestParam(required = false) phoneNumber: String?,
        @RequestParam(required = false) email: String?,
        @RequestParam(required = false) company: String?,
        @RequestParam(required = false) position: String?,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int
    ): ResponseEntity<ApiResponse<PageResponse<RecipientListDTO>>> {
        val data = recipientHandler.search(
            userId, name, phoneNumber, email, company, position, page, size
        )

        return ResponseEntity.ok(ApiResponse(200, data))
    }

    @GetMapping("/{id}")
    fun find(@PathVariable id: UUID): ResponseEntity<ApiResponse<RecipientDTO>> {
        return ResponseEntity.ok(ApiResponse(200, recipientHandler.find(id)))
    }

    @PostMapping
    fun add(@RequestBody request: CreateRecipientRequest): ResponseEntity<ApiResponse<Boolean>> {
        recipientHandler.createRecipient(request)
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse(201, true))
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: UUID,
        @RequestBody request: UpdateRecipientRequest
    ): ResponseEntity<ApiResponse<RecipientDetailDTO>> {
        return ResponseEntity.ok(ApiResponse(200, recipientHandler.update(id, request)))
    }

    @DeleteMapping("/{id}")
    fun remove(@PathVariable id: UUID): ResponseEntity<ApiResponse<String>> {
        recipientHandler.remove(id)
        return ResponseEntity.ok(ApiResponse(200, "Recipient removed"))
    }
}