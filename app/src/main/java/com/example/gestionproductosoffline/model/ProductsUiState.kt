package com.example.gestionproductosoffline.model
import com.example.gestionproductosoffline.data.CartItem
import com.example.gestionproductosoffline.data.Product

data class ProductsUiState (
    val products: List<Product> = emptyList(),
    val cartItems: List<CartItem> = emptyList()
)