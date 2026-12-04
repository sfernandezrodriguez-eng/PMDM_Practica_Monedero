package com.example.practica_monedero

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlin.random.Random

class MyViewModel : ViewModel() {
    val saldo: MutableStateFlow<Int> = MutableStateFlow(0)
    var entero = 0

    fun deleteDinero(recibido: String) {
        val cantidad = recibido.toIntOrNull() ?: return
        entero -= cantidad
        saldo.value = entero
        Log.d("actualiza", saldo.value?.toString() ?: "null")
    }

    fun addDinero2(recibido: String) {
        val cantidad = recibido.toIntOrNull() ?: return
        entero += cantidad
        saldo.value = entero
        Log.d("actualiza", saldo.value.toString())
    }
}