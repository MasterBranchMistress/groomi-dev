package com.semestalabs.semestauikit.ui.templates.shoppingapp.navigation

import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.screen.LoginScreen
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.screen.MainScreen
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.screen.MyCartScreen
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.screen.ProductDetailScreen
import com.semestalabs.semestauikit.utils.fadeInTransition
import com.semestalabs.semestauikit.utils.slideInTransition

@Composable
fun ShoppingNavigation(navHostController: NavHostController) {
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

        // My Cart Page
        composable<MyCartScreenNav> {
            MyCartScreen(navHostController)
        }

        // Detail Page
        composable<ProductDetailScreenNav> {
            val args = it.toRoute<ProductDetailScreenNav>()
            ProductDetailScreen(
                navHostController = navHostController,
                productId = args.productId
            )
        }

    }
}