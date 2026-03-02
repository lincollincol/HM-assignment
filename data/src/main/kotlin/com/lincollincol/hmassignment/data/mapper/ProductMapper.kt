package com.lincollincol.hmassignment.data.mapper

import com.lincollincol.hmassignment.data.model.ProductApiModel
import com.lincollincol.hmassignment.data.model.SearchHitsApiModel
import com.lincollincol.hmassignment.data.model.SearchResponse
import com.lincollincol.hmassignment.domain.entity.Product
import com.lincollincol.hmassignment.domain.entity.ProductSearchResult
import kotlinx.serialization.InternalSerializationApi
import kotlin.collections.orEmpty

@OptIn(InternalSerializationApi::class)
internal fun ProductApiModel.toDomain() = Product(
    id = id.orEmpty(),
    productName = productName.orEmpty(),
    imageUrl = images?.firstOrNull()?.url.orEmpty(),
    brandName = brandName.orEmpty(),
    formattedPrices = prices?.minBy { it.price }?.formattedPrice.orEmpty(),
    colors = swatches?.map {
        Product.Color(it.colorName.orEmpty(), it.colorCode.orEmpty())
    }.orEmpty()
)

@OptIn(InternalSerializationApi::class)
internal fun SearchHitsApiModel.toDomain(
    pagination: SearchResponse.Pagination,
    meta: SearchResponse.Meta
) = ProductSearchResult(
    query = meta.query,
    currentPage = pagination.currentPage,
    nextPage = pagination.nextPageNum,
    totalPages = pagination.totalPages,
    totalResults = numberOfHits,
    products = productList?.map(ProductApiModel::toDomain).orEmpty()
)