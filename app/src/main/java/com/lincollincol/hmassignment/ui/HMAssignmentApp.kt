package com.lincollincol.hmassignment.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.lincollincol.hmassignment.feature.products.ProductsListRoute
import com.lincollincol.hmassignment.feature.products.ProductsListScreen
import com.lincollincol.hmassignment.core.navigation.Navigator
import com.lincollincol.hmassignment.core.navigation.ProductsList
import com.lincollincol.hmassignment.feature.products.productListEntry

@Composable
fun HMAssignmentApp() {
    val stack = rememberNavBackStack(ProductsList)
    val navigator = remember { Navigator(stack) }

    Surface(modifier = Modifier.fillMaxSize()) {
        NavDisplay(
            entryProvider = entryProvider {
                productListEntry(navigator)
                // profileFeatureEntry(navigator)
                // basketFeatureEntry(navigator)
                // settingsFeatureEntry(navigator)
                // etc.
            },
            backStack = stack,
            onBack = navigator::back
        )
    }
}