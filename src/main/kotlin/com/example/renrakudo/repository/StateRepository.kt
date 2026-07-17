package com.example.renrakudo.repository

import com.example.renrakudo.model.State
import org.springframework.data.jpa.repository.JpaRepository

interface StateRepository : JpaRepository<State, Long> {
    fun getStatesByCountryId(countryId: Long): kotlin.collections.MutableList<com.example.renrakudo.model.State>
}