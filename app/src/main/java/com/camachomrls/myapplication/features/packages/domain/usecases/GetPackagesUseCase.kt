package com.camachomrls.myapplication.features.packages.domain.usescases

import com.camachomrls.myapplication.features.packages.domain.entities.Package
import com.camachomrls.myapplication.features.packages.domain.repositories.PackagesRepository

class GetPackagesUseCase(
    private val repository: PackagesRepository
) {
    suspend operator fun invoke(): Result<List<Package>> {
        return try {
            val packages = repository.getPackages()
            if (packages.isEmpty()) {
                Result.failure(Exception("No se encontraron paquetes"))
            } else {
                Result.success(packages)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}