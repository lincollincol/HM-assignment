package com.lincollincol.hmassignment.domain.entity

data class Product(
    val id: String,
    val productName: String,
    val imageUrl: String,
    val brandName: String,
    val formattedPrices: String,
    val colors: List<Color>
) {
    data class Color(
        val name: String,
        val hex: String
    )
}