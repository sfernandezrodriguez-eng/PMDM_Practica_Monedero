package com.example.practica_monedero

enum class TipoCafe(
    val titulo: String,
    val precio: Double
) {
    CAFE(titulo = "Café", precio = 1.20),
    CAFE_CON_LECHE(titulo = "Café con leche", precio = 1.50),
    ESPRESSO("Espresso",12.5),
    AMERICANO(titulo = "Americano", precio = 1.40),
    CAPUCHINO(titulo = "Capuchino", precio = 1.80);

    fun precioFormateado(): String {
        val conDosDecimales = "%.2f".format(precio)
        val conComa = conDosDecimales.replace(".", ",")
        return "$conComa €"
    }
}
//saldo, cafes y tipos de datos(la mayoria)

object Monedero {
    var saldo = 0.0
}