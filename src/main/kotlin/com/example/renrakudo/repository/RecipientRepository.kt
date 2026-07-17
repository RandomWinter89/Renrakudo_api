package com.example.renrakudo.repository

import com.example.renrakudo.dto.RecipientDTO
import com.example.renrakudo.dto.RecipientDetailDTO
import com.example.renrakudo.dto.RecipientListDTO
import com.example.renrakudo.model.Recipient
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.util.Optional
import java.util.UUID

interface RecipientRepository : JpaRepository<Recipient, UUID> {
    fun findAllByUserId(userId: UUID): MutableList<Recipient>
    fun findByRecipientId(recipientId: UUID): Optional<Recipient>

    @Query("""
        SELECT r.recipient_id, r.nick_name, r.first_name, r.last_name, 
                r.email, r.phone_number, r.about, r.company, r.position,
                a.address_line_one, c.country_name, s.state_name, ci.city_name
        FROM recipients r
        LEFT JOIN addresses a ON a.address_id = r.address_id
        LEFT JOIN countries c ON c.country_id = a.country_id
        LEFT JOIN states s ON s.state_id = a.state_id
        LEFT JOIN cities ci ON ci.city_id = a.city_id
        WHERE r.recipient_id = CAST(:userId AS uuid)
    """, nativeQuery = true)
    fun searchUser (
        @Param("userId") userId: UUID,
    ) : RecipientDTO

    @Query("""
    SELECT r.recipient_id, r.nick_name, r.company, r.position,
           a.address_line_one, c.country_name, s.state_name, ci.city_name
    FROM recipients r
    LEFT JOIN addresses a ON a.address_id = r.address_id
    LEFT JOIN countries c ON c.country_id = a.country_id
    LEFT JOIN states s ON s.state_id = a.state_id
    LEFT JOIN cities ci ON ci.city_id = a.city_id
    WHERE r.user_id = CAST(:userId AS uuid)
      AND (:name IS NULL OR LOWER(r.first_name || ' ' || r.last_name) LIKE LOWER('%' || :name || '%'))
      AND (:phoneNumber IS NULL OR r.phone_number LIKE '%' || :phoneNumber || '%')
      AND (:email IS NULL OR LOWER(r.email) LIKE LOWER('%' || :email || '%'))
      AND (:company IS NULL OR LOWER(r.company) LIKE LOWER('%' || :company || '%'))
      AND (:position IS NULL OR LOWER(r.position) LIKE LOWER('%' || :position || '%'))
""",
        countQuery = """
    SELECT COUNT(*)
    FROM recipients r
    WHERE r.user_id = CAST(:userId AS uuid)
      AND (:name IS NULL OR LOWER(r.first_name || ' ' || r.last_name) LIKE LOWER('%' || :name || '%'))
      AND (:phoneNumber IS NULL OR r.phone_number LIKE '%' || :phoneNumber || '%')
      AND (:email IS NULL OR LOWER(r.email) LIKE LOWER('%' || :email || '%'))
      AND (:company IS NULL OR LOWER(r.company) LIKE LOWER('%' || :company || '%'))
      AND (:position IS NULL OR LOWER(r.position) LIKE LOWER('%' || :position || '%'))
""",
        nativeQuery = true
    )
    fun search(
        @Param("userId") userId: UUID,
        @Param("name") name: String?,
        @Param("phoneNumber") phoneNumber: String?,
        @Param("email") email: String?,
        @Param("company") company: String?,
        @Param("position") position: String?,
        pageable: Pageable
    ): Page<RecipientListDTO>
}