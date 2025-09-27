package com.santosh.dependinject_sample.data.repository

import com.santosh.dependinject_sample.data.mappers.toDomain
import com.santosh.dependinject_sample.data.remote.api.RandomUserApi
import com.santosh.dependinject_sample.domain.model.RandomUser
import com.santosh.dependinject_sample.domain.repository.RandomUserRepository
import javax.inject.Inject

class RandomUserRepositoryImpl @Inject constructor(
    private val api : RandomUserApi
) : RandomUserRepository {
    override suspend fun getRandomUsers(
        gender: String?,
        nationality: String?,
        results: Int
    ): List<RandomUser> {
        val response = api.getUsers(results,gender,nationality)
        return response.results.map { it.toDomain() }
    }
}