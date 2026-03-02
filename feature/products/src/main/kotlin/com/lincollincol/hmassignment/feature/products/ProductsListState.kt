package com.lincollincol.hmassignment.feature.products

import androidx.compose.runtime.Stable
import com.lincollincol.hmassignment.core.common.extensions.capitalized
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Stable
data class ProductsListState(
    val query: String? = null,
    val products: ImmutableList<ProductUiModel> = persistentListOf(),
    val currentPage: Int? = null,
    val nextPage: Int? = null,
    val totalPages: Int? = null,
    val totalResults: Int? = null,
    val isLoading: Boolean = false
) {

    private companion object {
        const val SCROLL_TO_TOP_THRESHOLD = 3
    }

    val canScrollToTop get() = currentPage != null && currentPage > SCROLL_TO_TOP_THRESHOLD

    val titleDisplayValue get() = String.format("%s %s",
        query.capitalized(),
        "(${totalResults})".takeIf { totalResults != null }
    ).takeIf { !query.isNullOrEmpty() }.orEmpty()

}