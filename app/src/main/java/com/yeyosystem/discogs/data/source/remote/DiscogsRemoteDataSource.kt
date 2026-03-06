// DiscogsRemoteDataSource.kt
package com.yeyosystem.discogs.data.source.remote

import com.yeyosystem.discogs.data.model.SearchResponseDTO
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

interface DiscogsRemoteDataSource {
    suspend fun searchArtist(query: String, page: Int, perPage: Int): SearchResponseDTO
}

class DiscogsRemoteDataSourceImpl(
    private val httpClient: HttpClient
) : DiscogsRemoteDataSource {

    override suspend fun searchArtist(query: String, page: Int, perPage: Int): SearchResponseDTO {
        return httpClient.get("database/search") {
            parameter("q", query)
            parameter("type", "artist")
            parameter("page", page)
            parameter("per_page", perPage)
        }.body()
    }
}