package com.camachomrls.myapplication.features.jsonPHUsers.di

import com.camachomrls.myapplication.core.network.RetrofitClient
import com.camachomrls.myapplication.features.jsonPHUsers.data.datasources.remote.api.UsersApi
import com.camachomrls.myapplication.features.jsonPHUsers.data.repositories.UsersRepositoryImpl
import com.camachomrls.myapplication.features.jsonPHUsers.domain.repositories.UsersRepository
import com.camachomrls.myapplication.features.jsonPHUsers.domain.usescases.GetUsersUseCase

class UsersProvider {

    private val retrofit = RetrofitClient.retrofit

    private val apiService: UsersApi by lazy {
        retrofit.create(UsersApi::class.java)
    }

    private val myRepository: UsersRepository by lazy {
        UsersRepositoryImpl(apiService)
    }

    private val getUsersUseCase: GetUsersUseCase by lazy {
        GetUsersUseCase(myRepository)
    }
}