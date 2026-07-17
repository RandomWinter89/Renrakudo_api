package com.example.renrakudo.model

import jakarta.persistence.*

@Entity
@Table(name = "cities")
class City(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "city_id", nullable = false)
    var id: Long? = null,

    @Column(name = "state_id", nullable = false)
    val stateId: Long,

    @Column(name = "city_name", nullable = false)
    val cityName: String,
)