package com.example.practica_monedero

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun UI(model: MyViewModel) {

    val saldo by model.saldo.collectAsState()
    var cantidad by remember { mutableStateOf("") }
    var cafeSeleccionado by remember { mutableStateOf<TipoCafe?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        for (cafe in TipoCafe.entries) {
            CuadradoCafe(
                cafe = cafe,
                seleccionado = cafeSeleccionado == cafe,
                onClick = { cafeSeleccionado = cafe }
            )
        }

        ActualizaTexto(saldo.toString())
        EntradaDinero(valor = cantidad) { cantidad = it }
        Boton(model, valor = cantidad)
        Boton2(model, valor = cantidad)
        Boton3(model, cafe = cafeSeleccionado)
    }
}

@Composable
fun ActualizaTexto(saldo: String?) {
    Text(text = "Dinero: $saldo")
    Log.d("actualiza", "actualizo: $saldo")
}

@Composable
fun Boton(model: MyViewModel, valor: String) {
    Button(onClick = { model.addDinero(recibido = valor) }) {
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
fun Boton3(model: MyViewModel, cafe: TipoCafe?) {
    Button(
        onClick = {
            if (cafe != null) {
                model.comprarCafe(cafe)
            }
        }
    ) {
        Text(text = "Comprar café")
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

@Composable
fun CuadradoCafe(
    cafe: TipoCafe,
    seleccionado: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (seleccionado) Color(0xFF2D4168) else Color(0xFF435B8A),
            contentColor = Color.White
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = cafe.titulo, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "${cafe.codigo}", fontSize = 24.sp)
                Text(text = cafe.precioFormateado(), fontSize = 18.sp)
            }
        }
    }
}