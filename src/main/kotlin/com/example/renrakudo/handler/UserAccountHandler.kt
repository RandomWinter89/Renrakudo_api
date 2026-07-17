package com.example.renrakudo.handler

import com.example.renrakudo.dto.UserAccountDTO
import com.example.renrakudo.dto.reponse.AuthResponse
import com.example.renrakudo.dto.request.ChangePasswordRequest
import com.example.renrakudo.dto.request.CreateUserAccountRequest
import com.example.renrakudo.dto.request.LoginRequest
import com.example.renrakudo.dto.request.UpdateUserAccountRequest
import com.example.renrakudo.exception.AppException
import com.example.renrakudo.model.UserAccount
import com.example.renrakudo.model.enumerator.ErrorType
import com.example.renrakudo.repository.UserAccountRepository
import com.example.renrakudo.util.AccountUtil
import org.springframework.stereotype.Service

import org.springframework.security.crypto.password.PasswordEncoder
import java.time.LocalDateTime
import java.util.UUID

@Service
class UserAccountHandler (
    private val userAccountRepository: UserAccountRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService,
) {
    fun register(account: CreateUserAccountRequest): UserAccountDTO {
        if (userAccountRepository.existsByEmail(account.email)) {
            throw AppException(ErrorType.CONFLICT, "Email already exists")
        }

        val user = UserAccount(
            userId = UUID.randomUUID(),
            username = account.username,
            firstName = account.firstName,
            lastName = account.lastName,
            phoneNumber = account.phone,
            email = account.email,
            birthDate = account.birthDate,
            passwordHash = passwordEncoder.encode(account.password)!!,
            updatedAt = LocalDateTime.now()
        )

        userAccountRepository.save(user)
        return UserAccountDTO.fromEntity(user)
    }

    @Throws(AppException::class)
    fun verify (login: LoginRequest) : AuthResponse {
        if (!AccountUtil.validateLogin(login)) {
            throw AppException(ErrorType.BAD_REQUEST, "Invalid field: Password/Username is empty")
        }

        val user = userAccountRepository
            .findByEmail(login.email)
            .orElseThrow {
                AppException(ErrorType.BAD_REQUEST, "Email does not exist")
            }

        if (!passwordEncoder.matches(login.password, user.passwordHash))
            throw AppException(ErrorType.INTERNAL_ERROR, "Invalid credentials")

        val token = jwtService.generateToken(user.userId.toString(), user.email)
        return AuthResponse(token = token, userId = user.userId.toString())
    }

    fun changePassword(request: ChangePasswordRequest): Boolean {
        val user = userAccountRepository.findFirstByUserId(request.userId)
            ?: throw AppException(ErrorType.NOT_FOUND, "User not found")

        if (!passwordEncoder.matches(request.currentPassword, user.passwordHash)) {
            throw AppException(ErrorType.BAD_REQUEST, "Current password is incorrect")
        }

        user.passwordHash = passwordEncoder.encode(request.newPassword)!!
        userAccountRepository.save(user)
        return true
    }

    fun update(request: UpdateUserAccountRequest) : UserAccountDTO {
        val user = userAccountRepository.findFirstByUserId(request.userId)
            ?: throw AppException(ErrorType.NOT_FOUND, "User not found")

        user.username = request.username
        user.firstName = request.firstname.toString()
        user.lastName = request.lastname.toString()
        user.phoneNumber = request.phone
        user.email = request.email
        user.company = request.company
        user.position = request.position
        user.birthDate = request.birthDate
        user.updatedAt = LocalDateTime.now()

        return UserAccountDTO.fromEntity(userAccountRepository.save(user))
    }

    fun remove(id: UUID) {
        val user = userAccountRepository.findFirstByUserId(id)
            ?: throw AppException(ErrorType.NOT_FOUND, "User not found")

        userAccountRepository.delete(user)
    }

}