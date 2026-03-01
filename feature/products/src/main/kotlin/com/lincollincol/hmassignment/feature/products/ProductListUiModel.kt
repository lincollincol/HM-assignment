package com.lincollincol.hmassignment.feature.products

import androidx.compose.runtime.Stable
import com.lincollincol.hmassignment.domain.entity.Product

@Stable
data class ProductListUiModel(
    val product: Product,
    val isSaved: Boolean
) {
    companion object {
        fun preview(isSaved: Boolean) = ProductListUiModel(
            Product("", "Test", "", "H&M", "12 kr.", emptyList()),
            isSaved
        )
    }
}