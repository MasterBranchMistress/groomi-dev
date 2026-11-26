package com.semestalabs.semestauikit.ui.templates.recipesapp.navigation

import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.screen.MainScreen
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.screen.RecipeDetailScreen
import com.semestalabs.semestauikit.utils.fadeInTransition
import com.semestalabs.semestauikit.utils.slideInTransition

@Composable
fun RecipesNavigation(navHostController: NavHostController) {
    NavHost(
        navController = navHostController,
        startDestination = MainScreenNav,
        enterTransition = { fadeInTransition() + slideInTransition() },
        exitTransition = { ExitTransition.None }
    ) {

        // Main Page
        composable<MainScreenNav> {
            MainScreen(navHostController)
        }

        // Detail Page
        composable<RecipeDetailScreenNav> {
            val args = it.toRoute<RecipeDetailScreenNav>()
            RecipeDetailScreen(
                navHostController = navHostController,
                recipeId = args.recipeId
            )
        }

    }
}