package com.camachomrls.myapplication.features.packages.data.repositories

import com.camachomrls.myapplication.features.packages.data.datasources.remote.api.PackagesApi
import com.camachomrls.myapplication.features.packages.data.datasources.remote.mapper.PackageMapper
import com.camachomrls.myapplication.features.packages.domain.entities.Package
import com.camachomrls.myapplication.features.packages.domain.repositories.PackagesRepository

class PackagesRepositoryImpl(
    private val api: PackagesApi
) : PackagesRepository {
    override suspend fun getPackages(): List<Package> {
        val response = api.getPackages()
        return response.map { PackageMapper.toDomain(it) }
    }
    override suspend fun createPackage(paquete: Package): Result<Unit> {
        return try {
            val dto = PackageMapper.toDto(paquete)
            val response = api.createPackage(dto)
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("Error al crear"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updatePackage(paquete: Package): Result<Unit> {
        return try {
            val dto = PackageMapper.toDto(paquete)
            val response = api.updatePackage(paquete.id, dto)
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("Error al actualizar"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deletePackage(id: Int): Result<Unit> {
        return try {
            val response = api.deletePackage(id)
            if (response.isSuccessful) Result.success(Unit)
            else Result.failure(Exception("Error al eliminar"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getPackageById(id: Int): Result<Package> {
        return try {
            val response = api.getPackageById(id)
            val body = response.body()
            if (response.isSuccessful && body != null) {
                Result.success(PackageMapper.toDomain(body))
            } else {
                Result.failure(Exception("Error al obtener el paquete"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}