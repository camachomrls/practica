package com.camachomrls.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.camachomrls.myapplication.ui.theme.MyApplicationTheme
import com.camachomrls.myapplication.Ahorcardo.screen.AhorcadoScreen
import com.camachomrls.myapplication.NumeroMagico.Screen.NumeroMagicoScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        //LoginScreen()
                        //Aplicacion()
                        //ContadorScreen()
                        //AhorcadoScreen()
                        //Calculadora()
                        NumeroMagicoScreen()
                    }
                }
            }
        }
    }
}