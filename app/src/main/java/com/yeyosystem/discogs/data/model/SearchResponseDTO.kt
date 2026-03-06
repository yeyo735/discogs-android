package com.yeyosystem.discogs.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchResponseDTO(
    val pagination: PaginationDTO,
    val results: List<SearchResultDTO>
)

@Serializable
data class PaginationDTO(
    val page: Int,
    val pages: Int,
    @SerialName("per_page") val perPage: Int,
    val items: Int
)

@Serializable
data class SearchResultDTO(
    val id: Int,
    val title: String,
    @SerialName("thumb") val thumbUrl: String,
    @SerialName("cover_image") val coverImageUrl: String,
    val type: String
)