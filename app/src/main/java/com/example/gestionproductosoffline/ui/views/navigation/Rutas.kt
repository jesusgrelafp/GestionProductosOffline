package com.example.gestionproductosoffline.ui.views.navigation
/**
 * Rutas de navegación de la app.
 * Usa siempre estas constantes en el NavHost y al navegar: una errata
 * escrita a mano ("detale/3") hace que la app se cierre.
 */
object Rutas {
    const val HOME = "home"
    const val CART = "cart"

    // Nombre del argumento de la ruta del detalle
    const val ARG_ID = "id"

    // Plantilla para declarar el destino en el NavHost: {id} es el hueco del argumento
    const val DETALLE = "detalle/{$ARG_ID}"

    // Ruta real para navegar a un producto concreto: detalle(3) devuelve "detalle/3"
    fun detalle(id: Int) = "detalle/$id"
}