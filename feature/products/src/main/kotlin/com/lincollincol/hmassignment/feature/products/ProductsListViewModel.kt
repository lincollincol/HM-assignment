package com.lincollincol.hmassignment.feature.products

import androidx.lifecycle.ViewModel
import com.lincollincol.hmassignment.domain.entity.Product
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

class ProductsListViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProductsListState())
    val uiState = _uiState.asStateFlow()

    init {
        val products = List(20) {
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
        _uiState.update { it.copy(products = products.map { ProductListUiModel(it, false) }.toPersistentList()) }
    }

    fun saveProduct(id: String) {
        println(id)
    }

}