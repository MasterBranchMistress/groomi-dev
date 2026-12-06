package com.dev.groomi.pets.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.dev.groomi.customers.ui.OwnerSummaryScreen
import com.dev.groomi.customers.viewmodel.OwnerSummaryViewModel
import com.dev.groomi.customers.viewmodel.UpdateCustomerViewModel
import com.dev.groomi.pets.ui.PetSummaryScreen
import com.dev.groomi.pets.viewmodel.OwnersPetsViewModel
import com.dev.groomi.pets.viewmodel.PetViewModel
import com.dev.groomi.shared.navigation.Screen
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.onBackgroundDark
import kotlinx.coroutines.launch
import java.util.UUID

@Composable
fun PetSummaryRoute(
    navController: NavController,
    petId: UUID
) {
    val petViewModel: PetViewModel = hiltViewModel()
    val petUiState by petViewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(petId) {
        petViewModel.readPet(petId)
    }
    PetSummaryScreen(
        uiState = petUiState,
        snackbarHostState = snackbarHostState,
        onAddAppointment = {},
        onEditPet = {},
        onOpenDeletePetDialog = {petViewModel.openDeleteDialog()},
        onBackClick = { navController.popBackStack() },
        onDismissDeleteModal = {petViewModel.closeDeleteDialog()},
        onConfirmDeletePet = { petViewModel.deletePet(
            petId,
            onSuccess = {
                petViewModel.closeDeleteDialog()
                navController.navigate(Screen.DeletePetSuccess.route)
                        },
            onFailure = { error ->
                scope.launch {
                    snackbarHostState.showSnackbar(
                        message = error
                    )
                }
            }
        )},
    )
}

