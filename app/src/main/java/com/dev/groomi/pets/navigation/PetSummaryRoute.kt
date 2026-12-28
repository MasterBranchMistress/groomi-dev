package com.dev.groomi.pets.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.pets.ui.PetSummaryScreen
import com.dev.groomi.pets.viewmodel.PetViewModel
import com.dev.groomi.pets.viewmodel.UpdatePetViewModel
import com.dev.groomi.shared.navigation.Screen
import kotlinx.coroutines.launch
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PetSummaryRoute(
    navController: NavController,
    petId: UUID
) {
    val petViewModel: PetViewModel = hiltViewModel()
    val dashboardViewModel: DashboardViewModel =  hiltViewModel()
    val updatePetViewModel: UpdatePetViewModel =  hiltViewModel()
    val petUiState by petViewModel.uiState.collectAsState()
    val updatePetUiState by updatePetViewModel.uiState.collectAsState()
    val dashboardUiState by dashboardViewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(petId) {
        dashboardViewModel.loadUserDashboard()
        petViewModel.readPet(petId)
    }
    PetSummaryScreen(
        uiState = petUiState,
        updatePetUiState = updatePetUiState,
        snackbarHostState = snackbarHostState,
        onOpenDeletePetDialog = { petViewModel.openDeleteDialog() },
        onBackClick = { navController.popBackStack() },
        onDismissDeleteModal = { petViewModel.closeDeleteDialog() },
        onConfirmDeletePet = {
            petViewModel.deletePet(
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
            )
        },
        onOpenUpdatePetDialog = {
            updatePetViewModel.initialize(
                pet = petUiState
            )
            petViewModel.openUpdateDialog()
        },
        onClosePetDialog = { petViewModel.closeUpdateDialog() },
        onPetNameChange = updatePetViewModel::onNameChange,
        onPetSpeciesChange = updatePetViewModel::onSpeciesChange,
        onPetBreedChange = updatePetViewModel::onBreedChange,
        onPetNoteChange = updatePetViewModel::onNoteChange,
        onPetWeightChange = updatePetViewModel::onWeightChange,
        onPetDobChange = updatePetViewModel::onDOBChange,
        onPetGenderChange = updatePetViewModel::onGenderChange,
        onPetPhotoUrlChange = updatePetViewModel::onPhotoUrlChange,
        onSavePetEdit = {
            updatePetViewModel.updatePet(petId, {
                petViewModel.closeUpdateDialog()
                navController.navigate(Screen.UpdatePetSuccess.route)
            }, { error ->
                scope.launch {
                    snackbarHostState.showSnackbar(error)
                }
            })
        },
        dashboardUiState = dashboardUiState,
    )
}

