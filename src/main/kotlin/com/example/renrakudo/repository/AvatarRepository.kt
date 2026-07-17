package com.example.renrakudo.repository

import com.example.renrakudo.model.Avatar
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional
import java.util.UUID

interface AvatarRepository : JpaRepository<Avatar, Long> {
    fun findFirstByAvatarId(id: UUID): Optional<Avatar>
}