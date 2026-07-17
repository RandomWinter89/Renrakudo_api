package com.example.renrakudo.repository

import com.example.renrakudo.model.City
import org.springframework.data.jpa.repository.JpaRepository

interface CityRepository : JpaRepository<City, Long> {
    fun getCitiesByStateId(stateId: Long): kotlin.collections.MutableList<com.example.renrakudo.model.City>
}