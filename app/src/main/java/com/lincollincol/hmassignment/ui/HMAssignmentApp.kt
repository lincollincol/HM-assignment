package com.lincollincol.hmassignment.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.lincollincol.hmassignment.feature.products.ProductsListRoute
import com.lincollincol.hmassignment.feature.products.ProductsListScreen


@Composable
fun HMAssignmentApp() {
    Surface(modifier = Modifier.fillMaxSize()) {
        ProductsListRoute(onProductClick = {}, onFavoritesClick = {})
    }
}