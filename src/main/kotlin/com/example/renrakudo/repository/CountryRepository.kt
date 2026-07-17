package com.example.renrakudo.repository

import com.example.renrakudo.model.Country
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface CountryRepository : JpaRepository<Country, Long> {
    override fun findById(id : Long): Optional<Country>
    fun findByCountryName(countryName: String): Optional<Country>
}