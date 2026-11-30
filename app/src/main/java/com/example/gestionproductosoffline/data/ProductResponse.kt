package com.example.gestionproductosoffline.data

import kotlinx.serialization.Serializable

/**
 * Respuesta de GET products: la lista viene dentro de un objeto junto con los datos de paginación.
 */
@Serializable
data class ProductResponse(
    val products: List<Product>,
    val total: Int,
    val skip: Int,
    val limit: Int
)
