package com.semestalabs.semestauikit.ui.templates.shoppingapp.navigation

import kotlinx.serialization.Serializable


@Serializable
data object LoginScreenNav

@Serializable
data object MainScreenNav

@Serializable
data object MyCartScreenNav

@Serializable
data class ProductDetailScreenNav(
    val productId: Int
)
