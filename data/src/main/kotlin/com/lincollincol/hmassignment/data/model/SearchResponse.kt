package com.lincollincol.hmassignment.data.model

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable

@InternalSerializationApi
@Serializable
internal data class SearchResponse(
    val pagination: Pagination,
    val searchHits: SearchHitsApiModel,
    val searchMeta: Meta,
) {
    @Serializable
    data class Pagination(
        val currentPage: Int,
        val nextPageNum: Int,
        val totalPages: Int
    )

    @Serializable
    data class Meta(val query: String?)
}