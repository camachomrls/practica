package com.camachomrls.myapplication.features.packages.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.camachomrls.myapplication.features.packages.presentation.viewModels.PackagesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PackageFormScreen(
    packageId: Int?,
    viewModel: PackagesViewModel,
    onNavigateBack: () -> Unit
) {
    LaunchedEffect(packageId) {
        if (packageId != null) {
            viewModel.getPackageById(packageId)
        } else {
            viewModel.clearSelectedPackage()
        }
    }

    val paqueteAEditar = viewModel.selectedPackage

    // Variables de estado
    var name by remember(paqueteAEditar) { mutableStateOf(paqueteAEditar?.name ?: "") }
    var description by remember(paqueteAEditar) { mutableStateOf(paqueteAEditar?.description ?: "") }
    var durationHours by remember(paqueteAEditar) { mutableStateOf(paqueteAEditar?.durationHours?.toString() ?: "") }
    var price by remember(paqueteAEditar) { mutableStateOf(paqueteAEditar?.price?.toString() ?: "") }

    // Convertir comas a saltos de línea para la vista, y viceversa para guardar
    var includedElements by remember(paqueteAEditar) {
        mutableStateOf(paqueteAEditar?.includedElements?.replace(",", "\n") ?: "")
    }
    var isActive by remember(paqueteAEditar) { mutableStateOf(paqueteAEditar?.isActive ?: true) }

    val purpleColor = Color(0xFF912CFF)
    val backgroundColor = Color(0xFFF5F6F8)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (packageId == null) "Nuevo Paquete" else "Editar Paquete",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = backgroundColor
                )
            )
        },
        containerColor = backgroundColor,
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Button(
                    onClick = {
                        val horas = durationHours.toDoubleOrNull() ?: 0.0
                        val precioDouble = price.toDoubleOrNull() ?: 0.0
                        // Convertimos los saltos de línea nuevamente a comas para la BD
                        val elementosGuardar = includedElements.replace("\n", ",")

                        if (packageId == null) {
                            viewModel.createPackage(name, description, horas, precioDouble, elementosGuardar, isActive)
                        } else {
                            viewModel.updatePackage(packageId, name, description, horas, precioDouble, elementosGuardar, isActive)
                        }
                        onNavigateBack()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = purpleColor),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Guardar Paquete", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Tarjeta 1: Nombre y Descripción
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Nombre del Paquete *") },
                        placeholder = { Text("Ej: Paquete Básico") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Descripción *") },
                        placeholder = { Text("Describe qué incluye este paquete...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }

            // Tarjeta 2: Duración y Precio
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Row(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    OutlinedTextField(
                        value = durationHours,
                        onValueChange = { durationHours = it },
                        label = { Text("Duración (horas) *") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = price,
                        onValueChange = { price = it },
                        label = { Text("Precio Base ($) *") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }

            // Tarjeta 3: Elementos Incluidos y Estado
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    OutlinedTextField(
                        value = includedElements,
                        onValueChange = { includedElements = it },
                        label = { Text("Elementos Incluidos (uno por línea)") },
                        placeholder = { Text("Audio\nIluminación\nMicrófono") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Text(
                        text = "Escribe cada elemento en una nueva línea.",
                        fontSize = 12.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 4.dp, start = 4.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Paquete Activo", fontWeight = FontWeight.Medium)
                        Switch(
                            checked = isActive,
                            onCheckedChange = { isActive = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = purpleColor
                            )
                        )
                    }
                }
            }

            // Espaciado inferior para que el botón flotante no tape contenido
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}