package com.semestalabs.semestauikit.ui.templates.messagingapp.navigation

import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.screen.ChatScreen
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.screen.LoginScreen
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.screen.MainScreen
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.screen.OtpScreen
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.screen.ProfileScreen
import com.semestalabs.semestauikit.utils.fadeInTransition
import com.semestalabs.semestauikit.utils.slideInTransition


@Composable
fun MessagingNavigation(navHostController: NavHostController) {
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

        // Otp Page
        composable<OtpScreenNav> {
            OtpScreen(navHostController)
        }

        // Main Page
        composable<MainScreenNav> {
            MainScreen(navHostController)
        }

        // News Detail Page
        composable<ChatScreenNav> {
            val args = it.toRoute<ChatScreenNav>()
            ChatScreen(
                navHostController = navHostController,
                userId = args.userId
            )
        }

        // Profile Page
        composable<ProfileScreenNav> {
            val args = it.toRoute<ProfileScreenNav>()
            ProfileScreen(
                navHostController = navHostController,
                userId = args.userId
            )
        }


    }
}