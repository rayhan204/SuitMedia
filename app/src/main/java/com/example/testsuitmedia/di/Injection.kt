package com.example.testsuitmedia.di

import com.example.testsuitmedia.data.remote.UserRepository
import com.example.testsuitmedia.data.remote.retrofit.ApiConfig

object Injection {

    fun provideRepository(): UserRepository =
        UserRepository(ApiConfig.getApiService())
}