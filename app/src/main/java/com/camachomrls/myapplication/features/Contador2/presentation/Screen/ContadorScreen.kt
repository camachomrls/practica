package com.camachomrls.myapplication.features.Contador2.presentation.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.camachomrls.myapplication.features.Contador2.domain.GetContadorUseCase
import com.camachomrls.myapplication.features.Contador2.presentation.ViewModel.ContadorViewModel
import com.camachomrls.myapplication.features.Contador2.presentation.ViewModel.ContadorViewModelFactory

@Composable
fun ContadorScreen(viewModel: ContadorViewModel = viewModel(
    factory = ContadorViewModelFactory(getContadorUseCase = GetContadorUseCase())
    )
) {
    val count by viewModel.count.collectAsStateWithLifecycle()

    Column(modifier = Modifier
        .fillMaxSize()) {
        Box(modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
            .background(color = Color.White),
            contentAlignment = Alignment.Center) {
            Text("${count}",
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.primary)
        }
        Row(modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
            .background(color = Color.White),
            verticalAlignment = Alignment.CenterVertically) {
            Button(
                modifier = Modifier
                    .weight(1f)
                    .padding(10.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.White),
                onClick = {
                    viewModel.increment()
                }
            ) {
                Text("+",
                    fontSize = 30.sp)
            }
        }
    }
}

@Preview (showBackground = true)
@Composable
fun ContadorPreview(){
    ContadorScreen()
}