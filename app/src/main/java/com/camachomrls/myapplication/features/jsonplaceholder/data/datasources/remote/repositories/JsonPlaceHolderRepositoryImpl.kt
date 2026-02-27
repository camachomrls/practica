package com.camachomrls.myapplication.features.jsonplaceholder.data.datasources.remote.repositories

import android.util.Log
import com.camachomrls.myapplication.features.jsonplaceholder.data.datasources.remote.api.JsonPlaceHolderApi
import com.camachomrls.myapplication.features.jsonplaceholder.data.datasources.remote.mappers.toDomain
import com.camachomrls.myapplication.features.jsonplaceholder.domain.entities.Posts
import com.camachomrls.myapplication.features.jsonplaceholder.domain.repositories.JsonPlaceHolderRepository

class JsonPlaceHolderRepositoryImpl(
    private val api: JsonPlaceHolderApi
) : JsonPlaceHolderRepository {
    override suspend fun getPosts(): List<Posts> {
        val response = api.getPosts()
        Log.d("JsonPlaceHolder",response.toString())
        return response.map { it.toDomain() }
    }
}