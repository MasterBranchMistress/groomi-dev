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
import com.dev.groomi.dashboard.ui.schedule.ScheduleScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppointmentsRoute(
    navController: NavController
) {
    val viewModel: AppointmentsViewModel = hiltViewModel()
    val uiState by viewModel.appointmentsUiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    ScheduleScreen(
        modifier = Modifier,
        snackbarHostState = snackbarHostState,
        uiState = uiState,
        onAddAppointment = {},
    )
}

