package com.camachomrls.myapplication.features.packages.data.datasources.remote.models

import com.google.gson.annotations.SerializedName

data class PackageDto(
    @SerializedName("paqueteId") val id: Int = 0,
    @SerializedName("nombrePaquete") val name: String,
    @SerializedName("duracionHoras") val durationHours: Double,
    @SerializedName("precioBase") val price: Double,

    @SerializedName("musicoId") val musicoId: Int = 1,
    @SerializedName("descripcion") val descripcion: String = "Sin descripción",
    @SerializedName("elementosIncluidos") val elementosIncluidos: String = "No especificado",
    @SerializedName("activo") val activo: Boolean = true
)