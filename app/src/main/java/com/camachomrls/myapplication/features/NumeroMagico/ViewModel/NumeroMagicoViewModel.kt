package com.camachomrls.myapplication.features.NumeroMagico.ViewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.abs

class NumeroMagicoViewModel : ViewModel() {
    private var numeroMagico = (1..10).random()
    private val _numeroMostrado = MutableStateFlow("?")
    val numeroMostrado: StateFlow<String> = _numeroMostrado.asStateFlow()
    private val _vidas = MutableStateFlow(5)
    //No lleva StateFlow<Int>, solo debe tener asStateFlow
    val vidas: StateFlow<Int> = _vidas.asStateFlow()

    private var _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje.asStateFlow()

    fun adivinarNumero(numero: Int) {
        if (_vidas.value <= 0 || _numeroMostrado.value != "?") return

        if (numero == numeroMagico) {
            _mensaje.value = "¡Ganaste, el número era $numeroMagico!"
            _numeroMostrado.value = numeroMagico.toString()
        } else {
            _vidas.value -= 1
            if (_vidas.value > 0) {
                val diferencia = numero - numeroMagico
                _mensaje.value = when {
                    diferencia > 5 -> "¡Muy alto! Estás lejos."
                    diferencia in 1..5 -> "Un poco alto, ¡estás cerca!"
                    diferencia < -5 -> "¡Muy bajo! Estás lejos."
                    else -> "Un poco bajo, ¡estás cerca!"
                }
            } else {
                _mensaje.value = "Perdiste, el número era: $numeroMagico"
                _numeroMostrado.value = numeroMagico.toString()
            }
        }
    }

    fun reiniciar() {
        numeroMagico = (1..10).random()
        _vidas.value = 5
        _mensaje.value = ""
        _numeroMostrado.value = "?"
    }
}