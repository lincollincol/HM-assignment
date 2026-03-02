package com.lincollincol.hmassignment.data.network

import com.lincollincol.hmassignment.data.model.SearchResponse
import com.lincollincol.hmassignment.data.model.ProductApiModel
import kotlinx.serialization.InternalSerializationApi
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

internal interface ProductsService {

    // sv_se
    // en_gb
    // en_us

    @OptIn(InternalSerializationApi::class)
    @GET("/search-services/v1/{locale}/search/resultpage?touchPoint=android")
    suspend fun getExchangeRate(
        @Path("locale") locale: String,
        @Query("query") query: String,
        @Query("page") page: Int
    ): SearchResponse
    // &query=jeans&page=1
}