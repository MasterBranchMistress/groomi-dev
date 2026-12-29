package com.dev.groomi.employees.navigation

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.employees.ui.EmployeeSummaryScreen
import com.dev.groomi.employees.viewmodel.ReadEmployeeViewModel
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import java.util.UUID

@Composable
fun EmployeeSummaryRoute(
    navController: NavController,
    userId: UUID
) {
    val viewModel: ReadEmployeeViewModel = hiltViewModel()
    val dashboardViewModel: DashboardViewModel =  hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()
    val dashboardUiState by dashboardViewModel.uiState.collectAsStateWithLifecycle()

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(userId) {
        viewModel.onReadEmployee(userId)
    }

    EmployeeSummaryScreen(
        readEmployeeUiState = uiState,
        snackbarHostState = snackbarHostState,
        dashboardUiState = dashboardUiState,
        onBackClick = {navController.popBackStack()},
        onEditEmployee = {},
        onViewSchedule = {},
    )
}

