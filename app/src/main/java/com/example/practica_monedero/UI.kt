package com.example.practica_monedero

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun IU(model: MyViewModel){

    val newName by model.saldo.collectAsState()
    var cantidad by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        ActualizaTexto(newName.toString())
        EntradaDinero(valor = cantidad) { cantidad = it }
        Boton(model, valor = cantidad)
        Boton2(model, valor = cantidad)
    }
}

@Composable
fun ActualizaTexto(newName: String?) {
    Text(text = "Dinero: $newName")
    Log.d("actualiza", "actualizo: $newName")

}

@Composable
fun Boton(model: MyViewModel, valor: String) {
    Button(onClick = { model.addDinero2(recibido = valor) }) {
        Text(text = "Añade un numero")
    }
}



@Composable
fun Boton2(model: MyViewModel, valor: String) {
    Button(onClick = { model.deleteDinero(recibido = valor) }) {
        Text(text = "Quitar dinero")
    }
}

@Composable
fun EntradaDinero(valor: String, onValorChange: (String) -> Unit) {
    TextField(
        value = valor,
        onValueChange = onValorChange,
        label = { Text("Cantidad") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )
}
