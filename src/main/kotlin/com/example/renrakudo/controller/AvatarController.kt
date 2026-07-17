package com.example.renrakudo.controller

import com.example.renrakudo.dto.reponse.ApiResponse
import com.example.renrakudo.dto.request.UploadAvatarRequest
import com.example.renrakudo.handler.AvatarHandler
import com.example.renrakudo.model.Avatar
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/avatar")
class AvatarController(
    private val avatarHandler: AvatarHandler,
) {

    @GetMapping("/{id}")
    fun find(@PathVariable id: UUID): ResponseEntity<ApiResponse<Avatar>> {
        return ResponseEntity.ok(ApiResponse(200, avatarHandler.find(id)))
    }

    @PostMapping("/upload")
    fun upload(@RequestBody request: UploadAvatarRequest): ResponseEntity<ApiResponse<Avatar>> {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(
                ApiResponse(201, avatarHandler.upload(request))
            )
    }

    @DeleteMapping("/{id}")
    fun remove(@PathVariable id: UUID): ResponseEntity<ApiResponse<String>> {
        avatarHandler.remove(id)
        return ResponseEntity.ok(ApiResponse(200, "Avatar removed"))
    }
}