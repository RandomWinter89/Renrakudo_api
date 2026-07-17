package com.example.renrakudo.dto.request

data class CreateAddressRequest(
    var addressLineOne: String,
    var addressLineTwo: String,
    var addressLineThree: String,
    var country: Int,
    var state: Int,
    var city: Int,
    var postcode: String
)
