package com.dev.groomi.customers.navigation

import android.util.Log
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.customers.ui.AddCustomerScreen
import com.dev.groomi.customers.viewmodel.AddCustomerUiState
import com.dev.groomi.customers.viewmodel.AddCustomerViewModel
import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.shared.navigation.Screen
import kotlinx.coroutines.launch

@Composable
fun AddCustomerRoute(
    navController: NavController,
) {
    val parentEntry = remember(navController.currentBackStackEntry) {
        navController.getBackStackEntry("add-customer")
    }
    val viewModel: AddCustomerViewModel = hiltViewModel(parentEntry)
    val dashboardViewModel: DashboardViewModel =  hiltViewModel()
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val dashboardUiState by dashboardViewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        dashboardViewModel.loadUserDashboard()
    }
    AddCustomerScreen(
        onFirstNameChange = viewModel::onFirstNameChange,
        onLastNameChange = viewModel::onLastNameChange,
        onEmailChange = viewModel::onEmailChange,
        onPhoneNumberChange = viewModel::onPhoneNumberChange,
        onPhotoUrlChange = viewModel::onPhotoUrlChange,
        uiState = uiState,
        onSubmit = {
            viewModel.addCustomer(
                {
                    navController.navigate(Screen.AddCustomerSuccess.route) {
                        popUpTo(Screen.AddCustomer.route) {
                            inclusive = false
                        }
                    }
                },
                { error ->
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = error
                        )
                    }
                }
            )
        },
        onCancel = {
            navController.navigate(Screen.Dashboard.route) {
                popUpTo(Screen.AddCustomer.route) {
                    inclusive = true
                }
                launchSingleTop = true
            }
        },
        snackbarHostState = snackbarHostState,
        dashboardUiState = dashboardUiState,
    )
}

