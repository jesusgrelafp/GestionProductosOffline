package com.example.gestionproductosoffline.data

import com.example.gestionproductosoffline.network.ProductApiService

/**
 * De dónde salen los productos. El ViewModel solo conoce esta interfaz.
 */
interface ProductRepository {
    suspend fun getProducts(): ProductResponse
}

/**
 * Implementación que obtiene los productos de DummyJSON a través de Retrofit.
 */
class NetworkProductRepository(
    private val productApiService: ProductApiService
) : ProductRepository {
    override suspend fun getProducts(): ProductResponse =
        productApiService.getProducts(
            limit = 200,
            skip = 0,
            select = "id,title,description,category,stock,price,sku,availabilityStatus,images,thumbnail"
        )
}
