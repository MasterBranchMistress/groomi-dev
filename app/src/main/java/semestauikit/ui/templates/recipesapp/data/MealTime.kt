package com.semestalabs.semestauikit.ui.templates.recipesapp.data

data class MealTime(
    val time: String,
    val recipes: List<Recipe>
)


val listOfMealByTime = listOf(
    MealTime(
        time = "Breakfast",
        recipes = recipes.subList(0, 2)
    ),
    MealTime(
        time = "Lunch",
        recipes = recipes.subList(3, 5)
    ),
    MealTime(
        time = "Dinner",
        recipes = recipes.subList(6, 8)
    ),
)
