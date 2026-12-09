package com.example.practica_monedero

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class MyViewModel : ViewModel() {
    val saldo: MutableStateFlow<Double> = MutableStateFlow(0.0)

    fun deleteDinero(recibido: String) {
        val cantidad = recibido.toFloatOrNull() ?: return
        Monedero.entero -= cantidad
        Monedero.saldo = Monedero.entero
        Log.d("actualiza", Monedero.saldo.toString())
    }

    fun addDinero2(recibido: String) {
        val cantidad = recibido.toFloatOrNull() ?: return
        Monedero.entero += cantidad
        Monedero.saldo = Monedero.entero
        Log.d("actualiza", Monedero.saldo.toString())
    }
}