package com.lincollincol.hmassignment.data

import com.lincollincol.hmassignment.data.mapper.toDomain
import com.lincollincol.hmassignment.data.network.ProductsService
import com.lincollincol.hmassignment.domain.entity.Product
import com.lincollincol.hmassignment.domain.entity.ProductSearchResult
import com.lincollincol.hmassignment.domain.products.repository.ProductsRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import kotlinx.serialization.InternalSerializationApi
import okhttp3.Dispatcher
import javax.inject.Inject

internal class ProductsRepositoryImpl @Inject constructor(
    private val productsService: ProductsService,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) : ProductsRepository {

    // For test assignment purposes only
    private companion object {
        const val DEFAULT_LOCALE = "sv_se"
        const val DEFAULT_CATEGORY = "jeans"
    }

    // This is just improvised in memory runtime cache. Can later be replaced with Room or another
    // persistent disk storage solution (e.g. Realm, LruCache, etc.)
    private val searchResultsState = MutableStateFlow<List<ProductSearchResult>>(emptyList())

    @OptIn(InternalSerializationApi::class)
    override suspend fun getProducts(page: Int): ProductSearchResult = withContext(dispatcher) {
        getCachedResult(page) ?: productsService.getExchangeRate(
            locale = DEFAULT_LOCALE,
            query = DEFAULT_CATEGORY,
            page = page
        ).let { it.searchHits.toDomain(it.pagination, it.searchMeta).also(::cacheSearchResult) }
    }

    private fun getCachedResult(page: Int): ProductSearchResult? {
        return searchResultsState.value.firstOrNull { it.currentPage == page }
    }

    private fun cacheSearchResult(result: ProductSearchResult) {
        searchResultsState.update {
            if (it.isEmpty() || result.currentPage > it.last().currentPage) it + result
            else listOf(result)
        }
    }

    override suspend fun saveProduct(id: String) = withContext(dispatcher) {
        // Make a request to save product (add to favorite)
        // val response = productsService.saveProduct(id)
        // if (response.isSuccess) cache.update(id)
        // ---
        // Flow might be used here to combine with local products, to achieve reactive updates
    }

}