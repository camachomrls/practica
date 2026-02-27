package com.camachomrls.myapplication.features.jsonplaceholder.domain.repositories

import com.camachomrls.myapplication.features.jsonplaceholder.domain.entities.Posts

interface JsonPlaceHolderRepository {
    suspend fun getPosts(): List<Posts>
}
