package com.dev.groomi.dashboard.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.appointment.viewmodel.AppointmentsViewModel
import com.dev.groomi.appointment.viewmodel.CreateAppointmentViewModel
import com.dev.groomi.appointment.viewmodel.UpdateAppointmentViewModel
import com.dev.groomi.business.viewmodel.AllBusinessesViewModel
import com.dev.groomi.customers.viewmodel.AllOwnersViewModel
import com.dev.groomi.dashboard.ui.DashboardScreen
import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.shared.navigation.Screen
import kotlinx.coroutines.launch

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DashboardRoute(
    navController: NavController,
    viewModel: DashboardViewModel = hiltViewModel(),
    customerViewModel: AllOwnersViewModel = hiltViewModel(),
    appointmentsViewModel: AppointmentsViewModel =  hiltViewModel(),
    createAppointmentViewModel: CreateAppointmentViewModel =  hiltViewModel(),
    updateAppointmentViewModel: UpdateAppointmentViewModel =  hiltViewModel(),
    allBusinessesViewModel: AllBusinessesViewModel =  hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val customersUiState by customerViewModel.uiState.collectAsStateWithLifecycle()
    val appointmentsUiState by appointmentsViewModel.appointmentsUiState.collectAsStateWithLifecycle()
    val updateAppointmentUiState by updateAppointmentViewModel.uiState.collectAsStateWithLifecycle()
    val allBusinessesUiState by allBusinessesViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadUserDashboard()
        customerViewModel.readAllPetOwners()
    }
    LaunchedEffect(uiState.businessId) {
        uiState.businessId?.let { businessId ->
            appointmentsViewModel.readAllAppointments(businessId)
        }
        uiState.businessGroupId?.let{ businessGroupId ->
            allBusinessesViewModel.onLoadAllBusinesses(businessGroupId)
        }
    }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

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
        onAddAppointment = {},
        customersUiState = customersUiState,
        onCustomerSelected = { customerId ->
            navController.navigate(
                Screen.Customer.route.replace(
                    "{customerId}", customerId.toString()
                )
            )
        },
        appointmentsUiState = appointmentsUiState,
        onSearchQueryChange = appointmentsViewModel::onSearchQueryChange,
        onSelectedFilterChange = appointmentsViewModel::onSelectFilterChange,
        updateAppointmentUiState = updateAppointmentUiState,
        onOpenUpdateAppointmentDialog = { appointmentId ->
            updateAppointmentViewModel.initialize(appointmentId, uiState.businessId)
            appointmentsViewModel.onOpenUpdateDialog()
        },
        onServiceSelected = updateAppointmentViewModel::onServiceIdsChange,
        onNotesChange = updateAppointmentViewModel::onNotesChange,
        onGroomerSelected = updateAppointmentViewModel::onAssignedGroomerIdChange,
        onAppointmentTimeChange = updateAppointmentViewModel::onAppointmentTimeChange,
        onAppointmentDateChange = updateAppointmentViewModel::onAppointmentDateChange,
        onDismissUpdateAppointmentDialog = appointmentsViewModel::onCloseUpdateDialog,
        onUpdateAppointment = {
            updateAppointmentViewModel.onUpdateAppointment(
                onSuccess = {
                    appointmentsViewModel.onCloseUpdateDialog()
                    scope.launch {
                        snackbarHostState.showSnackbar("Appointment Successfully Updated")
                    }
                },
                onFailure = { message ->
                    scope.launch {
                        snackbarHostState.showSnackbar("Appointment Could Not Be Updated. Please try again later. $message")
                    }
                }
            )
        },
        onAppointmentStatusChange = updateAppointmentViewModel::onStatusChange,
        onCancellationReasonChange = updateAppointmentViewModel::onCancellationReasonChange,
        dashboardUiState = uiState,
        onEditPersonalInformation = {},
        allBusinessesUiState = allBusinessesUiState,
        onBusinessClick = {
            businessId ->
            Log.d("BUSINESS CLICKED: ", businessId.toString())
        }
    )
}