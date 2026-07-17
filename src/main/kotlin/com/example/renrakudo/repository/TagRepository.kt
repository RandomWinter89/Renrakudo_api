package com.example.renrakudo.repository

import com.example.renrakudo.model.Tag
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional
import java.util.UUID

interface TagRepository : JpaRepository<Tag, String> {
    fun findAllByUserId(userId: UUID): MutableList<Tag>
    fun getById(id: UUID): Optional<Tag>
}