package com.camachomrls.myapplication.features.Ahorcardo.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AhorcadoViewModel : ViewModel() {
    private val palabraOculta = "ANDROID"
    private val _palabraMostrada = MutableStateFlow(generarGuiones(palabraOculta.length))
    val palabraMostrada: StateFlow<String> = _palabraMostrada.asStateFlow()
    private val _vidas = MutableStateFlow(6)
    val vidas: StateFlow<Int> = _vidas.asStateFlow()
    private val _mensaje = MutableStateFlow("")
    val mensaje: StateFlow<String> = _mensaje.asStateFlow()
    private val letrasDescubiertas = BooleanArray(palabraOculta.length) { false }

    private fun generarGuiones(largo: Int): String {
        var guiones = ""
        for (i in 0 until largo) {
            guiones += "_ "
        }
        return guiones.trim()
    }

    fun adivinarLetra(letra: Char) {
        if (_vidas.value <= 0 || _mensaje.value.isNotEmpty()) return

        val letraMayuscula = letra.uppercaseChar()
        var acerto = false

        for (i in 0 until palabraOculta.length) {
            if (palabraOculta[i] == letraMayuscula) {
                letrasDescubiertas[i] = true
                acerto = true
            }
        }

        if (acerto) {
            actualizarPalabraPantalla()
            verificarVictoria()
        } else {
            _vidas.value -= 1
            if (_vidas.value == 0) {
                _mensaje.value = "Perdiste, la palabra era: $palabraOculta"
            }
        }
    }

    private fun actualizarPalabraPantalla() {
        var nuevaCadena = ""
        for (i in 0 until palabraOculta.length) {
            if (letrasDescubiertas[i]) {
                nuevaCadena += "${palabraOculta[i]} "
            } else {
                nuevaCadena += "_ "
            }
        }
        _palabraMostrada.value = nuevaCadena.trim()
    }

    private fun verificarVictoria() {
        var todasDescubiertas = true
        for (descubierta in letrasDescubiertas) {
            if (!descubierta) {
                todasDescubiertas = false
                break
            }
        }

        if (todasDescubiertas) {
            _mensaje.value = "you win, perfect"
        }
    }

    fun reiniciar() {
        _vidas.value = 6
        _mensaje.value = ""
        for (i in 0 until letrasDescubiertas.size) {
            letrasDescubiertas[i] = false
        }
        _palabraMostrada.value = generarGuiones(palabraOculta.length)
    }
}