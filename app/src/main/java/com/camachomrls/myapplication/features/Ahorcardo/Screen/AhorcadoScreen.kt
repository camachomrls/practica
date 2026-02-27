package com.camachomrls.myapplication.Ahorcardo.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.camachomrls.myapplication.features.Ahorcardo.viewmodel.AhorcadoViewModel

@Composable
fun AhorcadoScreen(viewModel: AhorcadoViewModel = viewModel()) {
    val palabraMostrada by viewModel.palabraMostrada.collectAsStateWithLifecycle()
    val vidas by viewModel.vidas.collectAsStateWithLifecycle()
    val mensaje by viewModel.mensaje.collectAsStateWithLifecycle()

    var letraIngresada by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(text = "JUEGO DEL AHORCADO", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Vidas: $vidas",
            fontSize = 20.sp,
            color = if (vidas > 2) MaterialTheme.colorScheme.primary else Color.Red
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = palabraMostrada,
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 4.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        if (mensaje.isNotEmpty()) {
            Text(
                text = mensaje,
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = { viewModel.reiniciar() }) {
                Text("Jugar de nuevo")
            }
        } else {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                OutlinedTextField(
                    value = letraIngresada,
                    onValueChange = {
                        if (it.length <= 1) letraIngresada = it
                    },
                    label = { Text("Ingresa una letra") },
                    modifier = Modifier.fillMaxWidth(0.5f),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (letraIngresada.isNotEmpty()) {
                            viewModel.adivinarLetra(letraIngresada.first())
                            letraIngresada = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth(0.5f)
                ) {
                    Text("Adivinar")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AhorcadoScreenPreview() {
    AhorcadoScreen()
}