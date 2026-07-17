package com.example.renrakudo.repository

import com.example.renrakudo.model.UserAccount
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional
import java.util.UUID

interface UserAccountRepository : JpaRepository<UserAccount, String> {
    fun findFirstByUserId(userId: UUID): UserAccount
    fun findByEmail(email: String): Optional<UserAccount>
    fun existsByEmail(email: String): Boolean
}

