package com.semestalabs.semestauikit.ui.templates.recipesapp.navigation

import kotlinx.serialization.Serializable


@Serializable
data object MainScreenNav

@Serializable
data class RecipeDetailScreenNav(
    val recipeId: Int
)
