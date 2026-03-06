// DiscogsRepository.kt (Domain)
package com.yeyosystem.discogs.domain.repository

import com.yeyosystem.discogs.domain.model.PaginatedSearch

interface DiscogsRepository {
    suspend fun searchArtist(query: String, page: Int, perPage: Int = 30): Result<PaginatedSearch>
}