package com.camachomrls.myapplication.features.packages.presentation.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.camachomrls.myapplication.features.packages.domain.entities.Package
import com.camachomrls.myapplication.features.packages.domain.usecases.CreatePackageUseCase
import com.camachomrls.myapplication.features.packages.domain.usecases.GetPackageByIdUseCase
import com.camachomrls.myapplication.features.packages.domain.usecases.UpdatePackageUseCase
import com.camachomrls.myapplication.features.packages.domain.usescases.DeletePackageUseCase
import com.camachomrls.myapplication.features.packages.domain.usescases.GetPackagesUseCase
import com.camachomrls.myapplication.features.packages.presentation.screens.PackagesUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PackagesViewModel(
    private val getPackagesUseCase: GetPackagesUseCase,
    private val getPackageByIdUseCase: GetPackageByIdUseCase,
    private val createPackageUseCase: CreatePackageUseCase,
    private val updatePackageUseCase: UpdatePackageUseCase,
    private val deletePackageUseCase: DeletePackageUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(PackagesUIState())
    val uiState: StateFlow<PackagesUIState> = _uiState.asStateFlow()
    var selectedPackage by mutableStateOf<Package?>(null)
        private set

    init {
        loadPackages()
    }

    private fun loadPackages() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val result = getPackagesUseCase()

            result.fold(
                onSuccess = { packages ->
                    _uiState.update { it.copy(isLoading = false, packages = packages) }
                },
                onFailure = { exception ->
                    _uiState.update { it.copy(isLoading = false, error = exception.message) }
                }
            )
        }
    }

    fun getPackageById(id: Int) {
        viewModelScope.launch {
            val result = getPackageByIdUseCase(id)
            result.onSuccess { paquete ->
                selectedPackage = paquete
            }
        }
    }

    fun clearSelectedPackage() {
        selectedPackage = null
    }

    fun createPackage(name: String, description: String, durationHours: Double, price: Double, includedElements: String, isActive: Boolean) {
        viewModelScope.launch {
            val nuevoPaquete = Package(
                id = 0,
                name = name,
                description = description,
                durationHours = durationHours,
                price = price,
                includedElements = includedElements,
                isActive = isActive
            )
            createPackageUseCase(nuevoPaquete)
            loadPackages()
        }
    }

    fun updatePackage(id: Int, name: String, description: String, durationHours: Double, price: Double, includedElements: String, isActive: Boolean) {
        viewModelScope.launch {
            val paqueteActualizado = Package(
                id = id,
                name = name,
                description = description,
                durationHours = durationHours,
                price = price,
                includedElements = includedElements,
                isActive = isActive
            )
            updatePackageUseCase(paqueteActualizado)
            loadPackages()
        }
    }

    fun deletePackage(id: Int) {
        viewModelScope.launch {
            deletePackageUseCase(id)
            loadPackages()
        }
    }
}