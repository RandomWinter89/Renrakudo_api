package com.example.renrakudo.dto.reponse

data class PageResponse<T>(
    val items: List<T>,
    val total: Long,
    val page: Int,
    val pageSize: Int
)
