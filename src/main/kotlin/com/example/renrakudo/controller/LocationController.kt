package com.example.renrakudo.controller

import com.example.renrakudo.exception.AppException
import com.example.renrakudo.model.City
import com.example.renrakudo.model.Country
import com.example.renrakudo.model.State
import com.example.renrakudo.model.enumerator.ErrorType
import com.example.renrakudo.repository.CityRepository
import com.example.renrakudo.repository.CountryRepository
import com.example.renrakudo.repository.StateRepository
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
class LocationController (
    val countryRepository: CountryRepository,
    val stateRepository: StateRepository,
    val cityRepository: CityRepository,
) {
    @GetMapping("/countries")
    fun countries(): List<Country> {
        val countries = countryRepository.findAll()
        if (countries.isEmpty()) {
             throw AppException(ErrorType.NOT_FOUND, "No countries found")
        }

        return countries
    }

    @GetMapping("/countries/{id}")
    fun country(@PathVariable id: Long): Country {
        return countryRepository.findById(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "Country with id $id does not exist")
            }
    }

    @GetMapping("/states")
    fun states(countryId: Long): List<State> {
        val states = stateRepository.getStatesByCountryId(countryId)
        if (states.isEmpty()) {
            throw AppException(ErrorType.NOT_FOUND, "No states found")
        }

        return states
    }

    @GetMapping("/states/{id}")
    fun state(@PathVariable id: Long): State {
        return stateRepository.findById(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "No state with id $id exists")
            }
    }

    @GetMapping("/cities")
    fun cities(stateId: Long): List<City> {
        val cities = cityRepository.getCitiesByStateId(stateId)
        if (cities.isEmpty()) {
            throw AppException(ErrorType.NOT_FOUND, "No cities found")
        }

        return cities
    }

    @GetMapping("/cities/{id}")
    fun city(@PathVariable id: Long): City {
        return cityRepository.findById(id)
            .orElseThrow {
                AppException(ErrorType.NOT_FOUND, "No city with id $id exists")
            }
    }
}