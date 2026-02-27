package com.camachomrls.myapplication.features.packages.domain.usecases

import com.camachomrls.myapplication.features.packages.domain.entities.Package
import com.camachomrls.myapplication.features.packages.domain.repositories.PackagesRepository

class GetPackageByIdUseCase(private val repository: PackagesRepository) {
    suspend operator fun invoke(id: Int): Result<Package> {
        return repository.getPackageById(id)
    }
}