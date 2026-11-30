package com.example.gestionproductosoffline.data

import kotlinx.serialization.Serializable

/**
 * Producto tal como llega en el JSON de DummyJSON.
 * Solo se declaran los campos que usa la app; el resto se ignora (ignoreUnknownKeys).
 */
@Serializable
data class Product(
    val id: Int,
    val title: String,
    val description: String = "",
    val category: String = "",
    val stock: Int = 0,
    val price: Double = 0.0,
    val sku: String = "",
    val availabilityStatus: String = "",
    val images: List<String> = emptyList(),
    val thumbnail: String = ""
)
