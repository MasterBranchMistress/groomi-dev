package com.dev.groomi.pets.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.dev.groomi.customers.viewmodel.OwnerSummaryViewModel
import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.pets.ui.AddPetScreen
import com.dev.groomi.pets.viewmodel.AddPetViewModel
import com.dev.groomi.shared.navigation.Screen
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AddPetRoute(
    navController: NavController,
    customerId: UUID
) {
    val snackbarHostState =  remember { SnackbarHostState() }
    val scope =  rememberCoroutineScope()
    val addPetViewModel: AddPetViewModel = hiltViewModel()
    val dashboardViewModel: DashboardViewModel =  hiltViewModel()
    val addPetUiState by addPetViewModel.uiState.collectAsStateWithLifecycle()
    val dashboardUiState by dashboardViewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        dashboardViewModel.loadUserDashboard()
    }

    AddPetScreen(
        uiState = addPetUiState,
        onNameChange = addPetViewModel::onNameChange,
        onSpeciesChange = addPetViewModel::onSpeciesChange,
        onBreedChange = addPetViewModel::onBreedChange,
        onGenderChange = addPetViewModel::onGenderChange,
        onDateOfBirthChange = addPetViewModel::onDOBChange,
        onWeightChange = addPetViewModel::onWeightChange,
        onNotesChange = addPetViewModel::onNoteChange,
        onPhotoUrlChange = addPetViewModel::onPhotoUrlChange,
        onSubmit = {
            addPetViewModel.addPet(customerId, {
                navController.navigate(Screen.AddPetSuccess.route)
            }, { error ->
                scope.launch {
                    snackbarHostState.showSnackbar(error)
                }
            })

        },
        onCancel = { navController.popBackStack() },
        snackbarHostState = snackbarHostState,
        dashboardUiState = dashboardUiState,
    )
}

