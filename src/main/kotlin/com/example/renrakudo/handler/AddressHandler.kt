package com.example.renrakudo.handler

import com.example.renrakudo.dto.AddressDTO
import com.example.renrakudo.dto.request.CreateAddressRequest
import com.example.renrakudo.dto.request.CreateRecipientRequest
import com.example.renrakudo.dto.request.UpdateAddressRequest
import com.example.renrakudo.exception.AppException
import com.example.renrakudo.model.Address
import com.example.renrakudo.model.enumerator.ErrorType
import com.example.renrakudo.repository.AddressRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.util.UUID

@Service
class AddressHandler(
    private val addressRepository: AddressRepository,
) {
    fun find(id: UUID): AddressDTO {
        val address = addressRepository.findById(id)
            .orElseThrow { AppException(ErrorType.NOT_FOUND, "Address not found") }
        return AddressDTO.fromEntity(address)
    }

    fun add(request: CreateRecipientRequest): Address {
        val address = Address(
            id = UUID.randomUUID(),
            addressLineOne = request.addressLineOne,
            addressLineTwo = request.addressLineTwo,
            addressLineThree = request.addressLineThree,
            countryId = request.country,
            stateId = request.state,
            cityId = request.city,
            postcode = request.postcode,
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now(),
        )
        return addressRepository.save(address)
    }

    fun update(id: UUID, request: UpdateAddressRequest): AddressDTO {
        val address = addressRepository
            .findById(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "Address not found")
            }

        address.addressLineOne = request.addressLineOne
        address.addressLineTwo = request.addressLineTwo
        address.addressLineThree = request.addressLineThree
        address.countryId = request.country
        address.stateId = request.state
        address.cityId = request.city
        address.postcode = request.postcode
        address.updatedAt = LocalDateTime.now()

        return AddressDTO.fromEntity(addressRepository.save(address))
    }

    fun remove(id: UUID) {
        val address = addressRepository
            .findById(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "Address not found")
            }

        addressRepository.delete(address)
    }
}