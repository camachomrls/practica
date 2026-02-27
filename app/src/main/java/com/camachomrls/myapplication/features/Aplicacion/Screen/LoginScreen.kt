package com.camachomrls.myapplication.features.Aplicacion.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.TextField
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

import androidx.lifecycle.viewmodel.compose.viewModel
import com.camachomrls.myapplication.R
import com.camachomrls.myapplication.features.Aplicacion.viewmodels.LoginViewModel

@Composable
fun LoginScreen(viewModel: LoginViewModel = viewModel()){
    val username by viewModel.username.collectAsStateWithLifecycle()
    val password by viewModel.password.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()){
        Image(modifier = Modifier.size(150.dp),
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "Logo")
        TextField(modifier = Modifier.fillMaxWidth(),
            value = username,
            onValueChange = { viewModel.onChangeUsername(it) },
            placeholder = { Text(text = "Username") }
        )
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = password,
            onValueChange = { viewModel.onChangePassword(it) },
            placeholder = { Text(text = "Password") }
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp),
            onClick = { viewModel.onLogin()}
        ) { 
            Text(text = "Login")
        }
    }
}
@Preview (showBackground = true)
@Composable
fun LoginScreenPreview(){
    LoginScreen()
}