package com.dev.groomi.employees.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dev.groomi.dashboard.viewmodel.DashboardViewModel
import com.dev.groomi.employees.ui.EmployeeSummaryScreen
import com.dev.groomi.employees.viewmodel.ReadEmployeeViewModel
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.dev.groomi.appointment.viewmodel.AppointmentsViewModel
import com.dev.groomi.appointment.viewmodel.ReadEmployeeScheduleViewModel
import com.dev.groomi.appointment.viewmodel.UpdateAppointmentViewModel
import com.dev.groomi.employees.viewmodel.DeleteEmployeeViewModel
import com.dev.groomi.employees.viewmodel.UpdateEmployeeViewModel
import com.dev.groomi.shared.navigation.Screen
import kotlinx.coroutines.launch
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun EmployeeSummaryRoute(
    navController: NavController,
    userId: UUID
) {
    val viewModel: ReadEmployeeViewModel = hiltViewModel()
    val appointmentsViewModel: AppointmentsViewModel =  hiltViewModel()
    val updateEmployeeViewModel: UpdateEmployeeViewModel = hiltViewModel()
    val dashboardViewModel: DashboardViewModel = hiltViewModel()
    val deleteEmployeeViewModel: DeleteEmployeeViewModel =  hiltViewModel()
    val readEmployeeScheduleViewModel: ReadEmployeeScheduleViewModel =  hiltViewModel()
    val updateAppointmentViewModel: UpdateAppointmentViewModel = hiltViewModel()
    val updateEmployeeUiState by updateEmployeeViewModel.uiState.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsState()
    val dashboardUiState by dashboardViewModel.uiState.collectAsStateWithLifecycle()
    val deleteEmployeeUiState by deleteEmployeeViewModel.uiState.collectAsStateWithLifecycle()
    val employeeScheduleUiState by readEmployeeScheduleViewModel.uiState.collectAsStateWithLifecycle()
    val appointmentsUiState by appointmentsViewModel.appointmentsUiState.collectAsStateWithLifecycle()
    val updateAppointmentUiState by updateAppointmentViewModel.uiState.collectAsStateWithLifecycle()

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(userId) {
        dashboardViewModel.loadUserDashboard()
        viewModel.onReadEmployee(userId)
    }

    EmployeeSummaryScreen(
        readEmployeeUiState = uiState,
        snackbarHostState = snackbarHostState,
        dashboardUiState = dashboardUiState,
        onBackClick = { navController.popBackStack() },
        onEditEmployee = {
            updateEmployeeViewModel.onLoadUserInfo(userId)
            dashboardUiState.businessGroupId?.let { businessGroupId ->
                updateEmployeeViewModel.onLoadBusinesses(
                    businessGroupId
                )
            }
            updateEmployeeViewModel.onOpenUpdateEmployeeDialog()
        },
        onViewSchedule = { readEmployeeScheduleViewModel.onOpenEmployeeScheduleDialog(userId) },
        updateEmployeeUiState = updateEmployeeUiState,
        onDismissUpdateEmployeeDialog = updateEmployeeViewModel::onCloseUpdateEmployeeDialog,
        onUpdateEmployeeFirstNameChange = updateEmployeeViewModel::onUpdateEmployeeFirstNameChange,
        onUpdateEmployeeLastNameChange = updateEmployeeViewModel::onUpdateEmployeeLastNameChange,
        onUpdateEmployeeEmailChange = updateEmployeeViewModel::onUpdateEmployeeEmailChange,
        onUpdateEmployeePhoneNumberChange = updateEmployeeViewModel::onUpdateEmployeePhoneNumberChange,
        onUpdateEmployeeBusinessIdChange = updateEmployeeViewModel::onUpdateEmployeeBusinessIdChange,
        onUpdateEmployeeUserTypeChange = updateEmployeeViewModel::onUpdateEmployeeUserTypeChange,
        onUpdateEmployee = {
            updateEmployeeViewModel.onUpdateEmployee(updateEmployeeUiState.businessId)
            updateEmployeeViewModel.onCloseUpdateEmployeeDialog()
            scope.launch {
                snackbarHostState.showSnackbar("User has been updated successfully.")
            }
        },
        onRemoveEmployee = {
            deleteEmployeeViewModel.onLoadUser(userId)
            deleteEmployeeViewModel.onOpenDeleteEmployeeDialog()
        },
        deleteEmployeeUiState = deleteEmployeeUiState,
        onDismissDeleteEmployeeDialog = deleteEmployeeViewModel::onCloseDeleteEmployeeDialog,
        onDeleteEmployee = {
            deleteEmployeeViewModel.onDeleteEmployee(userId)
            deleteEmployeeViewModel.onCloseDeleteEmployeeDialog()
            scope.launch {
                snackbarHostState.showSnackbar("Employee has been removed from this business")
            }
        },
        employeeScheduleUiState = employeeScheduleUiState,
        onDismissViewEmployeeScheduleDialog = readEmployeeScheduleViewModel::onCloseEmployeeScheduleDialog,
        onOpenUpdateAppointmentDialog = { appointmentId ->
            updateAppointmentViewModel.initialize(appointmentId, dashboardUiState.businessId)
            appointmentsViewModel.onOpenUpdateDialog()
        },
        updateAppointmentUiState = updateAppointmentUiState,
        onUpdateAppointment = {
            updateAppointmentViewModel.onUpdateAppointment(
                onSuccess = {
                    appointmentsViewModel.onCloseUpdateDialog()
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            "Appointment Updated Successfully"
                        )
                    }
                },
                onFailure = {
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            "Something went wrong. Cannot update Appointment at this time."
                        )
                    }
                }
            )
        },
        onAppointmentStatusChange = updateAppointmentViewModel::onStatusChange,
        onDismissUpdateAppointmentDialog = appointmentsViewModel::onCloseUpdateDialog,
        onServiceSelected = updateAppointmentViewModel::onServiceIdsChange,
        onAppointmentDateChange = updateAppointmentViewModel::onAppointmentDateChange,
        onAppointmentTimeChange = updateAppointmentViewModel::onAppointmentTimeChange,
        onCancellationReasonChange = updateAppointmentViewModel::onCancellationReasonChange,
        onAppointmentNotesChange = updateAppointmentViewModel::onNotesChange,
        onGroomerSelected = updateAppointmentViewModel::onAssignedGroomerIdChange,
        appointmentsUiState = appointmentsUiState,
    )
}

