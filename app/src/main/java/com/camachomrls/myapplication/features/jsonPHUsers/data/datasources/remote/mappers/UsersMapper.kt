package com.camachomrls.myapplication.features.jsonPHUsers.data.datasources.remote.mappers

import com.camachomrls.myapplication.features.jsonPHUsers.data.datasources.remote.models.UsersDTO
import com.camachomrls.myapplication.features.jsonPHUsers.domain.entities.Users

fun UsersDTO.toDomain(): Users {
    return Users (
        id = this.id,
        name = this.name,
        username = this.username,
        email = this.email,
        phone = this.phone
    )
}