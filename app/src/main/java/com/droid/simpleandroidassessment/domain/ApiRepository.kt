package com.droid.simpleandroidassessment.domain

import com.droid.simpleandroidassessment.data.ApiResult
import com.droid.simpleandroidassessment.data.ApiService

interface ApiRepository {
    suspend fun fetchUserData(id: String): ApiResult<User>
}