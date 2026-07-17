package com.example.renrakudo.controller

import com.example.renrakudo.dto.reponse.ApiResponse
import com.example.renrakudo.dto.request.CreateTagRequest
import com.example.renrakudo.dto.request.UpdateTagRequest
import com.example.renrakudo.handler.TagHandler
import com.example.renrakudo.model.Tag
import com.example.renrakudo.repository.TagRepository
import jakarta.persistence.EntityManager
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
import java.time.LocalDateTime
import java.util.UUID

@RestController
@RequestMapping("/tags")
class TagController (
    private val tagHandler: TagHandler,
){
    @PostMapping
    fun add(@RequestBody request: CreateTagRequest): ResponseEntity<ApiResponse<Tag>> {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(
                ApiResponse(201, tagHandler.add(request))
            )
    }

    @GetMapping
    fun all(@RequestParam userId: UUID): ResponseEntity<ApiResponse<List<Tag>>> {
        return ResponseEntity.ok(ApiResponse(200, tagHandler.findAll(userId)))
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: UUID,
        @RequestBody request: UpdateTagRequest
    ): ResponseEntity<ApiResponse<Tag>> {
        return ResponseEntity.ok(ApiResponse(200, tagHandler.update(id, request)))
    }

    @DeleteMapping("/{id}")
    fun remove(@PathVariable id: UUID): ResponseEntity<ApiResponse<String>> {
        tagHandler.remove(id)
        return ResponseEntity.ok(ApiResponse(200, "Tag removed"))
    }
}