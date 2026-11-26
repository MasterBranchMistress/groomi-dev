package com.semestalabs.semestauikit.ui.templates.travelapp.navigation

import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.screen.MainScreen
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.screen.TravelDetailScreen
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.screen.WelcomeScreen
import com.semestalabs.semestauikit.utils.fadeInTransition
import com.semestalabs.semestauikit.utils.slideInTransition


@Composable
fun TravelNavigation(navHostController: NavHostController) {
    NavHost(
        navController = navHostController,
        startDestination = WelcomeScreenNav,
        enterTransition = { fadeInTransition() + slideInTransition() },
        exitTransition = { ExitTransition.None }
    ) {

        // Welcome Page
        composable<WelcomeScreenNav> {
            WelcomeScreen(navHostController)
        }

        // Main Screen Page
        composable<MainScreenNav> {
            MainScreen(navHostController)
        }

        // Travel Detail Page
        composable<TravelDetailScreenNav> {
            val args = it.toRoute<TravelDetailScreenNav>()
            TravelDetailScreen(
                navHostController = navHostController,
                travelId = args.travelId
            )
        }



    }
}