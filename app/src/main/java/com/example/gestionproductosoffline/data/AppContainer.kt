package com.example.gestionproductosoffline.data

import com.example.gestionproductosoffline.network.ProductApiService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

/**
 * Contenedor de dependencias (inyección manual): crea Retrofit, el servicio y el repositorio.
 */
interface AppContainer {
    val productRepository: ProductRepository
}

class DefaultAppContainer : AppContainer {

    // URL completa de ejemplo:
    // https://dummyjson.com/products?limit=200&skip=0&select=id,title,description,category,stock,price,sku,availabilityStatus,images,thumbnail
    private val baseUrl = "https://dummyjson.com/"

    private val json = Json {
        ignoreUnknownKeys = true
    }

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    private val retrofitService: ProductApiService by lazy {
        retrofit.create(ProductApiService::class.java)
    }

    override val productRepository: ProductRepository by lazy {
        NetworkProductRepository(retrofitService)
    }
}
