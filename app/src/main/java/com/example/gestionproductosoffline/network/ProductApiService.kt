package com.example.gestionproductosoffline.network

import com.example.gestionproductosoffline.data.ProductResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Peticiones a DummyJSON. Retrofit genera la implementación al ejecutar.
 */
interface ProductApiService {

    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int,
        @Query("skip") skip: Int,
        @Query("select") select: String
    ): ProductResponse
}
