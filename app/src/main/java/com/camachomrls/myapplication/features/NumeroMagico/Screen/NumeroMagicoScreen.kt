package com.camachomrls.myapplication.features.NumeroMagico.Screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.camachomrls.myapplication.features.NumeroMagico.ViewModel.NumeroMagicoViewModel
@Composable
fun NumeroMagicoScreen(viewModel: NumeroMagicoViewModel = viewModel()) {
    val numeroMostrado by viewModel.numeroMostrado.collectAsStateWithLifecycle()
    val vidas by viewModel.vidas.collectAsStateWithLifecycle()
    val mensaje by viewModel.mensaje.collectAsStateWithLifecycle()

    var numeroIngresado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Número Mágico", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Vidas: $vidas",
            fontSize = 20.sp,
            color = if (vidas > 2) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )

        Text(
            text = numeroMostrado,
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold
        )

        if (mensaje.isNotEmpty()) {
            Text(
                text = mensaje,
                fontSize = 18.sp,
                color = if (mensaje.contains("Ganaste")) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (numeroMostrado != "?") {
            Button(onClick = {
                viewModel.reiniciar()
                numeroIngresado = ""
            }) {
                Text("Jugar de nuevo")
            }
        } else {
            OutlinedTextField(
                value = numeroIngresado,
                onValueChange = { if (it.length <= 2) numeroIngresado = it },
                label = { Text("1 al 10") },
                modifier = Modifier.fillMaxWidth(0.4f),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (numeroIngresado.isNotEmpty()) {
                        try {
                            viewModel.adivinarNumero(numeroIngresado.toInt())
                        } catch (e: Exception) { }
                        numeroIngresado = ""
                    }
                }
            ) {
                Text("Adivinar")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NumeroMagicoScreenPreview() {
    NumeroMagicoScreen()
}