// ArtistMapper.kt
package com.yeyosystem.discogs.data.mapper

import com.yeyosystem.discogs.data.model.SearchResponseDTO
import com.yeyosystem.discogs.domain.model.Artist
import com.yeyosystem.discogs.domain.model.PaginatedSearch

// Maps network response to pure domain models
fun SearchResponseDTO.toDomain(): PaginatedSearch {
    return PaginatedSearch(
        page = this.pagination.page,
        totalPages = this.pagination.pages,
        results = this.results.map { result ->
            Artist(
                id = result.id,
                name = result.title,
                thumbUrl = result.thumbUrl,
                coverImageUrl = result.coverImageUrl
            )
        }
    )
}