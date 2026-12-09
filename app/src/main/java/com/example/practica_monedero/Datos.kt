package com.example.practica_monedero

enum class TipoCafe(
    val titulo: String,
    val codigo: Int,
    val precio: Double
) {
    CAFE(titulo = "Café", codigo = 1, precio = 1.20),
    CAFE_CON_LECHE(titulo = "Café con leche", codigo = 2, precio = 1.50),
    AMERICANO(titulo = "Americano", codigo = 3, precio = 1.40),
    CAPUCHINO(titulo = "Capuchino", codigo = 4, precio = 1.80);

    fun precioFormateado(): String {
        val conDosDecimales = "%.2f".format(precio)
        val conComa = conDosDecimales.replace(".", ",")
        return "$conComa €"
    }
}
//saldo, cafes y tipos de datos(la mayoria)

object Monedero {
    var saldo = 0.0f
    var entero = 0.0f

}