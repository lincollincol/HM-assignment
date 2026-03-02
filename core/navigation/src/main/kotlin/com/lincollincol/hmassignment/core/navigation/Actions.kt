package com.lincollincol.hmassignment.core.navigation

fun Navigator.navigateToProductsList() {
    navigate(ProductsList)
}

/*
    Can be extended with other actions. This could also be encapsulated in a feature module.
    However, that would likely be unnecessary overhead for a test assignment.
    https://developer.android.com/guide/navigation/navigation-3/modularize

    fun Navigator.navigateToProductDetails(id: String) {
        navigate(ProductsList)
    }

    fun Navigator.navigateToProductDetails(id: String) {
        navigate(ProductDetails(id))
    }

    fun Navigator.navigateToProfile() {
        navigate(Profile)
    }

    etc.

*/
