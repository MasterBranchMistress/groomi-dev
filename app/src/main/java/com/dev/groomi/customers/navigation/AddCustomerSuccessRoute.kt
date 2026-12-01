package com.dev.groomi.customers.navigation

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.customers.ui.AddCustomerSuccessScreen
import com.dev.groomi.customers.viewmodel.AddCustomerUiState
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
    Log.d(
        "GROOMI_NAV",
        "Current route: ${navController.currentBackStackEntry?.destination?.route}"
    )
    Log.d(
        "GROOMI_NAV",
        "Previous route: ${navController.previousBackStackEntry?.destination?.route}"
    )

    AddCustomerSuccessScreen(
        uiState = uiState,
        onBackClick = { navController.popBackStack() },
        onViewCustomersClick = {
            navController.navigate(Screen.Customers.route)
        },
        onAddAnotherCustomerClick = {
            navController.navigate(Screen.AddCustomer.route)
        }
    )
}

