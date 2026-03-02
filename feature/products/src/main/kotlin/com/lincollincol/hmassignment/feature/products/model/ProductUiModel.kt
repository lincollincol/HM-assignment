package com.lincollincol.hmassignment.feature.products.model

import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.Color
import androidx.core.graphics.toColorInt
import com.lincollincol.hmassignment.domain.entity.Product
import java.util.UUID

@Stable
internal data class ProductUiModel(
    val product: Product,
    val isSaved: Boolean
) {
    companion object {
        private const val VISIBLE_COLORS = 4

        fun preview(isSaved: Boolean) = ProductUiModel(
            Product(
                UUID.randomUUID().toString(),
                "Jeans",
                "",
                "H&M",
                "$100",
                emptyList()
            ),
            isSaved
        )
    }

    val colors get() = product.colors
        .map { Color("#${it.hex.removePrefix("#")}".toColorInt()) }
        .take(VISIBLE_COLORS)

    val extraColorsCount get() = (product.colors.size - VISIBLE_COLORS)
        .takeIf { it > 0 }
        ?.let { "+$it" }
        .orEmpty()

    val totalColorsCount get() = product.colors.count()

}