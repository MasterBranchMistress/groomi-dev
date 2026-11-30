package com.dev.groomi.customers.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.dev.groomi.customers.ui.AddCustomerSuccessScreen
import com.dev.groomi.customers.viewmodel.AddCustomerUiState
import com.dev.groomi.customers.viewmodel.AddCustomerViewModel
import com.dev.groomi.shared.navigation.Screen

@Composable
fun AddCustomerSuccessRoute(
    navController: NavController,
) {
    val viewModel: AddCustomerViewModel = hiltViewModel()

    AddCustomerSuccessScreen(
        uiState = AddCustomerUiState(),
        onBackClick = {navController.popBackStack()},
        onViewCustomersClick = {navController.navigate(Screen.Customers.route)},
        onAddAnotherCustomerClick = {navController.navigate(Screen.AddCustomer.route)}
    )
}

