package com.lincollincol.hmassignment.feature.products

import com.lincollincol.hmassignment.core.common.exception.NoInternetException
import com.lincollincol.hmassignment.domain.entity.Product
import com.lincollincol.hmassignment.domain.entity.ProductSearchResult
import com.lincollincol.hmassignment.domain.products.GetProductsUseCase
import com.lincollincol.hmassignment.domain.products.SaveProductUseCase
import io.mockk.coEvery
import io.mockk.coJustRun
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ProductsListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getProductsUseCase: GetProductsUseCase = mockk()
    private val saveProductUseCase: SaveProductUseCase = mockk()

    private fun createViewModel() = ProductsListViewModel(
        getProductsUseCase = getProductsUseCase,
        saveProductUseCase = saveProductUseCase
    )

    private fun searchResult(
        page: Int = 1,
        nextPage: Int = 2,
        totalPages: Int = 5,
        productCount: Int = 1
    ) = ProductSearchResult(
        query = "jeans",
        currentPage = page,
        nextPage = nextPage,
        totalPages = totalPages,
        totalResults = 100,
        products = List(productCount) {
            Product("$it", "Jeans", "", "H&M", "50 kr.", emptyList())
        }
    )

    @Test
    fun `initial load populates state with products on success`() = runTest {
        coEvery { getProductsUseCase(null) } returns searchResult()

        val viewModel = createViewModel()

        with(viewModel.uiState.value) {
            assertFalse(isLoading)
            assertEquals(1, currentPage)
            assertEquals(2, nextPage)
            assertEquals(5, totalPages)
            assertEquals(100, totalResults)
            assertEquals("jeans", query)
            assertEquals(1, products.size)
            assertNull(error)
        }
    }

    @Test
    fun `initial load sets error state on exception`() = runTest {
        val exception = RuntimeException("Network error")
        coEvery { getProductsUseCase(null) } throws exception

        val viewModel = createViewModel()

        with(viewModel.uiState.value) {
            assertFalse(isLoading)
            assertEquals(exception, error)
            assertTrue(products.isEmpty())
        }
    }

    @Test
    fun `initial load sets error state for NoInternetException`() = runTest {
        coEvery { getProductsUseCase(null) } throws NoInternetException()

        val viewModel = createViewModel()

        assertNotNull(viewModel.uiState.value.error)
        assertTrue(viewModel.uiState.value.error is NoInternetException)
    }

    @Test
    fun `loadMore fetches next page and appends products`() = runTest {
        coEvery { getProductsUseCase(null) } returns searchResult(page = 1, nextPage = 2)
        coEvery { getProductsUseCase(2) } returns searchResult(page = 2, nextPage = 3)

        val viewModel = createViewModel()
        viewModel.loadMore()

        assertEquals(2, viewModel.uiState.value.currentPage)
        assertEquals(2, viewModel.uiState.value.products.size)
        coVerify(exactly = 1) { getProductsUseCase(null) }
        coVerify(exactly = 1) { getProductsUseCase(2) }
    }

    @Test
    fun `loadMore does not fetch when already at last page`() = runTest {
        coEvery { getProductsUseCase(null) } returns searchResult(page = 3, nextPage = 3, totalPages = 3)
        val viewModel = createViewModel()
        viewModel.loadMore()
        coVerify(exactly = 1) { getProductsUseCase(null) }
    }

    @Test
    fun `loadMore does not fetch when initial load failed`() = runTest {
        coEvery { getProductsUseCase(null) } throws RuntimeException()
        val viewModel = createViewModel()
        viewModel.loadMore()
        coVerify(exactly = 2) { getProductsUseCase(null) }
    }

    @Test
    fun `scrollToTop reloads from page 1 and replaces products`() = runTest {
        coEvery { getProductsUseCase(null) } returns searchResult(page = 1, nextPage = 2)
        coEvery { getProductsUseCase(2) } returns searchResult(page = 2, nextPage = 3, productCount = 2)

        val viewModel = createViewModel()
        viewModel.loadMore()
        viewModel.scrollToTop()

        assertEquals(1, viewModel.uiState.value.currentPage)
        assertEquals(1, viewModel.uiState.value.products.size)
        coVerify(exactly = 2) { getProductsUseCase(null) }
    }

    @Test
    fun `reloadProducts clears error and loads products`() = runTest {
        coEvery { getProductsUseCase(null) } throws RuntimeException("fail") andThen searchResult()

        val viewModel = createViewModel()
        assertNotNull(viewModel.uiState.value.error)

        viewModel.reloadProducts()

        assertNull(viewModel.uiState.value.error)
        assertEquals(1, viewModel.uiState.value.products.size)
    }

    @Test
    fun `saveProduct delegates to use case with correct id`() = runTest {
        coEvery { getProductsUseCase(null) } returns searchResult()
        coJustRun { saveProductUseCase(any()) }

        val viewModel = createViewModel()
        viewModel.saveProduct("123")

        coVerify(exactly = 1) { saveProductUseCase("123") }
    }

    @Test
    fun `saveProduct does not propagate error to ui state`() = runTest {
        coEvery { getProductsUseCase(null) } returns searchResult()
        coEvery { saveProductUseCase(any()) } throws RuntimeException("save failed")

        val viewModel = createViewModel()
        viewModel.saveProduct("123")

        assertNull(viewModel.uiState.value.error)
    }

}