package com.dev.groomi.pets.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.pets.ui.DeletePetSuccessScreen
import com.dev.groomi.pets.viewmodel.PetViewModel
import com.dev.groomi.shared.navigation.Screen

@Composable
fun DeletePetSuccessRoute(
    navController: NavController
) {
    val parentEntry = remember(navController.currentBackStackEntry) {
        navController.getBackStackEntry(Screen.Pet.route)
    }

    val petViewModel: PetViewModel = hiltViewModel(parentEntry)
    val petUiState by petViewModel.uiState.collectAsStateWithLifecycle()

    DeletePetSuccessScreen(
        uiState = petUiState,
        onBackClick = {navController.navigate(Screen.Dashboard.route)},
        onViewDashboardClick = {navController.navigate(Screen.Dashboard.route)}
    )
}

