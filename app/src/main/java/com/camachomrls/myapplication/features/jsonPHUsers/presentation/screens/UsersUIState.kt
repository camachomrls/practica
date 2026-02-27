package com.camachomrls.myapplication.features.jsonPHUsers.presentation.screens

import com.camachomrls.myapplication.features.jsonPHUsers.domain.entities.Users

data class UsersUIState(
    val isLoading: Boolean = false,
    val users: List<Users> = emptyList(),
    val error: String? = null
)