package com.example.renrakudo.controller

import com.example.renrakudo.dto.reponse.ApiResponse
import com.example.renrakudo.dto.request.CreateEntityTagRequest
import com.example.renrakudo.handler.EntityTagHandler
import com.example.renrakudo.repository.EntityTagRepository
import com.example.renrakudo.model.EntityTag
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.LocalDateTime
import java.util.UUID

@RestController
@RequestMapping("/entity-tags")
class EntityTagController(
    private val entityTagHandler: EntityTagHandler,
    private val entityTagRepository: EntityTagRepository,
) {

    @GetMapping
    fun all(
        @RequestParam(required = false) recipientId: UUID?,
        @RequestParam(required = false) tagId: UUID?
    ): ResponseEntity<ApiResponse<List<EntityTag>>> {
        return ResponseEntity.ok(ApiResponse(200, entityTagHandler.findAll(recipientId, tagId)))
    }

    @PostMapping
    fun add(@RequestBody request: CreateEntityTagRequest): ResponseEntity<ApiResponse<EntityTag>> {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(
                ApiResponse(201, entityTagHandler.add(request))
            )
    }

    @DeleteMapping("/{id}")
    fun remove(@PathVariable id: Long): ResponseEntity<ApiResponse<String>> {
        entityTagHandler.remove(id)
        return ResponseEntity.ok(ApiResponse(200, "Entity tag removed"))
    }
}