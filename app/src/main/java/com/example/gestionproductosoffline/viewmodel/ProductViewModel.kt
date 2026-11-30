package com.example.gestionproductosoffline.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.gestionproductosoffline.GestionProductosApplication
import com.example.gestionproductosoffline.data.CartItem
import com.example.gestionproductosoffline.data.Product
import com.example.gestionproductosoffline.data.ProductRepository
import com.example.gestionproductosoffline.model.ApiQueryState
import com.example.gestionproductosoffline.model.ProductsUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class ProductViewModel(
    private val productRepository: ProductRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(ProductsUiState())
    val uiState: StateFlow<ProductsUiState> = _uiState.asStateFlow()

    init {
        getProducts()
    }

    /**
     * Pide los productos a DummyJSON. Mientras llegan, el estado es LOADING;
     * si falla la red o el servidor responde con error, pasa a ERROR.
     * El carrito se conserva aunque se vuelva a cargar la lista.
     */
    fun getProducts() {
        viewModelScope.launch {
            _uiState.update { it.copy(apiQueryState = ApiQueryState.LOADING) }
            try {
                val response = productRepository.getProducts()
                _uiState.update {
                    it.copy(products = response.products, apiQueryState = ApiQueryState.SUCCESS)
                }
            } catch (e: IOException) {
                _uiState.update { it.copy(apiQueryState = ApiQueryState.ERROR) }
            } catch (e: HttpException) {
                _uiState.update { it.copy(apiQueryState = ApiQueryState.ERROR) }
            }
        }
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
                        image = product.thumbnail,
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

    companion object {
        /** Crea el ViewModel pasándole el repositorio del contenedor de la Application. */
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as GestionProductosApplication)
                ProductViewModel(productRepository = application.container.productRepository)
            }
        }
    }
}
