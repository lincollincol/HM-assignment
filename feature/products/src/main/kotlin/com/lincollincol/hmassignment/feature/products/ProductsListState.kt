package com.lincollincol.hmassignment.feature.products

import androidx.compose.runtime.Stable
import com.lincollincol.hmassignment.core.common.exception.NoInternetException
import com.lincollincol.hmassignment.core.common.extensions.capitalized
import com.lincollincol.hmassignment.feature.products.model.ProductUiModel
import com.lincollincol.hmassignment.feature.products.model.ProductsError
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import java.net.UnknownHostException

@Stable
internal data class ProductsListState(
    val query: String? = null,
    val products: ImmutableList<ProductUiModel> = persistentListOf(),
    val currentPage: Int? = null,
    val nextPage: Int? = null,
    val totalPages: Int? = null,
    val totalResults: Int? = null,
    val isLoading: Boolean = false,
    val error: Exception? = null,
) {

    private companion object {
        const val SCROLL_TO_TOP_THRESHOLD = 3
    }

    val canScrollToTop get() = currentPage != null && currentPage > SCROLL_TO_TOP_THRESHOLD

    val titleDisplayValue get() = String.format("%s %s",
        query.capitalized(),
        "(${totalResults})".takeIf { totalResults != null }
    ).takeIf { !query.isNullOrEmpty() }.orEmpty()

    // Simple display wrapper over error
    val displayError get(): ProductsError? = when {
        error is NoInternetException -> ProductsError.NETWORK
        error is UnknownHostException || error?.message?.contains("HTTP") == true ->
            ProductsError.REQUEST
        !isLoading && products.isEmpty() -> ProductsError.QUERY
        else -> null
    }

}