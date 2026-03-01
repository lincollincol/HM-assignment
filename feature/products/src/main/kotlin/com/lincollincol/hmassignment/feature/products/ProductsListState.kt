package com.lincollincol.hmassignment.feature.products

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Stable
data class ProductsListState(
    val products: ImmutableList<ProductListUiModel> = persistentListOf()
)