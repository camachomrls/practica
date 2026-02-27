package com.camachomrls.myapplication.features.packages.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.camachomrls.myapplication.features.packages.di.PackagesProvider
import com.camachomrls.myapplication.features.packages.presentation.components.PackageCard
import com.camachomrls.myapplication.features.packages.presentation.viewModels.PackagesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PackagesScreen(
    onNavigateToAdd: () -> Unit,
    onNavigateToDetails: (Int) -> Unit,
    viewModel: PackagesViewModel = viewModel(factory = PackagesProvider().packagesViewModelFactory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Mis Paquetes",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1F2B) // Color oscuro del título
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onNavigateToAdd() },
                containerColor = Color(0xFF912CFF),
                contentColor = Color.White,
                shape = RoundedCornerShape(50.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Paquete")
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                uiState.error != null -> {
                    Text(
                        text = uiState.error ?: "Error desconocido",
                        modifier = Modifier.align(Alignment.Center).padding(16.dp),
                        color = Color.Red,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 80.dp) // Padding extra para que el FAB no tape el último ítem
                    ) {
                        items(uiState.packages) { paquete ->
                            PackageCard(
                                paquete = paquete,
                                onEditClick = { onNavigateToDetails(paquete.id) },
                                onDeleteClick = { viewModel.deletePackage(paquete.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}