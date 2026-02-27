package com.camachomrls.myapplication.features.packages.domain.usescases

import com.camachomrls.myapplication.features.packages.domain.repositories.PackagesRepository

class DeletePackageUseCase(private val repository: PackagesRepository) {
    suspend operator fun invoke(id: Int): Result<Unit> {
        return repository.deletePackage(id)
    }
}