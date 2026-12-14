package com.dev.groomi.dashboard.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.appointment.viewmodel.AppointmentsViewModel
import com.dev.groomi.appointment.viewmodel.CreateAppointmentViewModel
import com.dev.groomi.customers.viewmodel.AllOwnersViewModel
import com.dev.groomi.dashboard.ui.DashboardScreen
import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.shared.navigation.Screen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DashboardRoute(
    navController: NavController,
    viewModel: DashboardViewModel = hiltViewModel(),
    customerViewModel: AllOwnersViewModel = hiltViewModel(),
    appointmentsViewModel: AppointmentsViewModel =  hiltViewModel(),
    createAppointmentViewModel: CreateAppointmentViewModel =  hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val customersUiState by customerViewModel.uiState.collectAsStateWithLifecycle()
    val appointmentsUiState by appointmentsViewModel.appointmentsUiState.collectAsStateWithLifecycle()
    val createAppointmentUiState by createAppointmentViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadUserDashboard()
        customerViewModel.readAllPetOwners()
    }
    LaunchedEffect(uiState.businessId) {
        uiState.businessId?.let { businessId ->
            appointmentsViewModel.readAllAppointments(businessId)
        }
    }
    val snackbarHostState = remember { SnackbarHostState() }

    DashboardScreen(
        onAppointmentClick = {},
        onViewSchedule = {},
        onViewServices = {
            uiState.businessId.let { businessId ->
                navController.navigate(
                    "services/$businessId"
                )
            }
        },
        onAddCustomer = {
            navController.navigate(Screen.AddCustomer.route)
        },
        snackbarHostState = snackbarHostState,
        onAddAppointment = appointmentsViewModel::openAddAppointmentDialog,
        customersUiState = customersUiState,
        onCustomerSelected = { customerId ->
            navController.navigate(
                Screen.Customer.route.replace(
                    "{customerId}", customerId.toString()
                )
            )
        },
        appointmentsUiState = appointmentsUiState,
        createAppointmentUiState = createAppointmentUiState,
        onCloseCreateAppointmentDialog = appointmentsViewModel::closeAppointmentDialog,
        onCreateAppointment = appointmentsViewModel::openAddAppointmentDialog,
        onPetSelected = createAppointmentViewModel::onPetIdChange,
        onGroomerSelected = createAppointmentViewModel::onAssignedGroomerIdChange,
        onServiceSelected = createAppointmentViewModel::onServiceIdsChange,
        onAppointmentDateChange = createAppointmentViewModel::onAppointmentDateChange,
        onAppointmentTimeChange = createAppointmentViewModel::onAppointmentTimeChange,
        onNotesChange = createAppointmentViewModel::onNotesChange
    )
}