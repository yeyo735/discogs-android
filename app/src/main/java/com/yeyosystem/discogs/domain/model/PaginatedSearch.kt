package com.yeyosystem.discogs.domain.model

data class PaginatedSearch(
    val page: Int,
    val totalPages: Int,
    val results: List<Artist>
)