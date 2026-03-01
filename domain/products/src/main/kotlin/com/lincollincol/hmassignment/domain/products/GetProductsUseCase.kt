package com.lincollincol.hmassignment.domain.products

import com.lincollincol.hmassignment.domain.entity.Product

interface GetProductsUseCase {
    suspend operator fun invoke(): List<Product>
}