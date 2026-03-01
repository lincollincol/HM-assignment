package com.lincollincol.hmassignment.feature.products

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.lincollincol.hmassignment.core.ui.extensions.generatePastelColor
import com.lincollincol.hmassignment.core.ui.theme.HMAssignmentTheme
import kotlinx.collections.immutable.ImmutableList
import com.lincollincol.hmassignment.core.ui.R

private const val LIST_COLUMNS = 2
private const val VISIBLE_COLORS = 4

@Composable
fun ProductsListRoute(
    viewModel: ProductsListViewModel = hiltViewModel(),
    onProductClick: (String) -> Unit,
    onFavoritesClick: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    ProductsListScreen(
        state = state,
        onSaveClick = viewModel::saveProduct,
        onProductClick = onProductClick,
        onFavoritesClick = onFavoritesClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductsListScreen(
    state: ProductsListState,
    onProductClick: (String) -> Unit,
    onSaveClick: (String) -> Unit,
    onFavoritesClick: () -> Unit,
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Jeans",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                actions = {
                    IconButton(onClick = onFavoritesClick) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = stringResource(R.string.btn_view_saved_products)
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            if (state.products.isNotEmpty()) {
                ProductsList(
                    modifier = Modifier.fillMaxSize(),
                    products = state.products,
                    onProductClick = onProductClick,
                    onSaveClick = onSaveClick
                )
            } else {
                Text(
                    modifier = Modifier.align(Alignment.Center),
                    text = "No results"
                )
            }
        }
    }
}

@Composable
fun ProductsList(
    modifier: Modifier,
    products: ImmutableList<ProductListUiModel>,
    onProductClick: (String) -> Unit,
    onSaveClick: (String) -> Unit
) {
    LazyVerticalGrid(
        modifier = modifier,
        columns = GridCells.Fixed(LIST_COLUMNS)
    ) {
        items(items = products) {
            ProductItem(
                model = it,
                onProductClick = onProductClick,
                onSaveClick = onSaveClick
            )
        }
    }
}

@Composable
fun ProductItem(
    modifier: Modifier = Modifier,
    model: ProductListUiModel,
    onProductClick: (String) -> Unit,
    onSaveClick: (String) -> Unit
) {
    Surface(
        onClick = { onProductClick(model.product.id) }
    ) {
        Column(
            modifier = Modifier
                .padding(bottom = 24.dp)
                .then(modifier)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(256.dp)
                    .background(Color(generatePastelColor()))
            ) {
                IconButton(
                    modifier = Modifier.align(Alignment.TopEnd),
                    onClick = { onSaveClick(model.product.id) }
                ) {
                    Icon(
                        modifier = Modifier.size(16.dp),
                        imageVector = if (model.isSaved) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = stringResource(R.string.btn_save_product)
                    )
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp, horizontal = 16.dp)
            ) {
                Text(
                    text = model.product.brandName,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    modifier = Modifier.padding(top = 4.dp),
                    text = model.product.productName.uppercase(),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    modifier = Modifier.padding(bottom = 4.dp),
                    text = model.product.formattedPrices,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    model.colors.onEach {
                        Box(
                            modifier = Modifier
                                .padding(1.dp)
                                .size(8.dp)
                                .background(it)
                                .border(width = 1.dp, color = Color.Black)
                        )
                    }
                    Text(
                        modifier = Modifier.padding(start = 4.dp),
                        text = model.extraColorsCount,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}


@Preview
@Composable
private fun ProductItemPreview() {
    HMAssignmentTheme {
        ProductItem(
            model = ProductListUiModel.preview(isSaved = true),
            onProductClick = {},
            onSaveClick = {}
        )
    }
}