package com.example.gestionproductosoffline.model

import com.example.gestionproductosoffline.data.CartItem
import com.example.gestionproductosoffline.data.Product

/** Estado de la consulta a la API: cargando, correcta o con error. */
enum class ApiQueryState { LOADING, SUCCESS, ERROR }

data class ProductsUiState(
    val products: List<Product> = emptyList(),
    val cartItems: List<CartItem> = emptyList(),
    val apiQueryState: ApiQueryState = ApiQueryState.LOADING
)
