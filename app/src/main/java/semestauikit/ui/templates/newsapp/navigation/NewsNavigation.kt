package com.semestalabs.semestauikit.ui.templates.newsapp.navigation

import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.screen.MainScreen
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.screen.NewsDetailScreen
import com.semestalabs.semestauikit.utils.fadeInTransition
import com.semestalabs.semestauikit.utils.slideInTransition


@Composable
fun NewsNavigation(navHostController: NavHostController) {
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

        // News Detail Page
        composable<NewsDetailScreenNav> {
            val args = it.toRoute<NewsDetailScreenNav>()
            NewsDetailScreen(
                navHostController = navHostController,
                newsId = args.newsId
            )
        }


    }
}