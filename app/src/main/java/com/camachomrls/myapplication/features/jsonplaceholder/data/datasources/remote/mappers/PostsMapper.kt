package com.camachomrls.myapplication.features.jsonplaceholder.data.datasources.remote.mappers

import com.camachomrls.myapplication.features.jsonplaceholder.data.datasources.remote.models.PostsDTO
import com.camachomrls.myapplication.features.jsonplaceholder.domain.entities.Posts

fun PostsDTO.toDomain() : Posts {
    return Posts(
        id = this.id,
        title = this.title,
        body = this.body
    )
}