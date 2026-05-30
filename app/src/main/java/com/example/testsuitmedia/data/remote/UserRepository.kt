package com.example.testsuitmedia.data.remote

import com.example.testsuitmedia.data.remote.response.UserResponse
import com.example.testsuitmedia.data.remote.retrofit.ApiService

class UserRepository(
    private val apiService: ApiService
) {

    suspend fun getUsers(
        page: Int,
        perPage: Int
    ): UserResponse {
        return apiService.getUsers(page, perPage)
    }
}