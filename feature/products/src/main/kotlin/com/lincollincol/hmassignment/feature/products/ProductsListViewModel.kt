package com.lincollincol.hmassignment.feature.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.lincollincol.hmassignment.domain.entity.Product
import com.lincollincol.hmassignment.domain.products.GetProductsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class ProductsListViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductsListState())
    val uiState = _uiState.asStateFlow()

    init {
        loadProducts()
    }

    private fun loadProducts() = viewModelScope.launch {
        try {
            val products = getProductsUseCase()
                .map { ProductListUiModel(it, false) }
                .toPersistentList()
            _uiState.update { it.copy(products = products) }
        } catch (e: Exception) {

        }
    }

    fun saveProduct(id: String) {
        println(id)
    }

}