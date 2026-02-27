package com.camachomrls.myapplication.features.jsonPHUsers.data.datasources.remote.api

import com.camachomrls.myapplication.features.jsonPHUsers.data.datasources.remote.models.UsersDTO
import retrofit2.http.GET

interface UsersApi {
    @GET("users")
    suspend fun getUsers(): List<UsersDTO>
}