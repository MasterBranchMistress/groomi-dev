package com.dev.groomi.customers.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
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
import com.dev.groomi.appointment.viewmodel.AppointmentsViewModel
import com.dev.groomi.appointment.viewmodel.CreateAppointmentViewModel
import com.dev.groomi.customers.ui.OwnerSummaryScreen
import com.dev.groomi.customers.viewmodel.OwnerSummaryViewModel
import com.dev.groomi.customers.viewmodel.UpdateCustomerViewModel
import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.pets.viewmodel.OwnersPetsViewModel
import com.dev.groomi.pets.viewmodel.PetViewModel
import com.dev.groomi.shared.navigation.Screen
import kotlinx.coroutines.launch
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun OwnerSummaryRoute(
    navController: NavController,
    customerId: UUID
) {
    val viewModel: OwnerSummaryViewModel = hiltViewModel()
    val petsViewModel: OwnersPetsViewModel =  hiltViewModel()
    val appointmentsViewModel: AppointmentsViewModel =  hiltViewModel()
    val createAppointmentViewModel: CreateAppointmentViewModel =  hiltViewModel()
    val petViewModel: PetViewModel = hiltViewModel()
    val updateCustomerViewModel: UpdateCustomerViewModel = hiltViewModel()
    val dashboardViewModel: DashboardViewModel =  hiltViewModel()
    val ownerSummaryUiState by viewModel.uiState.collectAsState()
    val petUiState by petViewModel.uiState.collectAsStateWithLifecycle()
    val petsUiState by petsViewModel.uiState.collectAsState()
    val appointmentUiState by appointmentsViewModel.appointmentsUiState.collectAsStateWithLifecycle()
    val createAppointmentUiState by createAppointmentViewModel.uiState.collectAsStateWithLifecycle()
    val updateCustomerUiState by updateCustomerViewModel.uiState.collectAsState()
    val dashboardUiState by dashboardViewModel.uiState.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        dashboardViewModel.loadUserDashboard()
    }

    LaunchedEffect(customerId) {
            viewModel.loadPetOwnerInformation(customerId)
            petsViewModel.readOwnersPets(customerId)
    }


    OwnerSummaryScreen(
        ownerSummaryUiState = ownerSummaryUiState,
        petsUiState = petsUiState,
        updateCustomerUiState = updateCustomerUiState,
        onBackClick = { navController.popBackStack() },
        onEditCustomerClick = {
            updateCustomerViewModel.initialize(ownerSummaryUiState)
            viewModel.openUpdateCustomerModal()
        },
        onBookPet = { petId ->
            Log.d("BookPetFlow", "Starting booking flow")
            Log.d("BookPetFlow", "Pet ID: $petId")
            Log.d("BookPetFlow", "Business ID: ${dashboardUiState.businessId}")
            Log.d("BookPetFlow", "Business Group ID: ${dashboardUiState.businessGroupId}")

            Log.d("BookPetFlow", "Reading pet...")
            petViewModel.readPet(petId)

            Log.d("BookPetFlow", "Loading available services...")
            createAppointmentViewModel.onLoadAvailableServices(
                dashboardUiState.businessId
            )

            Log.d("BookPetFlow", "Loading groomers...")
            createAppointmentViewModel.onLoadGroomers(
                dashboardUiState.businessGroupId
            )

            Log.d("BookPetFlow", "Opening appointment dialog...")
            appointmentsViewModel.openAddAppointmentDialog(petId)

            Log.d("BookPetFlow", "Booking flow dispatched")
        },
        onAddPetClick = { customerId -> navController.navigate("add-pet/$customerId") },
        onViewPet = { petId ->
            petViewModel.readPet(petId)
            navController.navigate("pets/$petId")
        },
        onConfirmDeleteCustomer = {
            viewModel.dismissDeleteCustomerModal()
            viewModel.deleteCustomer(
                customerId,
                {
                    navController.navigate(Screen.DeleteCustomerSuccess.route) {
                        popUpTo(Screen.Customer.route) {
                            inclusive = false
                        }
                    }
                },
                { error ->
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = error
                        )
                    }
                }
            )

        },
        onDeleteCustomerClick = viewModel::openDeleteCustomerModal,
        onDismissDeleteCustomerClick = viewModel::dismissDeleteCustomerModal,
        onUpdateFirstName = updateCustomerViewModel::onFirstNameChange,
        onUpdateLastName = updateCustomerViewModel::onLastNameChange,
        onUpdateEmail = updateCustomerViewModel::onEmailChange,
        onUpdatePhoneNumber = updateCustomerViewModel::onPhoneNumberChange,
        onUpdatePhotoUrl = updateCustomerViewModel::onPhotoUrlChange,
        onUpdateSave = {
            updateCustomerViewModel.updateCustomer(
                customerId,
                {
                    viewModel.dismissUpdateCustomerModal()
                    navController.navigate(Screen.UpdateCustomerSuccess.route)
                },
                { error ->
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = error
                        )
                    }
                }
            )
        },
        onDismissUpdateModal = viewModel::dismissUpdateCustomerModal,
        snackbarHostState = snackbarHostState,
        appointmentsUiState = appointmentUiState,
        createAppointmentsUiState = createAppointmentUiState,
        onCloseCreateAppointmentDialog = appointmentsViewModel::closeAppointmentDialog,
        onServiceSelected = createAppointmentViewModel::onServiceIdsChange,
        onGroomerSelected = createAppointmentViewModel::onAssignedGroomerIdChange,
        onAppointmentDateChange = createAppointmentViewModel::onAppointmentDateChange,
        onAppointmentTimeChange = createAppointmentViewModel::onAppointmentTimeChange,
        onNotesChange = createAppointmentViewModel::onNotesChange,
        onCreateAppointment = {petId ->
            createAppointmentViewModel.onCreateAppointment(
                dashboardUiState.businessId,
                customerId,
                petId,
                onSuccess = {
                    appointmentsViewModel.closeAppointmentDialog()
                    scope.launch {
                        snackbarHostState.showSnackbar("Appointment created successfully.")
                    }
                    createAppointmentViewModel.onReset()
                },
                onFailure = {
                    scope.launch {
                        snackbarHostState.showSnackbar("Failed to create appointment. Please try again later.")
                    }
                }
            )
        },
        onSendInvoiceClick = {},
        petUiState = petUiState,
        dashboardUiState = dashboardUiState
    )
}

