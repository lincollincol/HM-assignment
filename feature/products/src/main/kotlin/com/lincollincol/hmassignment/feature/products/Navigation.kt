package com.lincollincol.hmassignment.feature.products

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.lincollincol.hmassignment.core.navigation.Navigator
import com.lincollincol.hmassignment.core.navigation.ProductsList

fun EntryProviderScope<NavKey>.productListEntry(navigator: Navigator) {
    entry<ProductsList> {
        ProductsListRoute(
            onProductClick = {},
            onFavoritesClick = {}
        )
    }
}