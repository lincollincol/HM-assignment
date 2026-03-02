package com.lincollincol.hmassignment.domain.products

import com.lincollincol.hmassignment.domain.entity.Product
import com.lincollincol.hmassignment.domain.entity.ProductSearchResult

interface GetProductsUseCase {
    suspend operator fun invoke(page: Int?): ProductSearchResult
}