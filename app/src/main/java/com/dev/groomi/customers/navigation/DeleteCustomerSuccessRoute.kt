package com.dev.groomi.customers.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.customers.ui.DeleteCustomerSuccessScreen
import com.dev.groomi.customers.viewmodel.OwnerSummaryViewModel
import com.dev.groomi.shared.navigation.Screen

@Composable
fun DeleteCustomerSuccessRoute(
    navController: NavController
) {
    val parentEntry = remember(navController.currentBackStackEntry) {
        navController.getBackStackEntry(Screen.Customer.route)
    }
    val viewModel: OwnerSummaryViewModel = hiltViewModel(parentEntry)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    DeleteCustomerSuccessScreen(
        uiState = uiState,
        onBackClick = {
            navController.popBackStack() },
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

