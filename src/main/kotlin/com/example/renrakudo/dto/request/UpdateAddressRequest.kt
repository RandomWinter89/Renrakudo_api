package com.example.renrakudo.dto.request

import java.util.UUID

data class UpdateAddressRequest(
    var id: UUID,
    var addressLineOne: String,
    var addressLineTwo: String?,
    var addressLineThree: String?,
    var country: Int,
    var state: Int,
    var city: Int,
    var postcode: String
)
