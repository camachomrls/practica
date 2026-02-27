package com.camachomrls.myapplication.features.Contador2.presentation.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.camachomrls.myapplication.features.Contador2.domain.GetContadorUseCase

class ContadorViewModelFactory(
    private val getContadorUseCase : GetContadorUseCase
) : ViewModelProvider.Factory{

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ContadorViewModel::class.java)){
            return ContadorViewModel(getContadorUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}