package com.camachomrls.myapplication.features.calculadora

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Calculadora() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .weight(1.5f)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(10.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(
                text = "0",
                fontSize = 60.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Row(
            modifier = Modifier.weight(1f).fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                onClick = {}
            ) {
                Text("7", fontSize = 28.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                onClick = {}
            ) {
                Text("8", fontSize = 28.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                onClick = {}
            ) {
                Text("9", fontSize = 28.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                onClick = {}
            ) {
                Text("/", fontSize = 28.sp, color = MaterialTheme.colorScheme.onTertiary)
            }
        }

        Row(
            modifier = Modifier.weight(1f).fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                onClick = {}
            ) {
                Text("4", fontSize = 28.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                onClick = {}
            ) {
                Text("5", fontSize = 28.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                onClick = {}
            ) {
                Text("6", fontSize = 28.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                onClick = {}
            ) {
                Text("*", fontSize = 28.sp, color = MaterialTheme.colorScheme.onTertiary)
            }
        }

        Row(
            modifier = Modifier.weight(1f).fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                onClick = {}
            ) {
                Text("1", fontSize = 28.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                onClick = {}
            ) {
                Text("2", fontSize = 28.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                onClick = {}
            ) {
                Text("3", fontSize = 28.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                onClick = {}
            ) {
                Text("-", fontSize = 28.sp, color = MaterialTheme.colorScheme.onTertiary)
            }
        }

        Row(
            modifier = Modifier.weight(1f).fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                onClick = {}
            ) {
                Text("C", fontSize = 28.sp, color = MaterialTheme.colorScheme.onError)
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                onClick = {}
            ) {
                Text("0", fontSize = 28.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                onClick = {}
            ) {
                Text("=", fontSize = 28.sp, color = MaterialTheme.colorScheme.onPrimary)
            }
            Button(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                onClick = {}
            ) {
                Text("+", fontSize = 28.sp, color = MaterialTheme.colorScheme.onTertiary)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CalculadoraScreenPreview() {
    Calculadora()
}