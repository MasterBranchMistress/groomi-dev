package com.dev.groomi.appointment.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.dev.groomi.appointment.viewmodel.AppointmentsViewModel
import com.dev.groomi.appointment.viewmodel.CreateAppointmentViewModel
import com.dev.groomi.dashboard.ui.schedule.ScheduleScreen
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppointmentsRoute(
    navController: NavController
) {
    val viewModel: AppointmentsViewModel = hiltViewModel()
    val createAppointmentViewModel: CreateAppointmentViewModel =  hiltViewModel()
    val uiState by viewModel.appointmentsUiState.collectAsStateWithLifecycle()
    val createAppointmentUiState by createAppointmentViewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    ScheduleScreen(
        modifier = Modifier,
        snackbarHostState = snackbarHostState,
        uiState = uiState,
        onAddAppointment = viewModel::openAddAppointmentDialog,
        createAppointmentsUiState = createAppointmentUiState,
        onCloseCreateAppointmentDialog = viewModel::closeAppointmentDialog,
        onCustomerSelected = createAppointmentViewModel::onCustomerIdChange,
        onPetSelected = createAppointmentViewModel::onPetIdChange,
        onServiceSelected = createAppointmentViewModel::onServiceIdsChange,
        onGroomerSelected = createAppointmentViewModel::onAssignedGroomerIdChange,
        onAppointmentDateChange = createAppointmentViewModel::onAppointmentDateChange,
        onAppointmentTimeChange = createAppointmentViewModel::onAppointmentTimeChange,
        onNotesChange = createAppointmentViewModel::onNotesChange,
    )
}

