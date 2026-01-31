package com.camachomrls.myapplication.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.logging.Logger
import com.camachomrls.myapplication.usecase.LoginUseCase

class LoginViewModel(private val loginViewModel: LoginViewModel) : ViewModel() {
    private val _username = MutableStateFlow("")
    val username: StateFlow<String> = _username.asStateFlow()
    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()
    private val _error = MutableStateFlow("")
    val error: StateFlow<String> = _error.asStateFlow()

    fun onChangeUsername(it: String) {
        _username.value = it
    }

    fun onChangePassword(it: String) {
        _password.value = it
    }

    fun onLogin() {
        println("Login con: ${_username.value} y ${_password.value}")
        Log.d("login","Entre a la función")
        loginViewModel
    }
}