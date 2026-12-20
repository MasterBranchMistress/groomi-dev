package com.dev.groomi.customers.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.dev.groomi.customers.ui.CustomersScreen
import com.dev.groomi.customers.viewmodel.AllOwnersViewModel
import com.dev.groomi.pets.viewmodel.OwnersPetsViewModel
import com.dev.groomi.shared.navigation.Screen

@Composable
fun CustomerListRoute(
    navController: NavController,
) {
    val viewModel: AllOwnersViewModel = hiltViewModel()
    val customersUiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.readAllPetOwners()
    }
    CustomersScreen(
        customersUiState = customersUiState,
        onCustomerSelected = { customerId ->
            navController.navigate("customer/$customerId")
        },
        snackbarHostState = snackbarHostState
    )
}

