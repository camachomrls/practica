package com.camachomrls.myapplication.features.Contador2.presentation.ViewModel

import androidx.lifecycle.ViewModel
import com.camachomrls.myapplication.features.Contador2.domain.GetContadorUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ContadorViewModel(
    private val getContadorUseCase: GetContadorUseCase
) : ViewModel(){
    private var _count = MutableStateFlow(0)
    var count = _count.asStateFlow()

    fun increment(){
        _count.value++
    }
}