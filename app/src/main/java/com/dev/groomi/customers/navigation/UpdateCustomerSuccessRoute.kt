package com.dev.groomi.customers.navigation

import com.dev.groomi.customers.ui.UpdateCustomerSuccessScreen
import com.dev.groomi.customers.viewmodel.UpdateCustomerViewModel
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.shared.navigation.Screen

@Composable
fun UpdateCustomerSuccessRoute(
    navController: NavController
) {
    val parentEntry = remember(navController.currentBackStackEntry) {
        navController.getBackStackEntry(Screen.Customer.route)
    }

    val viewModel: UpdateCustomerViewModel = hiltViewModel(parentEntry)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    UpdateCustomerSuccessScreen(
        uiState = uiState,
        onBackClick = {
            navController.navigate(Screen.Customers.route) },
        onViewCustomersClick = {
            navController.navigate(Screen.Dashboard.route) {
                popUpTo(Screen.Customer.route) {
                    inclusive = true
                }
                launchSingleTop = true
            }
        },
    )
}

