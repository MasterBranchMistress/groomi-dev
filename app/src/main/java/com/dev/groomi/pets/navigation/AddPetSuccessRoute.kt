package com.dev.groomi.pets.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.pets.ui.AddPetSuccessScreen
import com.dev.groomi.pets.viewmodel.AddPetViewModel
import com.dev.groomi.shared.navigation.Screen
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AddPetSuccessRoute(
    navController: NavController,
) {
    val parentEntry = remember(navController.currentBackStackEntry) {
        navController.getBackStackEntry(Screen.AddPet.route)
    }
    val addPetViewModel: AddPetViewModel = hiltViewModel(parentEntry)
    val addPetUiState by addPetViewModel.uiState.collectAsStateWithLifecycle()

    AddPetSuccessScreen(
        uiState = addPetUiState,
        onBackClick = {navController.navigate(Screen.Customer.route)},
        onViewDashboardClick = {navController.navigate(Screen.Dashboard.route)},
    )
}

