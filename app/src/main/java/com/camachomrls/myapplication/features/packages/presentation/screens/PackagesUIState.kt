package com.camachomrls.myapplication.features.packages.presentation.screens

import com.camachomrls.myapplication.features.packages.domain.entities.Package

data class PackagesUIState(
    val isLoading: Boolean = false,
    val packages: List<Package> = emptyList(),
    val error: String? = null
)