package com.camachomrls.myapplication.features.packages.domain.usecases

import com.camachomrls.myapplication.features.packages.domain.entities.Package
import com.camachomrls.myapplication.features.packages.domain.repositories.PackagesRepository


class CreatePackageUseCase(private val repository: PackagesRepository) {
    suspend operator fun invoke(paquete: Package): Result<Unit> {
        return repository.createPackage(paquete)
    }
}