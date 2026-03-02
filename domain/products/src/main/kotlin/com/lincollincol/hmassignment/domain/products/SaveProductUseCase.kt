package com.lincollincol.hmassignment.domain.products

import com.lincollincol.hmassignment.domain.entity.Product
import com.lincollincol.hmassignment.domain.entity.ProductSearchResult

interface SaveProductUseCase {
    suspend operator fun invoke(id: String)
}