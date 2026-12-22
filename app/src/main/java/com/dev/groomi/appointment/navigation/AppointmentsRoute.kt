package com.dev.groomi.appointment.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.appointment.viewmodel.AppointmentsViewModel
import com.dev.groomi.appointment.viewmodel.CreateAppointmentViewModel
import com.dev.groomi.appointment.viewmodel.UpdateAppointmentViewModel
import com.dev.groomi.dashboard.ui.schedule.ScheduleScreen
import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.pets.viewmodel.OwnersPetsViewModel
import com.dev.groomi.services.viewmodel.ServicesViewModel
import kotlinx.coroutines.launch

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppointmentsRoute(
    navController: NavController
) {
    val viewModel: AppointmentsViewModel = hiltViewModel()
    val createAppointmentViewModel: CreateAppointmentViewModel =  hiltViewModel()
    val serviceViewModel: ServicesViewModel = hiltViewModel()
    val ownerViewModel: OwnersPetsViewModel =  hiltViewModel()
    val updateAppointmentViewModel: UpdateAppointmentViewModel = hiltViewModel()
    val dashboardViewModel: DashboardViewModel =  hiltViewModel()
    val uiState by viewModel.appointmentsUiState.collectAsStateWithLifecycle()
    val serviceUiState by serviceViewModel.uiState.collectAsStateWithLifecycle()
    val dashboardUiState by dashboardViewModel.uiState.collectAsStateWithLifecycle()
    val createAppointmentUiState by createAppointmentViewModel.uiState.collectAsStateWithLifecycle()
    val updateAppointmentUiState by updateAppointmentViewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        dashboardViewModel.loadUserDashboard()
    }
    LaunchedEffect(dashboardUiState.businessId) {
        serviceViewModel.readAllServices(dashboardUiState.businessId)
    }

    val scope = rememberCoroutineScope()

    ScheduleScreen(
        modifier = Modifier,
        snackbarHostState = snackbarHostState,
        uiState = uiState,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onSelectedFilterChange = viewModel::onSelectFilterChange,
        onOpenUpdateAppointmentDialog = { appointmentId ->
            updateAppointmentViewModel.initialize(appointmentId, dashboardUiState.businessId)
            viewModel.onOpenUpdateDialog()
        },
        onOpenDeleteAppointmentModal = {},
        updateAppointmentUiState = updateAppointmentUiState,
        onServiceSelected = updateAppointmentViewModel::onServiceIdsChange,
        onGroomerSelected = updateAppointmentViewModel::onAssignedGroomerIdChange,
        onNotesChange = updateAppointmentViewModel::onNotesChange,
        onAppointmentTimeChange = updateAppointmentViewModel::onAppointmentTimeChange,
        onAppointmentDateChange = updateAppointmentViewModel::onAppointmentDateChange,
        onDismissUpdateAppointmentDialog = viewModel::onCloseUpdateDialog,
        onUpdateAppointment = {
            updateAppointmentViewModel.onUpdateAppointment(
                onSuccess = {
                    viewModel.readAllAppointments(dashboardUiState.businessId)
                    viewModel.onCloseUpdateDialog()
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
    )
}

