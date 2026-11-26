package com.semestalabs.semestauikit.ui.templates.recipesapp.data

data class RecipeCategory(
    val id: Int,
    val emoji: String,
    val name: String

)

val categories = listOf(
    RecipeCategory(
        id = 1,
        emoji = "\uD83E\uDD6F",
        name = "Appetizer"
    ),
    RecipeCategory(
        id = 2,
        emoji = "\uD83E\uDD58",
        name = "Main Course"
    ),
    RecipeCategory(
        id = 3,
        emoji = "\uD83C\uDF70",
        name = "Dessert"
    ),
    RecipeCategory(
        id = 4,
        emoji = "\uD83E\uDD5E",
        name = "Breakfast"
    ),
    RecipeCategory(
        id = 5,
        emoji = "\uD83C\uDF55",
        name = "Lunch"
    ),
    RecipeCategory(
        id = 6,
        emoji = "\uD83C\uDF72",
        name = "Dinner"
    ),
    RecipeCategory(
        id = 7,
        emoji = "\uD83C\uDF79",
        name = "Beverage"
    ),
)