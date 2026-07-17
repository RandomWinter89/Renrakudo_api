package com.example.renrakudo.util

import com.example.renrakudo.dto.request.CreateUserAccountRequest
import com.example.renrakudo.dto.request.LoginRequest

object AccountUtil {
    fun validateAccount(userAccount: CreateUserAccountRequest) : Boolean {
        return userAccount.email.isNotEmpty()
            && userAccount.firstName.isNotEmpty()
            && userAccount.lastName.isNotEmpty()
            && userAccount.password.isNotEmpty()
            && userAccount.phone.isNotEmpty()
            && userAccount.email.isNotEmpty()
    }

    fun validateLogin(request: LoginRequest) : Boolean {
        return request.email.isNotEmpty()
            && request.password.isNotEmpty()
    }
}