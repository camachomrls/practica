package com.camachomrls.myapplication.features.presentacion

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ContadorViewModel : ViewModel() {
    private val _count = MutableStateFlow(value = 0)
    val count:StateFlow<Int> = _count

    fun increment(){
        _count.value = _count.value + 1
    }
}