package com.example.practica_monedero

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class MyViewModel : ViewModel() {
    val saldo = MutableStateFlow(0.0)

    fun addDinero(recibido: String) {
        val cantidad = recibido.replace(",", ".").toDoubleOrNull() ?: return
        if (cantidad <= 0.0) return
        saldo.value += cantidad
        Monedero.saldo = saldo.value
        Log.d("actualiza", saldo.value.toString())
    }

    fun deleteDinero(recibido: String) {
        val cantidad = recibido.replace(",", ".").toDoubleOrNull() ?: return
        if (cantidad <= 0.0) return
        if (saldo.value - cantidad < 0.0) {
            Log.d("actualiza", "No puedes quitar más dinero del saldo disponible")
            return
        }
        saldo.value -= cantidad
        Monedero.saldo = saldo.value
        Log.d("actualiza", saldo.value.toString())
    }

    fun comprarCafe(cafe: TipoCafe) {
        if (saldo.value >= cafe.precio) {
            saldo.value -= cafe.precio
            Monedero.saldo = saldo.value
            Log.d("actualiza", "Comprado ${cafe.titulo}. Saldo: ${saldo.value}")
        } else {
            Log.d("actualiza", "Saldo insuficiente para ${cafe.titulo}")
        }
    }


}