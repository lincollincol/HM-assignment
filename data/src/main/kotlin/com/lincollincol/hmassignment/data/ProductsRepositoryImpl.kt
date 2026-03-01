package com.lincollincol.hmassignment.data

import com.lincollincol.hmassignment.domain.entity.Product
import com.lincollincol.hmassignment.domain.products.repository.ProductsRepository
import javax.inject.Inject
import kotlin.random.Random

internal class ProductsRepositoryImpl @Inject constructor() : ProductsRepository {

    override suspend fun getProducts(): List<Product> {
        return List(20) {
            Product(
                id = "$it",
                productName = "Product $it",
                url = "",
                brandName = "H&M",
                formattedPrices = "${Random.nextInt(10, 30)} kr.",
                colors = listOf(
                    Product.Color("", "#2E3036"),
                    Product.Color("", "#ACAAAD"),
                    Product.Color("", "#3E64A7"),
                    Product.Color("", "#706C6F"),
                    Product.Color("", "#000000"),
                )
            )
        }
    }

}