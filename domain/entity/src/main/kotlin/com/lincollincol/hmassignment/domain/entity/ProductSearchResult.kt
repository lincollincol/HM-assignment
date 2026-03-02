package com.lincollincol.hmassignment.domain.entity

data class ProductSearchResult(
    val query: String?,
    val currentPage: Int,
    val nextPage: Int,
    val totalPages: Int,
    val totalResults: Int,
    val products: List<Product>
    // Can be extended with sort & facets
)