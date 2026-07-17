package com.example.renrakudo.model

import jakarta.persistence.*

@Entity
@Table(name = "countries")
class Country(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "country_id")
    var id: Long,

    @Column(name = "country_name", nullable = false)
    var countryName: String,
)