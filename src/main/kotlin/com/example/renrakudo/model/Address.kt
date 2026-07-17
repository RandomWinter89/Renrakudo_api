package com.example.renrakudo.model

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "addresses")
class Address(
    @Id
    @Column(name = "address_id", nullable = false)
    var id: UUID,

    @Column(name = "address_line_one", nullable = false)
    var addressLineOne: String,

    @Column(name = "address_line_two")
    var addressLineTwo: String?,

    @Column(name = "address_line_three")
    var addressLineThree: String?,

    @Column(name = "country_id")
    var countryId: Int? = null,

    @Column(name = "state_id")
    var stateId: Int? = null,

    @Column(name = "city_id")
    var cityId: Int? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", insertable = false, updatable = false)
    val country: Country? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "state_id", insertable = false, updatable = false)
    val state: State? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", insertable = false, updatable = false)
    val city: City? = null,

    @Column(name = "postcode", nullable = false)
    var postcode: String,

    @Column(name = "created_at", nullable = false)
    var createdAt: LocalDateTime,

    @Column(name = "updated_at", nullable = false)
    var updatedAt: LocalDateTime,
)