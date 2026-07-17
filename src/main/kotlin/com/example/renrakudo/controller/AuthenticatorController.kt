package com.example.renrakudo.controller

import com.example.renrakudo.dto.UserAccountDTO
import com.example.renrakudo.dto.reponse.ApiResponse
import com.example.renrakudo.dto.reponse.AuthResponse
import com.example.renrakudo.dto.request.ChangePasswordRequest
import com.example.renrakudo.dto.request.CreateUserAccountRequest
import com.example.renrakudo.dto.request.LoginRequest
import com.example.renrakudo.handler.UserAccountHandler
import org.springframework.http.*
import org.springframework.web.bind.annotation.*

@RestController()
@RequestMapping("/authentication")
class AuthenticatorController(
    private val userAccountHandler: UserAccountHandler,
) {
    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): ResponseEntity<ApiResponse<AuthResponse>> {
        val result = userAccountHandler.verify(request)

        return ResponseEntity.ok(
            ApiResponse(200, result)
        )
    }

    @PostMapping("/reset-password")
    fun resetPassword(@RequestBody request: ChangePasswordRequest): ResponseEntity<ApiResponse<Boolean>> {
        val result = userAccountHandler.changePassword(request)

        return ResponseEntity.ok(
            ApiResponse(200, result)
        )
    }

    @PostMapping("/register")
    fun signup (@RequestBody request: CreateUserAccountRequest): ResponseEntity<ApiResponse<UserAccountDTO>> {
        val result = userAccountHandler.register(request)

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(
                ApiResponse(201, result)
            )
    }


}