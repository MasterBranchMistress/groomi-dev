package com.dev.groomi.customers.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.customers.ui.AddCustomerSuccessScreen
import com.dev.groomi.customers.viewmodel.AddCustomerViewModel
import com.dev.groomi.shared.navigation.Screen

@Composable
fun AddCustomerSuccessRoute(
    navController: NavController
) {
    val parentEntry = remember(navController.currentBackStackEntry) {
        navController.getBackStackEntry("add-customer")
    }

    val viewModel: AddCustomerViewModel = hiltViewModel(parentEntry)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    AddCustomerSuccessScreen(
        uiState = uiState,
        onBackClick = {
            viewModel.resetForm()
            navController.popBackStack() },
        onViewCustomersClick = {
            viewModel.resetForm()
            navController.navigate(Screen.Dashboard.route) {
                popUpTo(Screen.AddCustomer.route) {
                    inclusive = true
                }
                launchSingleTop = true
            }
        },
        onAddAnotherCustomerClick = {
            viewModel.resetForm()
            navController.navigate(Screen.AddCustomer.route)
        }
    )
}

