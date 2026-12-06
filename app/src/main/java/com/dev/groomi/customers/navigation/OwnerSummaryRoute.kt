package com.dev.groomi.customers.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.dev.groomi.customers.ui.OwnerSummaryScreen
import com.dev.groomi.customers.viewmodel.OwnerSummaryViewModel
import com.dev.groomi.customers.viewmodel.UpdateCustomerViewModel
import com.dev.groomi.pets.viewmodel.OwnersPetsViewModel
import com.dev.groomi.pets.viewmodel.PetViewModel
import com.dev.groomi.shared.navigation.Screen
import kotlinx.coroutines.launch
import java.util.UUID

@Composable
fun OwnerSummaryRoute(
    navController: NavController,
    customerId: UUID
) {
    val viewModel: OwnerSummaryViewModel = hiltViewModel()
    val petsViewModel: OwnersPetsViewModel =  hiltViewModel()
    val petViewModel: PetViewModel = hiltViewModel()
    val updateCustomerViewModel: UpdateCustomerViewModel = hiltViewModel()
    val ownerSummaryUiState by viewModel.uiState.collectAsState()
    val petsUiState by petsViewModel.uiState.collectAsState()
    val petUiState by petViewModel.uiState.collectAsState()
    val updateCustomerUiState by updateCustomerViewModel.uiState.collectAsState()
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }



    LaunchedEffect(customerId) {
            viewModel.loadPetOwnerInformation(customerId)
            petsViewModel.readOwnersPets(customerId)
    }
    OwnerSummaryScreen(
        ownerSummaryUiState = ownerSummaryUiState,
        petsUiState = petsUiState,
        updateCustomerUiState = updateCustomerUiState,
        onBackClick = { navController.popBackStack() },
        onEditCustomerClick = {
            updateCustomerViewModel.initialize(ownerSummaryUiState)
            viewModel.openUpdateCustomerModal()
        },
        onBookAppointmentClick = {},
        onAddPetClick = {customerId -> navController.navigate("add-pet/$customerId")},
        onViewPet = { petId ->
            petViewModel.readPet(petId)
            navController.navigate("pets/$petId")
        },
        onConfirmDeleteCustomer = {
            viewModel.dismissDeleteCustomerModal()
            viewModel.deleteCustomer(
                customerId,
                {
                    navController.navigate(Screen.DeleteCustomerSuccess.route) {
                        popUpTo(Screen.Customer.route) {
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
        onDeleteCustomerClick = viewModel::openDeleteCustomerModal,
        onDismissDeleteCustomerClick = viewModel::dismissDeleteCustomerModal,
        onUpdateFirstName = updateCustomerViewModel::onFirstNameChange,
        onUpdateLastName = updateCustomerViewModel::onLastNameChange,
        onUpdateEmail = updateCustomerViewModel::onEmailChange,
        onUpdatePhoneNumber = updateCustomerViewModel::onPhoneNumberChange,
        onUpdatePhotoUrl = updateCustomerViewModel::onPhotoUrlChange,
        onUpdateSave = {
            updateCustomerViewModel.updateCustomer(
                customerId,
                {
                    viewModel.dismissUpdateCustomerModal()
                    navController.navigate(Screen.UpdateCustomerSuccess.route) },
                { error ->
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = error
                        )
                    }
                }
            )
        },
        onDismissUpdateModal = viewModel::dismissUpdateCustomerModal,
        snackbarHostState = snackbarHostState
    )
}

