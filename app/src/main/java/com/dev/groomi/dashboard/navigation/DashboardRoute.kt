package com.dev.groomi.dashboard.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.customers.viewmodel.AllCustomersUiState
import com.dev.groomi.customers.viewmodel.AllOwnersViewModel

import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.dashboard.ui.DashboardScreen
import com.dev.groomi.services.viewmodel.ServicesViewModel
import com.dev.groomi.shared.navigation.Screen

@Composable
fun DashboardRoute(
    navController: NavController,
    viewModel: DashboardViewModel = hiltViewModel(),
    customerViewModel: AllOwnersViewModel = hiltViewModel(),
    serviceViewModel: ServicesViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val customersUiState by customerViewModel.uiState.collectAsStateWithLifecycle()
    val serviceUiState by serviceViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadUserDashboard()
        customerViewModel.readAllPetOwners()
    }
    DashboardScreen(
        onAppointmentClick = {},
        onViewSchedule = {},
        onViewServices = {
            uiState.businessId.let {
                businessId ->
                navController.navigate(
                    "services/$businessId"
                )
            }
        },
        onAddCustomer = {
            navController.navigate(Screen.AddCustomer.route)
        },
        onAddAppointment = {},
        customersUiState = customersUiState,
        onCustomerSelected = { customerId ->
            navController.navigate(
                Screen.Customer.route.replace(
                    "{customerId}", customerId.toString()
                )
            )
        }
    )
}