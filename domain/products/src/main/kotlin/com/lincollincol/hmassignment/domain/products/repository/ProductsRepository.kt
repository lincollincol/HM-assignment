package com.lincollincol.hmassignment.domain.products.repository

import com.lincollincol.hmassignment.domain.entity.Product

interface ProductsRepository {
    suspend fun getProducts(): List<Product>
}