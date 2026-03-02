package com.lincollincol.hmassignment.data.model

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable

@InternalSerializationApi
@Serializable
internal data class SearchHitsApiModel(
    val productList: List<ProductApiModel>?,
    val numberOfHits: Int
)