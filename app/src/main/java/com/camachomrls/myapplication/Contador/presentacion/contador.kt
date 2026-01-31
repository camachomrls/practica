package com.camachomrls.myapplication.Contador.presentacion

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ContadorScreen(viewModel: ContadorViewModel = viewModel()){
    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.Cyan)
    ) {
        Box(contentAlignment = Alignment.Center,
            modifier = Modifier.weight(1f)
            .background(color = Color.Red)
            .fillMaxWidth()){
            Text("Box 01",
                fontSize = 20.sp,
                color = Color.White,
                //FontWeight = FontWeight.Bold
            )
        }
        Box(contentAlignment = Alignment.Center,
            modifier = Modifier
            .weight(1f)
            .background(color = Color.Yellow)
            .fillMaxWidth()){
            Button(modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp),
                onClick = {}) {
                Text("Incrementar")
            }
        }
    }
}

@Preview (showBackground = true)
@Composable
fun ContadorScreenPreview(){
    ContadorScreen()
}