package com.example.renrakudo.controller

import com.example.renrakudo.dto.UserAccountDTO
import com.example.renrakudo.dto.reponse.ApiResponse
import com.example.renrakudo.dto.request.UpdateUserAccountRequest
import com.example.renrakudo.handler.UserAccountHandler
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController()
@RequestMapping("/profile")
class UserAccountController(
    private val userAccountHandler: UserAccountHandler
) {
    @GetMapping("/update")
    fun updateUserAccount(@RequestBody request: UpdateUserAccountRequest): ResponseEntity<ApiResponse<UserAccountDTO>> {
        return ResponseEntity.ok(ApiResponse(200, userAccountHandler.update(request)))
    }

    @GetMapping("/remove")
    fun destroyUserAccount(id: UUID): ResponseEntity<ApiResponse<String>> {
        userAccountHandler.remove(id)
        return ResponseEntity.ok(ApiResponse(200, "Account removed"))
    }
}