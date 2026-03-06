package com.yeyosystem.discogs.data.repository

import com.yeyosystem.discogs.data.mapper.toDomain
import com.yeyosystem.discogs.data.source.remote.DiscogsRemoteDataSource
import com.yeyosystem.discogs.domain.model.PaginatedSearch
import com.yeyosystem.discogs.domain.repository.DiscogsRepository

class DiscogsRepositoryImpl(
    private val remoteDataSource: DiscogsRemoteDataSource
) : DiscogsRepository {

    override suspend fun searchArtist(query: String, page: Int, perPage: Int): Result<PaginatedSearch> {
        return try {
            val response = remoteDataSource.searchArtist(query, page, perPage)
            Result.success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}