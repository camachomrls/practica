package com.camachomrls.myapplication.features.packages.data.datasources.remote.api

import com.camachomrls.myapplication.features.packages.data.datasources.remote.models.PackageDto
import retrofit2.http.GET
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface PackagesApi {
    @GET("paquetes")
    suspend fun getPackages(): List<PackageDto>

    @GET("paquetes/{id}")
    suspend fun getPackageById(@Path("id") id: Int): Response<PackageDto>

    @POST("paquetes")
    suspend fun createPackage(@Body packageDto: PackageDto): Response<PackageDto>

    @PUT("paquetes/{id}")
    suspend fun updatePackage(@Path("id") id: Int, @Body packageDto: PackageDto): Response<Unit>

    @DELETE("paquetes/{id}")
    suspend fun deletePackage(@Path("id") id: Int): Response<Unit>
}