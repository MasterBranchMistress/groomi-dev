package com.dev.groomi.business.navigation

import com.dev.groomi.business.ui.BusinessSummaryScreen
import com.dev.groomi.business.viewmodel.ReadBusinessViewModel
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
fun BusinessSummaryRoute(
    navController: NavController,
    businessId: UUID
) {
    val viewModel: ReadBusinessViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(businessId) {
        viewModel.onLoadBusiness(businessId)
    }
    BusinessSummaryScreen(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onBackClick = { navController.popBackStack() },
        onOpenUpdateBusinessDialog = {},
        onOpenDeleteBusinessDialog = {},
        onOpenAddEmployeeDialog = {},
    )
}

