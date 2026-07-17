package com.example.renrakudo.controller

import com.example.renrakudo.dto.AddressDTO
import com.example.renrakudo.dto.reponse.ApiResponse
import com.example.renrakudo.dto.request.CreateAddressRequest
import com.example.renrakudo.dto.request.UpdateAddressRequest
import com.example.renrakudo.handler.AddressHandler
import com.example.renrakudo.model.Address
import org.springframework.http.*
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController()
@RequestMapping("/address")
class AddressController(
    private val addressHandler: AddressHandler
) {
    @GetMapping("/{id}")
    fun find(@PathVariable id: UUID): ResponseEntity<ApiResponse<AddressDTO>> {
        return ResponseEntity.ok(ApiResponse(200, addressHandler.find(id)))
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: UUID,
        @RequestBody request: UpdateAddressRequest
    ): ResponseEntity<ApiResponse<AddressDTO>> {
        return ResponseEntity.ok(ApiResponse(200, addressHandler.update(id, request)))
    }

    @DeleteMapping("/{id}")
    fun remove(@PathVariable id: UUID): ResponseEntity<ApiResponse<String>> {
        addressHandler.remove(id)
        return ResponseEntity.ok(ApiResponse(200, "Address removed"))
    }
}