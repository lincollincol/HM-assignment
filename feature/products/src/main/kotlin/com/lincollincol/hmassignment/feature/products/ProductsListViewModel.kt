package com.lincollincol.hmassignment.feature.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lincollincol.hmassignment.core.common.exception.NoInternetException
import com.lincollincol.hmassignment.core.common.extensions.capitalized
import com.lincollincol.hmassignment.core.common.extensions.greater
import com.lincollincol.hmassignment.domain.products.GetProductsUseCase
import com.lincollincol.hmassignment.domain.products.SaveProductUseCase
import com.lincollincol.hmassignment.feature.products.model.ProductUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
internal class ProductsListViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,
    private val saveProductUseCase: SaveProductUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductsListState())
    val uiState = _uiState.asStateFlow()

    init {
        loadProducts()
    }

    fun loadMore() {
        val state = _uiState.value
        val lastPageReached = state.run {
            currentPage != null && totalPages != null && currentPage >= totalPages
        }
        if (!lastPageReached) loadProducts(state.nextPage)
    }

    private fun loadProducts(page: Int? = null) = viewModelScope.launch {
        try {
            _uiState.update { it.copy(isLoading = true) }
            val search = getProductsUseCase(page)
            val loadedProducts = search.products.map { ProductUiModel(it, false) }
            _uiState.update {
                val products = if (it.currentPage.greater(search.currentPage)) loadedProducts
                else it.products + loadedProducts
                it.copy(
                    query = search.query,
                    products = products.toPersistentList(),
                    currentPage = search.currentPage,
                    nextPage = search.nextPage,
                    totalPages = search.totalPages,
                    totalResults = search.totalResults
                )
            }
        } catch (e: Exception) {
            _uiState.update { it.copy(error = e) }
        } finally {
            _uiState.update { it.copy(isLoading = false) }
        }
    }

    fun scrollToTop() {
        loadProducts()
    }

    fun reloadProducts() {
        _uiState.update { it.copy(error = null) }
        loadProducts()
    }

    fun saveProduct(id: String) = viewModelScope.launch {
        try {
            saveProductUseCase(id)
        } catch (e: Exception) {
            // Handle action specific error
        }
    }

}