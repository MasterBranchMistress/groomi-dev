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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.business.viewmodel.DeleteBusinessViewModel
import com.dev.groomi.business.viewmodel.UpdateBusinessViewModel
import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.employees.viewmodel.CreateEmployeeViewModel
import com.dev.groomi.shared.navigation.Screen
import kotlinx.coroutines.launch
import java.util.UUID

@Composable
fun BusinessSummaryRoute(
    navController: NavController,
    businessId: UUID
) {
    val viewModel: ReadBusinessViewModel = hiltViewModel()
    val updateBusinessViewModel: UpdateBusinessViewModel = hiltViewModel()
    val deleteBusinessViewModel: DeleteBusinessViewModel = hiltViewModel()
    val dashboardViewModel: DashboardViewModel = hiltViewModel()
    val createEmployeeViewModel: CreateEmployeeViewModel =  hiltViewModel()
    val uiState by viewModel.uiState.collectAsState()
    val updateBusinessUiState by updateBusinessViewModel.uiState.collectAsStateWithLifecycle()
    val deleteBusinessUiState by deleteBusinessViewModel.uiState.collectAsStateWithLifecycle()
    val dashboardUiState by dashboardViewModel.uiState.collectAsStateWithLifecycle()
    val createEmployeeUiState by createEmployeeViewModel.uiState.collectAsStateWithLifecycle()

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(businessId) {
        dashboardViewModel.loadUserDashboard()
        viewModel.onLoadBusiness(businessId)
    }
    BusinessSummaryScreen(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onBackClick = { navController.popBackStack() },
        onOpenUpdateBusinessDialog = {
            val loaded = updateBusinessViewModel.initialize(businessId)
            if (loaded.toString().isNotBlank()) {
                updateBusinessViewModel.onOpenUpdateBusinessDialog()
            }
        },
        onOpenDeleteBusinessDialog = {
            val loaded = deleteBusinessViewModel.initialize(businessId)
            if (loaded.toString().isNotBlank()) {
                deleteBusinessViewModel.onOpenDeleteBusinessDialog()
            }
        },
        onOpenAddEmployeeDialog = createEmployeeViewModel::onOpenCreateEmployeeDialog,
        updateBusinessUiState = updateBusinessUiState,
        onUpdateBusinessNameChange = updateBusinessViewModel::onUpdateBusinessNameChange,
        onUpdateBusinessEmailChange = updateBusinessViewModel::onUpdateBusinessEmailChange,
        onUpdateBusinessPhoneNumberChange = updateBusinessViewModel::onUpdateBusinessPhoneNumberChange,
        onUpdateBusinessAddressLine1Change = updateBusinessViewModel::onUpdateBusinessAddressLine1Change,
        onUpdateBusinessAddressLine2Change = updateBusinessViewModel::onUpdateBusinessAddressLine2Change,
        onUpdateBusinessCityChange = updateBusinessViewModel::onUpdateBusinessCityChange,
        onUpdateBusinessPostalCodeChange = updateBusinessViewModel::onUpdateBusinessPostalCodeChange,
        onUpdateBusinessStateChange = updateBusinessViewModel::onUpdateBusinessStateChange,
        onUpdateBusinessCountryChange = updateBusinessViewModel::onUpdateBusinessCountryChange,
        onUpdateBusinessBusinessLogoChange = updateBusinessViewModel::onUpdateBusinessBusinessLogoChange,
        onDismissUpdateBusinessDialog = updateBusinessViewModel::onCloseUpdateBusinessDialog,
        onUpdateBusiness = {
            updateBusinessViewModel.onUpdateBusiness()
            val loaded = viewModel.onLoadBusiness(businessId)
            if (loaded.toString().isNotBlank()) {
                updateBusinessViewModel.onCloseUpdateBusinessDialog()
                scope.launch {
                    snackbarHostState.showSnackbar("Business Updated Successfully.")
                }
            }
        },
        deleteBusinessUiState = deleteBusinessUiState,
        onDismissDeleteBusinessDialog = deleteBusinessViewModel::onCloseDeleteBusinessDialog,
        onDeleteBusiness = {
            val deleted = deleteBusinessViewModel.onDeleteBusiness(businessId)
            if (deleted.toString().isNotBlank()) {
                deleteBusinessViewModel.onCloseDeleteBusinessDialog()
                scope.launch {
                    snackbarHostState.showSnackbar("Business Successfully Deleted.")
                }
            }
        },
        dashboardUiState = dashboardUiState,
        onEmployeeClick = { groomerId ->
            navController.navigate(
                Screen.Employee.route.replace(
                    "{userId}",
                    groomerId.toString()
                )
            )
        },
        createEmployeeUiState = createEmployeeUiState,
        onDismissCreateEmployeeDialog = {
            createEmployeeViewModel.onCloseCreateEmployeeDialog()
            createEmployeeViewModel.onResetCreateEmployeeForm()
        },
        onCreateEmployeeFirstNameChange = createEmployeeViewModel::onCreateEmployeeFirstNameChange,
        onCreateEmployeeLastNameChange = createEmployeeViewModel::onCreateEmployeeLastNameChange,
        onCreateEmployeeEmailChange = createEmployeeViewModel::onCreateEmployeeEmailChange,
        onCreateEmployeePhoneNumberChange = createEmployeeViewModel::onCreateEmployeePhoneNumberChange,
        onCreateEmployeeBusinessLogoChange = createEmployeeViewModel::onCreateEmployeePhotoUrlChange,
        onCreateEmployeeBusinessIdChange = createEmployeeViewModel::onCreateEmployeeBusinessIdChange,
        onCreateEmployee = {
            createEmployeeViewModel.onCreateEmployee(businessId)
            createEmployeeViewModel.onResetCreateEmployeeForm()
            createEmployeeViewModel.onCloseCreateEmployeeDialog()
            scope.launch {
                snackbarHostState.showSnackbar("Employee has been added. An email has been sent to reset their password.")
            }
        },
        onCreateEmployeeUserTypeChange = createEmployeeViewModel::onCreateEmployeeUserTypeChange,
    )
}

