package com.camachomrls.myapplication.features.jsonPHUsers.presentation.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.camachomrls.myapplication.features.jsonPHUsers.domain.usescases.GetUsersUseCase
import com.camachomrls.myapplication.features.jsonPHUsers.presentation.screens.UsersUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class UsersViewModel @Inject constructor (private val getUsersUseCase: GetUsersUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(UsersUIState())
    val uiState = _uiState.asStateFlow()

    init { loadUsers() }

    private fun loadUsers() {
        _uiState.value = _uiState.value.copy(isLoading = true)
        viewModelScope.launch {
            getUsersUseCase().fold(
                onSuccess = { _uiState.value = _uiState.value.copy(isLoading = false, users = it) },
                onFailure = { _uiState.value = _uiState.value.copy(isLoading = false, error = it.message) }
            )
        }
    }
}