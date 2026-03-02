package com.lincollincol.hmassignment.domain.products

import com.lincollincol.hmassignment.domain.entity.Product
import com.lincollincol.hmassignment.domain.entity.ProductSearchResult
import com.lincollincol.hmassignment.domain.products.repository.ProductsRepository
import javax.inject.Inject

internal class SaveProductUseCaseImpl @Inject constructor(
    private val repository: ProductsRepository
) : SaveProductUseCase {
    override suspend fun invoke(id: String) {
        return repository.saveProduct(id)
    }
}