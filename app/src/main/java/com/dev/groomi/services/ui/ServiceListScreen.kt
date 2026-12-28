package com.dev.groomi.services.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.services.ui.components.ServiceListItem
import com.dev.groomi.services.ui.modals.AddServiceDialog
import com.dev.groomi.services.ui.modals.ConfirmDeleteServiceDialog
import com.dev.groomi.services.ui.modals.UpdateServiceDialog
import com.dev.groomi.services.viewmodel.AddServiceUiState
import com.dev.groomi.services.viewmodel.ServiceUiState
import com.dev.groomi.services.viewmodel.ServicesUiState
import com.dev.groomi.services.viewmodel.UpdateServiceUiState
import com.dev.groomi.shared.enums.isDarkTheme
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.dev.groomi.shared.ui.components.search.GroomiSearchBar
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import java.util.UUID

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServicesScreen(
    addServiceUiState: AddServiceUiState,
    servicesUiState: ServicesUiState,
    serviceUiState: ServiceUiState,
    updateServiceUiState: UpdateServiceUiState,
    dashboardUiState: DashboardUiState,
    onBack: () -> Unit,
    onEditService: (UUID) -> Unit,
    onOpenDeleteDialog: (UUID) -> Unit,
    onAddService: () -> Unit,
    onDismissDeleteDialog: () -> Unit,
    onDeleteService: (UUID) -> Unit,
    onDismissCreateServiceDialog: () -> Unit,
    onCreateService: () -> Unit,
    onServiceNameChange: (String) -> Unit,
    onServiceDescriptionChange: (String) -> Unit,
    onServicePriceChange: (String) -> Unit,
    onServiceDurationChange: (String) -> Unit,
    onServiceIsActiveChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState,
    onDismissUpdateServiceDialog: () -> Unit,
    onSaveEditService: (UUID) -> Unit,
    onEditServiceNameChange: (String) -> Unit,
    onEditServiceDurationChange: (String) -> Unit,
    onEditServiceDescriptionChange: (String) -> Unit,
    onEditServicePriceChange: (String) -> Unit,
    onEditServiceIsActiveChange: (Boolean) -> Unit
) {
    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    val filteredServices = servicesUiState.services.filter { service ->
        val searchText = searchQuery.trim()

        searchText.isEmpty() ||
                service.name.contains(searchText, ignoreCase = true) ||
                service.description.contains(searchText, ignoreCase = true)
    }
    SemestaNewsAppTheme(dashboardUiState.themePreference.isDarkTheme()) {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            snackbarHost = {
                GroomiSnackbarHost(hostState = snackbarHostState)
            },
            topBar = {
                TopAppBar(
                    title = { Text("Services") },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = onAddService,
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add service"
                    )
                }
            },
            floatingActionButtonPosition = FabPosition.End
        ) { _ ->
            GroomiScreenBackground()

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 55.dp)
                ) {
                    GroomiSearchBar(
                        query = searchQuery,
                        onQueryChange = { searchQuery = it },
                        placeholder = "Search services...",
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    when {
                        servicesUiState.isLoading -> {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }

                        servicesUiState.error.isNotEmpty() -> {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = servicesUiState.error,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }

                        filteredServices.isEmpty() -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(24.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (searchQuery.isNotBlank()) {
                                        "No services found."
                                    } else {
                                        "No services added yet."
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        else -> {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(vertical = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(
                                    items = filteredServices,
                                    key = { it.serviceId }
                                ) { service ->
                                    ServiceListItem(
                                        service = service,
                                        onEdit = {
                                            onEditService(service.serviceId)
                                        },
                                        onDelete = {
                                            onOpenDeleteDialog(service.serviceId)
                                        },
                                        onDismiss = {}
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (serviceUiState.confirmDeleteServiceDialogIsOpen) {
                ConfirmDeleteServiceDialog(
                    service = serviceUiState,
                    onDismiss = onDismissDeleteDialog,
                    onConfirmDelete = {
                        serviceUiState.service?.serviceId?.let { serviceId ->
                            onDeleteService(serviceId)
                        }
                    }
                )
            }

            if (serviceUiState.addServiceDialogIsOpen) {
                AddServiceDialog(
                    uiState = addServiceUiState,
                    onDismiss = onDismissCreateServiceDialog,
                    onSaveService = onCreateService,
                    onServiceNameChange = onServiceNameChange,
                    onServiceDescriptionChange = onServiceDescriptionChange,
                    onServiceDurationChange = onServiceDurationChange,
                    onServicePriceChange = onServicePriceChange,
                    onServiceIsActiveChange = onServiceIsActiveChange
                )
            }

            if (serviceUiState.updateServiceDialogIsOpen) {
                UpdateServiceDialog(
                    uiState = updateServiceUiState,
                    onDismiss = onDismissUpdateServiceDialog,
                    onUpdateService = {
                        updateServiceUiState.serviceId?.let { serviceId ->
                            onSaveEditService(serviceId)
                        }
                    },
                    onServiceNameChange = onEditServiceNameChange,
                    onServiceDescriptionChange = onEditServiceDescriptionChange,
                    onServiceDurationChange = onEditServiceDurationChange,
                    onServicePriceChange = onEditServicePriceChange,
                    onServiceIsActiveChange = onEditServiceIsActiveChange
                )
            }
        }
    }
}
