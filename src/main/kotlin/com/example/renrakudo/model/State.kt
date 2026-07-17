package com.example.renrakudo.model

import jakarta.persistence.*
import java.util.*

@Entity
@Table(name = "states")
class State(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "state_id", nullable = false)
    var id: Long? = null,

    @Column(name = "country_id", nullable = false)
    val countryId: Long,

    @Column(name = "state_code", nullable = false)
    val stateCode: String,

    @Column(name = "state_name", nullable = false)
    val stateName: String,
)