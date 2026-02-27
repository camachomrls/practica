package com.camachomrls.myapplication.features.jsonPHUsers.data.datasources.remote.models

data class UsersDTO(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    //val address: Address,
    val Street: String,
    val suite: String,
    val city: String,
    val zipcode: String,
    //val geo: Geo,
    val phone: String,
    val website: String,
    //val company: Company
)