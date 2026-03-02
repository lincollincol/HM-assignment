package com.lincollincol.hmassignment.domain.products.repository

import com.lincollincol.hmassignment.domain.entity.ProductSearchResult

interface ProductsRepository {
    suspend fun getProducts(page: Int): ProductSearchResult
    suspend fun saveProduct(id: String)
}