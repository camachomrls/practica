package com.camachomrls.myapplication.features.packages.di

import PackagesViewModelsFactory
import com.camachomrls.myapplication.core.network.RetrofitClient
import com.camachomrls.myapplication.features.packages.data.datasources.remote.api.PackagesApi
import com.camachomrls.myapplication.features.packages.data.repositories.PackagesRepositoryImpl
import com.camachomrls.myapplication.features.packages.domain.repositories.PackagesRepository
import com.camachomrls.myapplication.features.packages.domain.usecases.CreatePackageUseCase
import com.camachomrls.myapplication.features.packages.domain.usecases.GetPackageByIdUseCase
import com.camachomrls.myapplication.features.packages.domain.usecases.UpdatePackageUseCase
import com.camachomrls.myapplication.features.packages.domain.usescases.*

class PackagesProvider {
    private val retrofit = RetrofitClient.retrofit

    private val apiService: PackagesApi by lazy {
        retrofit.create(PackagesApi::class.java)
    }

    val packagesRepository: PackagesRepository by lazy {
        PackagesRepositoryImpl(apiService)
    }

    val getPackagesUseCase: GetPackagesUseCase by lazy {
        GetPackagesUseCase(packagesRepository)
    }

    val getPackageByIdUseCase: GetPackageByIdUseCase by lazy {
        GetPackageByIdUseCase(packagesRepository)
    }

    val createPackageUseCase: CreatePackageUseCase by lazy {
        CreatePackageUseCase(packagesRepository)
    }

    val updatePackageUseCase: UpdatePackageUseCase by lazy {
        UpdatePackageUseCase(packagesRepository)
    }

    val deletePackageUseCase: DeletePackageUseCase by lazy {
        DeletePackageUseCase(packagesRepository)
    }

    val packagesViewModelFactory: PackagesViewModelsFactory by lazy {
        PackagesViewModelsFactory(
            getPackagesUseCase,
            getPackageByIdUseCase,
            createPackageUseCase,
            updatePackageUseCase,
            deletePackageUseCase
        )
    }
}