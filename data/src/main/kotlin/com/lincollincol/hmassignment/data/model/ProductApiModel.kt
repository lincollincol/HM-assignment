package com.lincollincol.hmassignment.data.model

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable

@InternalSerializationApi
@Serializable
internal data class ProductApiModel(
    val id: String?,
    val productName: String?,
    val url: String?,
    val brandName: String?,
    val swatches: List<Swatch>?,
    val images: List<Image>?,
    val prices: List<Price>?
) {
    @Serializable
    data class Swatch(
        val colorName: String?,
        val colorCode: String?,
        val productImage: String?
    )

    @Serializable
    data class Image(val url: String)
    @Serializable
    data class Price(
        val price: Float,
        val formattedPrice: String
    )
}