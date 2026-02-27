package com.camachomrls.myapplication.features.jsonplaceholder.data.datasources.remote.api

import com.camachomrls.myapplication.features.jsonplaceholder.data.datasources.remote.models.PostsDTO
import retrofit2.http.GET

interface JsonPlaceHolderApi {
    @GET("posts")
    suspend fun getPosts(): List<PostsDTO>
}