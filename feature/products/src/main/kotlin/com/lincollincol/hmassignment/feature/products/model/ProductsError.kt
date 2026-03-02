package com.lincollincol.hmassignment.feature.products.model

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.ui.graphics.vector.ImageVector
import com.lincollincol.hmassignment.core.ui.R

internal enum class ProductsError(
    val icon: ImageVector,
    @get:StringRes val message: Int
) {
    NETWORK(Icons.Default.Warning, R.string.message_no_internet_connection),
    REQUEST(Icons.Default.Build, R.string.message_unsuccessful_request),
    QUERY(Icons.Default.Search, R.string.message_no_results)
}