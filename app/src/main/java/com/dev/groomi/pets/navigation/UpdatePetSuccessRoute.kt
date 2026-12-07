package com.dev.groomi.pets.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.pets.ui.UpdatePetSuccessScreen
import com.dev.groomi.pets.viewmodel.UpdatePetViewModel
import com.dev.groomi.shared.navigation.Screen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun UpdatePetSuccessRoute(
    navController: NavController,
) {
    val parentEntry = remember(navController.currentBackStackEntry) {
        navController.getBackStackEntry(Screen.Pet.route)
    }
    val updatePetViewModel: UpdatePetViewModel = hiltViewModel(parentEntry)
    val updatePetUiState by updatePetViewModel.uiState.collectAsStateWithLifecycle()

    UpdatePetSuccessScreen(
        uiState = updatePetUiState,
        onBackClick = {navController.navigate(Screen.Dashboard.route)},
        onViewDashboardClick = {navController.navigate(Screen.Dashboard.route)},
    )
}

