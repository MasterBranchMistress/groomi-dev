package com.dev.groomi.services.navigation

import com.dev.groomi.services.ui.ServicesScreen
import com.dev.groomi.services.viewmodel.ServicesViewModel
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.shared.navigation.Screen
import java.util.UUID

@Composable
fun ServicesRoute(
    navController: NavController,
    businessId: UUID
) {
    val viewModel: ServicesViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(businessId) {
        viewModel.readAllServices(businessId)
    }

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    ServicesScreen(
        services = uiState,
        onEditService = {},
        onDeleteService = {},
        onBack = {},
        onAddService = {},
        modifier = Modifier,
    )
}

