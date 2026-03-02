package com.lincollincol.hmassignment.domain.products

import com.lincollincol.hmassignment.domain.entity.Product
import com.lincollincol.hmassignment.domain.entity.ProductSearchResult
import com.lincollincol.hmassignment.domain.products.repository.ProductsRepository
import javax.inject.Inject

internal class GetProductsUseCaseImpl @Inject constructor(
    private val repository: ProductsRepository
) : GetProductsUseCase {
    private companion object {
        const val INITIAL_PAGE = 1
    }
    override suspend fun invoke(page: Int?): ProductSearchResult {
        return repository.getProducts(page ?: INITIAL_PAGE)
    }
}