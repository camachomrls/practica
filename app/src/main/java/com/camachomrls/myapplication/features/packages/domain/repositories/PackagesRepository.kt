package com.camachomrls.myapplication.features.packages.domain.repositories

import com.camachomrls.myapplication.features.packages.domain.entities.Package

interface PackagesRepository {
    suspend fun getPackages(): List<Package>
    suspend fun createPackage(paquete: Package): Result<Unit>
    suspend fun updatePackage(paquete: Package): Result<Unit>
    suspend fun deletePackage(id: Int): Result<Unit>
    suspend fun getPackageById(id: Int): Result<Package>
}