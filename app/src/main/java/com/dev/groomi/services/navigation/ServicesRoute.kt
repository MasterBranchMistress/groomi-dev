
package com.dev.groomi.services.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.dev.groomi.services.ui.ServicesScreen
import com.dev.groomi.services.viewmodel.AddServiceUiState
import com.dev.groomi.services.viewmodel.AddServiceViewModel
import com.dev.groomi.services.viewmodel.ServicesViewModel
import com.dev.groomi.shared.navigation.Screen
import kotlinx.coroutines.launch
import java.util.UUID

@Composable
fun ServicesRoute(
    navController: NavController,
    businessId: UUID
) {
    val viewModel: ServicesViewModel = hiltViewModel()
    val addServiceViewModel: AddServiceViewModel =  hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val serviceUiState by viewModel.serviceUiState.collectAsStateWithLifecycle()
    val addServiceUiState by addServiceViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(businessId) {
        viewModel.readAllServices(businessId)
    }

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    ServicesScreen(
        servicesUiState = uiState,
        serviceUiState = serviceUiState,
        onEditService = { serviceId ->
            // TODO: Navigate to edit service
        },
        onBack = {
            navController.popBackStack()
        },
        onAddService = {
            viewModel.openAddServiceDialog()
        },
        onOpenDeleteDialog = { serviceId ->
            viewModel.openDeleteDialog(serviceId)
        },

        onDismissDeleteDialog = {
            viewModel.closeDeleteDialog()
        },

        onDeleteService = { serviceId ->
            viewModel.deleteService(
                serviceId = serviceId,
                onSuccess = {
                    viewModel.readAllServices(businessId)
                    viewModel.closeDeleteDialog()
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            "Service has been deleted."
                        )
                    }
                },
                onFailure = {
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            "Unable to delete service."
                        )
                    }
                }
            )
        },

        modifier = Modifier,
        snackbarHostState = snackbarHostState,
        addServiceUiState = addServiceUiState,
        onDismissCreateServiceDialog = {viewModel.closeAddServiceDialog()},
        onCreateService = {addServiceViewModel.createService(businessId, onSuccess = {
            viewModel.closeAddServiceDialog()
            addServiceViewModel.resetForm()
            viewModel.readAllServices(businessId)
            scope.launch {
                snackbarHostState.showSnackbar("Service added successfully")
            }
        },
            onFailure = {
                scope.launch {
                    snackbarHostState.showSnackbar("Unable to add this service.")
                }
            }
        )},
        onServiceNameChange = addServiceViewModel::onServiceNameChange,
        onServiceDescriptionChange = addServiceViewModel::onServiceDescriptionChange,
        onServicePriceChange = addServiceViewModel::onServicePriceChange,
        onServiceDurationChange = addServiceViewModel::onServiceDurationChange,
        onServiceIsActiveChange = addServiceViewModel::onServiceIsActiveChange
    )
}
