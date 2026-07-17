package com.example.renrakudo.controller

import com.example.renrakudo.dto.reponse.ApiResponse
import com.example.renrakudo.dto.request.CreateSocialLinkRequest
import com.example.renrakudo.dto.request.UpdateSocialLinkRequest
import com.example.renrakudo.handler.SocialLinkHandler
import com.example.renrakudo.model.SocialLink
import org.springframework.http.*
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController (value = "/social_links")
class SocialLinkController (
    private val socialLinkHandler: SocialLinkHandler,
){
    @PostMapping
    fun add(request: CreateSocialLinkRequest): ResponseEntity<ApiResponse<SocialLink>> {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse(201, socialLinkHandler.add(request)))
    }

    @GetMapping
    fun all(@RequestParam entityId: UUID): ResponseEntity<ApiResponse<List<SocialLink>>> {
        return ResponseEntity.ok(ApiResponse(200, socialLinkHandler.findAll(entityId)))
    }

    @GetMapping("/{id}")
    fun find(@PathVariable id: UUID): ResponseEntity<ApiResponse<SocialLink>> {
        return ResponseEntity.ok(ApiResponse(200, socialLinkHandler.find(id)))
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: UUID,
        @RequestBody request: UpdateSocialLinkRequest
    ): ResponseEntity<ApiResponse<SocialLink>> {
        return ResponseEntity.ok(ApiResponse(200, socialLinkHandler.update(id, request)))
    }

    @DeleteMapping("/{id}")
    fun remove(@PathVariable id: UUID): ResponseEntity<ApiResponse<String>> {
        socialLinkHandler.remove(id)
        return ResponseEntity.ok(ApiResponse(200, "Social link removed"))
    }
}