package com.example.gestionproductosoffline.data

/**
 * Línea del carrito. La imagen es ahora la URL de la miniatura del producto.
 */
data class CartItem(
    val id: Int,
    val title: String,
    val image: String = "",
    val price: Double,
    val quantity: Int = 1
)
