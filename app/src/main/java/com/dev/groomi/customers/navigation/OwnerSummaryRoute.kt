package com.dev.groomi.customers.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.dev.groomi.customers.ui.OwnerSummaryScreen
import com.dev.groomi.customers.viewmodel.OwnerSummaryViewModel
import com.dev.groomi.pets.viewmodel.OwnersPetsViewModel
import java.util.UUID

@Composable
fun OwnerSummaryRoute(
    navController: NavController,
    customerId: UUID
) {
    val viewModel: OwnerSummaryViewModel = hiltViewModel()
    val petsViewModel: OwnersPetsViewModel =  hiltViewModel()
    val ownerSummaryUiState by viewModel.uiState.collectAsState()
    val petsUiState by petsViewModel.uiState.collectAsState()

    LaunchedEffect(customerId) {
            viewModel.loadPetOwnerInformation(customerId)
            petsViewModel.readOwnersPets(customerId)
    }
    OwnerSummaryScreen(
        ownerSummaryUiState = ownerSummaryUiState,
        petsUiState = petsUiState,
        onBackClick = { navController.popBackStack() },
        onEditCustomerClick = {},
        onBookAppointmentClick = {},
        onAddPetClick = {},
        onDeleteCustomerClick = viewModel::openDeleteCustomerModal,
    )
}

