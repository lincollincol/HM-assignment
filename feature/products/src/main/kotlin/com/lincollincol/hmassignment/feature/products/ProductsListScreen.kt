package com.lincollincol.hmassignment.feature.products

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.CollectionInfo
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.collectionInfo
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.invisibleToUser
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.lincollincol.hmassignment.core.ui.theme.HMAssignmentTheme
import kotlinx.collections.immutable.ImmutableList
import com.lincollincol.hmassignment.core.ui.R
import com.lincollincol.hmassignment.feature.products.model.ProductUiModel
import kotlinx.coroutines.launch

private const val LIST_COLUMNS = 2
private const val PREFETCH_THRESHOLD = 5

@Composable
fun ProductsListRoute(
    viewModel: ProductsListViewModel = hiltViewModel(),
    onProductClick: (String) -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    ProductsListScreen(
        state = state,
        onProductClick = onProductClick,
        onSaveClick = viewModel::saveProduct,
        onLoadMore = viewModel::loadMore,
        onReload = viewModel::reloadProducts,
        onScrollToTop = viewModel::scrollToTop
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductsListScreen(
    state: ProductsListState,
    onProductClick: (String) -> Unit,
    onSaveClick: (String) -> Unit,
    onLoadMore: () -> Unit,
    onScrollToTop: () -> Unit,
    onReload: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val gridState = rememberLazyGridState()
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = state.titleDisplayValue,
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            if (state.isLoading && state.products.isEmpty()) {
                CircularProgressIndicator()
            } else if (state.displayError != null) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .semantics(mergeDescendants = true) {},
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        modifier = Modifier.size(64.dp),
                        imageVector = state.displayError?.icon ?: Icons.Default.Info,
                        contentDescription = null
                    )
                    Text(
                        text = stringResource(
                            state.displayError?.message ?: R.string.message_something_went_wrong
                        ),
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center
                    )
                    TextButton(
                        onClick = onReload,
                    ) {
                        Text(stringResource(R.string.btn_try_again))
                    }
                }
            } else if (state.products.isNotEmpty()) {
                ProductsList(
                    modifier = Modifier.fillMaxSize(),
                    gridState = gridState,
                    products = state.products,
                    onProductClick = onProductClick,
                    onSaveClick = onSaveClick,
                    onLoadMore = onLoadMore
                )
            }
            if (state.canScrollToTop) {
                SmallFloatingActionButton(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp)
                        .semantics(mergeDescendants = true) {},
                    containerColor = Color.DarkGray,
                    contentColor = Color.LightGray,
                    onClick = {
                        scope.launch { gridState.animateScrollToItem(0) }
                        onScrollToTop()
                    },
                ) {
                    Icon(
                        modifier = Modifier.rotate(90F),
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.description_scroll_to_top)
                    )
                }
            }
        }
    }
}

@Composable
fun ProductsList(
    modifier: Modifier,
    gridState: LazyGridState,
    products: ImmutableList<ProductUiModel>,
    onProductClick: (String) -> Unit,
    onSaveClick: (String) -> Unit,
    onLoadMore: () -> Unit
) {
    // Most of the images seem to have the same size. Since we don't have image
    // metadata with size information, we can optimize it that way (by saving aspect ratio)
    var knownAspectRatio by remember { mutableStateOf<Float?>(null) }

    // Track visible items to trigger 'load more'
    val isNearBottom by remember {
        derivedStateOf {
            gridState.layoutInfo
            val lastVisible = gridState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            val totalItems = gridState.layoutInfo.totalItemsCount
            lastVisible >= totalItems - PREFETCH_THRESHOLD
        }
    }
    LaunchedEffect(isNearBottom) {
        if (isNearBottom) onLoadMore()
    }

    LazyVerticalGrid(
        modifier = modifier.semantics {
            collectionInfo = CollectionInfo(
                rowCount = products.count() / LIST_COLUMNS,
                columnCount = LIST_COLUMNS
            )
        },
        columns = GridCells.Fixed(LIST_COLUMNS),
        state = gridState
    ) {
        items(
            items = products,
            key = { it.product.id }
        ) {
            ProductItem(
                model = it,
                knownAspectRatio = knownAspectRatio,
                onAspectRatioResolved = { ratio ->
                    if (knownAspectRatio == null) {
                        knownAspectRatio = ratio
                    }
                },
                onProductClick = onProductClick,
                onSaveClick = onSaveClick
            )
        }
    }
}

@Composable
fun ProductItem(
    modifier: Modifier = Modifier,
    model: ProductUiModel,
    knownAspectRatio: Float?,
    onAspectRatioResolved: (Float) -> Unit,
    onProductClick: (String) -> Unit,
    onSaveClick: (String) -> Unit
) {
    val colorsDescription = stringResource(
        R.string.description_available_colors,
        model.totalColorsCount
    )
    val savedDescription = stringResource(R.string.description_product_saved)
    val notSavedDescription = stringResource(R.string.description_product_not_saved)
    val saveProductDescription = stringResource(R.string.btn_save_product)
    Surface(
        onClick = { onProductClick(model.product.id) }
    ) {
        Column(
            modifier = Modifier
                .padding(bottom = 24.dp)
                .then(modifier)
        ) {
            Box(
                modifier = Modifier.fillMaxWidth()
                    .let { if (knownAspectRatio != null) it.aspectRatio(knownAspectRatio) else it }
                    .semantics(mergeDescendants = false) {}
            ) {
                AsyncImage(
                    modifier = Modifier.fillMaxSize(),
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(model.product.url)
                        .crossfade(true)
                        .build(),
                    placeholder = ColorPainter(Color.LightGray),
                    contentDescription = stringResource(
                        R.string.description_product_image,
                        model.product.productName
                    ),
                    onSuccess = { state ->
                        if (knownAspectRatio == null) {
                            val size = state.painter.intrinsicSize
                            if (size.width > 0 && size.height > 0) {
                                onAspectRatioResolved(size.width / size.height)
                            }
                        }
                    }
                )
                IconButton(
                    modifier = Modifier.align(Alignment.TopEnd).semantics {
                        contentDescription = saveProductDescription
                        stateDescription = if (model.isSaved) savedDescription else notSavedDescription
                    },
                    onClick = { onSaveClick(model.product.id) }
                ) {
                    Icon(
                        modifier = Modifier.size(16.dp).semantics { invisibleToUser() },
                        imageVector = if (model.isSaved) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = null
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
                    modifier = Modifier.semantics(mergeDescendants = true) {
                        contentDescription = colorsDescription
                    },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    model.colors.forEach {
                        Box(
                            modifier = Modifier
                                .padding(1.dp)
                                .size(8.dp)
                                .background(it)
                                .border(width = 1.dp, color = Color.Black)
                                .semantics { hideFromAccessibility() }
                        )
                    }
                    Text(
                        modifier = Modifier.padding(start = 4.dp)
                            .semantics { hideFromAccessibility() },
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
            model = ProductUiModel.preview(isSaved = true),
            knownAspectRatio = null,
            onAspectRatioResolved = {},
            onProductClick = {},
            onSaveClick = {}
        )
    }
}