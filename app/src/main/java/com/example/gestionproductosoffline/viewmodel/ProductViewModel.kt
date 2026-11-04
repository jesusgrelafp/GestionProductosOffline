package com.example.gestionproductosoffline.viewmodel

import androidx.lifecycle.ViewModel
import com.example.gestionproductosoffline.data.CartItem
import com.example.gestionproductosoffline.data.DataSource
import com.example.gestionproductosoffline.data.Product
import com.example.gestionproductosoffline.model.ProductsUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProductViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProductsUiState())
    val uiState: StateFlow<ProductsUiState> = _uiState.asStateFlow()

    init {
        _uiState.value = ProductsUiState(products = DataSource.products)
    }

    fun getProductById(id: Int): Product {
        return _uiState.value.products.firstOrNull { it.id == id }
            ?: Product(id = id, title = "Producto no encontrado")
    }

    fun addToCart(product: Product, quantity: Int) {
        _uiState.update { estado ->
            val nuevaListaCartItems =
                if (estado.cartItems.any { it.id == product.id }) {
                    // El producto ya está en el carrito: se suma la cantidad
                    estado.cartItems.map {
                        if (it.id == product.id) it.copy(quantity = it.quantity + quantity) else it
                    }
                } else {
                    // Producto nuevo en el carrito
                    val nuevoCartItem = CartItem(
                        id = product.id,
                        title = product.title,
                        image = product.image,
                        price = product.price,
                        quantity = quantity
                    )
                    estado.cartItems + nuevoCartItem
                }
            estado.copy(cartItems = nuevaListaCartItems)
        }
    }

    fun removeFromCart(id: Int) {
        _uiState.update { estado ->
            estado.copy(cartItems = estado.cartItems.filter { it.id != id })
        }
    }
}
