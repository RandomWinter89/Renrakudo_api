package com.example.renrakudo.repository

import com.example.renrakudo.model.Address
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional
import java.util.UUID

interface AddressRepository : JpaRepository<Address, Long> {
    fun findById(id: UUID): Optional<Address>

}