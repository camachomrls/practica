package com.camachomrls.myapplication.features.jsonPHUsers.domain.repositories

import com.camachomrls.myapplication.features.jsonPHUsers.domain.entities.Users

interface UsersRepository{
    suspend fun getUsers(): List<Users>
}