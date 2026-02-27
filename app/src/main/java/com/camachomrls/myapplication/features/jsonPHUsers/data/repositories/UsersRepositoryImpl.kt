package com.camachomrls.myapplication.features.jsonPHUsers.data.repositories

import android.util.Log
import com.camachomrls.myapplication.features.jsonPHUsers.data.datasources.remote.api.UsersApi
import com.camachomrls.myapplication.features.jsonPHUsers.data.datasources.remote.mappers.toDomain
import com.camachomrls.myapplication.features.jsonPHUsers.domain.repositories.UsersRepository
import com.camachomrls.myapplication.features.jsonPHUsers.domain.entities.Users

class UsersRepositoryImpl(
    private val api: UsersApi
) : UsersRepository {

    override suspend fun getUsers(): List<Users> {
        val response = api.getUsers()
        Log.d("JsonPlaceHolder",response.toString())
        return response.map { it.toDomain() }
    }
}