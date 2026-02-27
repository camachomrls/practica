package com.camachomrls.myapplication.features.packages.domain.entities

data class Package(
    val id: Int,
    val name: String,
    val durationHours: Double,
    val price: Double,
    val description: String = "Sin descripción",
    val includedElements: String = "No especificado",
    val isActive: Boolean
)