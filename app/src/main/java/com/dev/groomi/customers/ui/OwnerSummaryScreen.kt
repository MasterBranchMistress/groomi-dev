
package com.dev.groomi.customers.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.appointment.ui.modals.CreateAppointmentDialog
import com.dev.groomi.appointment.viewmodel.AppointmentsUiState
import com.dev.groomi.appointment.viewmodel.CreateAppointmentUiState
import com.dev.groomi.customers.ui.components.CustomerActionsSection
import com.dev.groomi.customers.ui.components.CustomerStatsSection
import com.dev.groomi.customers.ui.components.OwnerProfileHeader
import com.dev.groomi.customers.ui.menus.CustomerDropDownMenu
import com.dev.groomi.customers.ui.modals.ConfirmDeleteCustomerDialog
import com.dev.groomi.customers.ui.modals.UpdateCustomerDialog
import com.dev.groomi.customers.viewmodel.OwnerSummaryUiState
import com.dev.groomi.customers.viewmodel.UpdateCustomerUiState
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.pets.ui.sections.CustomerPetsSection
import com.dev.groomi.pets.viewmodel.OwnerPetsUistate
import com.dev.groomi.pets.viewmodel.PetUiState
import com.dev.groomi.shared.enums.isDarkTheme
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import java.time.LocalDate
import java.time.LocalTime
import java.util.UUID
import kotlin.uuid.ExperimentalUuidApi

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OwnerSummaryScreen(
    ownerSummaryUiState: OwnerSummaryUiState,
    updateCustomerUiState: UpdateCustomerUiState,
    dashboardUiState: DashboardUiState,
    snackbarHostState: SnackbarHostState,
    onUpdateFirstName: (String) -> Unit,
    onUpdateLastName: (String) -> Unit,
    onUpdateEmail: (String) -> Unit,
    onUpdatePhoneNumber: (String) -> Unit,
    onUpdatePhotoUrl: (String?) -> Unit,
    onUpdateSave: () -> Unit,
    onDismissUpdateModal: () -> Unit,
    onBackClick: () -> Unit = {},
    onEditCustomerClick: () -> Unit = {},
    onSendInvoiceClick: () -> Unit = {},
    onAddPetClick: (UUID?) -> Unit = {},
    onViewPet:(UUID?) -> Unit,
    onBookPet: (UUID?) -> Unit,
    onDeleteCustomerClick: () -> Unit,
    onDismissDeleteCustomerClick: () -> Unit,
    onConfirmDeleteCustomer: (UUID?) -> Unit,
    appointmentsUiState: AppointmentsUiState,
    createAppointmentsUiState: CreateAppointmentUiState,
    onCloseCreateAppointmentDialog: () -> Unit,
    onServiceSelected: (List<UUID>) -> Unit,
    onGroomerSelected: (UUID?) -> Unit,
    onAppointmentDateChange: (LocalDate?) -> Unit,
    onAppointmentTimeChange: (LocalTime?) -> Unit,
    onCreateAppointment: (UUID) -> Unit,
    onNotesChange: (String) -> Unit,
    petsUiState: OwnerPetsUistate,
    petUiState: PetUiState,

    ) {
    SemestaNewsAppTheme(darkTheme = dashboardUiState.themePreference.isDarkTheme()) {
        Scaffold(
            snackbarHost = {
                GroomiSnackbarHost(hostState = snackbarHostState)
            },
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text("Customer Profile")
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    },
                    actions = {
                        CustomerDropDownMenu(
                            ownerSummaryUiState,
                            onEditClick = onEditCustomerClick,
                            onDeleteClick = onDeleteCustomerClick
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            },
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ) { innerPadding ->
            GroomiScreenBackground()
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    OwnerProfileHeader(ownerSummaryUiState)
                }

                item {
                    CustomerStatsSection()
                }

                item {
                    CustomerActionsSection(
                        onSendInvoiceClick = onSendInvoiceClick,
                        onEditCustomerClick = onEditCustomerClick
                    )
                }

                item {
                    CustomerPetsSection(
                        petsUistate = petsUiState,
                        onAddPetClick = { onAddPetClick(ownerSummaryUiState.ownerId) },
                        onViewPet = onViewPet,
                        onBookPet = onBookPet,
                    )
                }
            }
        }
        if(ownerSummaryUiState.confirmDeleteModalOpen){
            ConfirmDeleteCustomerDialog(ownerSummaryUiState, petsUiState, onDismiss = onDismissDeleteCustomerClick, onConfirmDelete = { onConfirmDeleteCustomer(ownerSummaryUiState.ownerId) })
        }
        if(ownerSummaryUiState.updateCustomerModalOpen){
            UpdateCustomerDialog(
                updateCustomerUiState,
                onFirstNameChange = onUpdateFirstName,
                onLastNameChange = onUpdateLastName,
                onEmailChange = onUpdateEmail,
                onPhoneNumberChange = onUpdatePhoneNumber,
                onPhotoUrlChange = onUpdatePhotoUrl,
                onUpdateClick = onUpdateSave,
                onBackClick = onDismissUpdateModal,
            )
        }
        if (appointmentsUiState.addAppointmentDialogIsOpen) {
            CreateAppointmentDialog(
                ownerSummaryUiState =  ownerSummaryUiState,
                petUiState =  petUiState,
                uiState = createAppointmentsUiState,
                groomerOptions = createAppointmentsUiState.groomerList,
                serviceOptions = createAppointmentsUiState.availableServices,
                onDismiss = onCloseCreateAppointmentDialog,
                onCreateAppointment = {onCreateAppointment(petUiState.pet.id)},
                onServiceSelected = onServiceSelected,
                onGroomerSelected = onGroomerSelected,
                onAppointmentDateChange = onAppointmentDateChange,
                onAppointmentTimeChange = onAppointmentTimeChange,
                onNotesChange = onNotesChange
            )
        }
    }
}


@OptIn(ExperimentalUuidApi::class)
@Preview(showBackground = true)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun OwnerSummaryScreenPreview() {
    SemestaUIKitTheme() {
        OwnerSummaryScreen(
            ownerSummaryUiState = OwnerSummaryUiState(
                ownerFirstName = "Jimmie",
                ownerLastName = "Smith",
                ownerEmail = "j.smith@customer.com",
                ownerPhoneNumber = "777-777-7777",
                ownerPhotoUrl = "https://images.unsplash.com/photo-1594283255808-ee728c775ba6?q=80&w=749&auto=format&fit=crop"
            ),
            onDeleteCustomerClick = {},
            onDismissDeleteCustomerClick = {},
            onConfirmDeleteCustomer = {},
            petsUiState = OwnerPetsUistate(),
            updateCustomerUiState = UpdateCustomerUiState(),
            onUpdateFirstName = {},
            onUpdateLastName = {},
            onUpdateEmail = {},
            onUpdatePhoneNumber = {},
            onUpdatePhotoUrl = {},
            onUpdateSave = {},
            onDismissUpdateModal = {},
            onBackClick = {},
            onEditCustomerClick = {},
            onSendInvoiceClick = {},
            onAddPetClick = {},
            snackbarHostState = SnackbarHostState(),
            onViewPet = {},
            appointmentsUiState = AppointmentsUiState(),
            createAppointmentsUiState = CreateAppointmentUiState(),
            onCloseCreateAppointmentDialog = {},
            onServiceSelected = {},
            onGroomerSelected = {},
            onAppointmentDateChange = {},
            onAppointmentTimeChange = {},
            onNotesChange = {},
            onBookPet = {},
            onCreateAppointment = {},
            petUiState = PetUiState(),
            dashboardUiState = DashboardUiState()
        )
    }
}
