package com.example.renrakudo.dto

import com.example.renrakudo.model.Address
import java.time.LocalDateTime

data class AddressDTO(
    val addressLineOne: String,
    val addressLineTwo: String?,
    val addressLineThree: String?,
    val country: Int,
    val state: Int,
    val city: Int,
    val postcode: String,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
) {
    companion object {
        fun fromEntity(address: Address): AddressDTO {
            return AddressDTO(
                addressLineOne = address.addressLineOne,
                addressLineTwo = address.addressLineTwo,
                addressLineThree = address.addressLineThree,
                country = address.countryId!!,
                state = address.stateId!!,
                city = address.cityId!!,
                postcode = address.postcode,
                createdAt = address.createdAt,
                updatedAt = address.updatedAt
            )
        }
    }

}
