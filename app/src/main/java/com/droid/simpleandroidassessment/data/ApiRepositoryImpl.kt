package com.droid.simpleandroidassessment.data

import com.droid.simpleandroidassessment.domain.ApiRepository
import com.droid.simpleandroidassessment.domain.User

class ApiRepositoryImpl(
    private val apiService: ApiService
) : ApiRepository {

    override suspend fun fetchUserData(id: String): ApiResult<User> {
        return try {
            val response = apiService.getUser(id)
            ApiResult.Success(response)
        } catch (e: Exception) {
            ApiResult.Error(message = e.message ?: "Unknown error", throwable = e)
        }
    }
}