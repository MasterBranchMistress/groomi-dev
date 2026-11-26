package com.semestalabs.semestauikit.ui.templates.eduapp.navigation

import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.screen.DetailCourseScreen
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.screen.LoginScreen
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.screen.MainScreen
import com.semestalabs.semestauikit.utils.fadeInTransition
import com.semestalabs.semestauikit.utils.slideInTransition


@Composable
fun EduNavigation(navHostController: NavHostController) {
    NavHost(
        navController = navHostController,
        startDestination = LoginScreenNav,
        enterTransition = { fadeInTransition() + slideInTransition() },
        exitTransition = { ExitTransition.None }
    ) {

        // Login Page
        composable<LoginScreenNav> {
            LoginScreen(navHostController)
        }


        // Main Page
        composable<MainScreenNav> {
            MainScreen(navHostController)
        }

        // Detail Page
        composable<DetailCourseScreenNav> {
            val args = it.toRoute<DetailCourseScreenNav>()
            DetailCourseScreen(
                navHostController = navHostController,
                courseId = args.courseId
            )
        }


    }
}