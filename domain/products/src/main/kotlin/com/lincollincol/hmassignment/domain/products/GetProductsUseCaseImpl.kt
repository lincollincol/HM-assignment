package com.lincollincol.hmassignment.domain.products

import com.lincollincol.hmassignment.domain.entity.Product
import com.lincollincol.hmassignment.domain.products.repository.ProductsRepository
import javax.inject.Inject

internal class GetProductsUseCaseImpl @Inject constructor(
    private val repository: ProductsRepository
) : GetProductsUseCase {
    override suspend fun invoke(): List<Product> {
        return repository.getProducts()
    }
}