package com.dev.groomi.employees.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.groomi.appointment.viewmodel.AppointmentsUiState
import com.dev.groomi.appointment.viewmodel.ReadEmployeeScheduleUiState
import com.dev.groomi.appointment.viewmodel.UpdateAppointmentUiState
import com.dev.groomi.dashboard.dto.dashboard_summary.AppointmentStatus
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.employees.ui.components.employee_summary.EmployeeActionsSection
import com.dev.groomi.employees.ui.components.employee_summary.EmployeeBusinessSection
import com.dev.groomi.employees.ui.components.employee_summary.EmployeeProfileHeader
import com.dev.groomi.employees.ui.modals.DeleteEmployeeDialog
import com.dev.groomi.employees.ui.modals.ReadEmployeeScheduleDialog
import com.dev.groomi.employees.ui.modals.UpdateEmployeeDialog
import com.dev.groomi.employees.viewmodel.CreateEmployeeUiState
import com.dev.groomi.employees.viewmodel.DeleteEmployeeUiState
import com.dev.groomi.employees.viewmodel.ReadEmployeeUiState
import com.dev.groomi.employees.viewmodel.UpdateEmployeeUiState
import com.dev.groomi.shared.enums.UserType
import com.dev.groomi.shared.enums.isDarkTheme
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeSummaryScreen(
    readEmployeeUiState: ReadEmployeeUiState,
    updateEmployeeUiState: UpdateEmployeeUiState,
    dashboardUiState: DashboardUiState,
    deleteEmployeeUiState: DeleteEmployeeUiState,
    employeeScheduleUiState: ReadEmployeeScheduleUiState,
    updateAppointmentUiState: UpdateAppointmentUiState,
    appointmentsUiState: AppointmentsUiState,
    snackbarHostState: SnackbarHostState,
    onBackClick: () -> Unit,
    onEditEmployee: (UUID) -> Unit,
    onViewSchedule: (UUID) -> Unit,
    onDismissUpdateEmployeeDialog: () -> Unit,
    onUpdateEmployeeFirstNameChange: (String) -> Unit,
    onUpdateEmployeeLastNameChange: (String) -> Unit,
    onUpdateEmployeeEmailChange: (String) -> Unit,
    onUpdateEmployeePhoneNumberChange: (String?) -> Unit,
    onUpdateEmployeeBusinessIdChange: (UUID) -> Unit,
    onRemoveEmployee: (UUID) -> Unit,
    onUpdateEmployeeUserTypeChange: (UserType) -> Unit,
    onDismissDeleteEmployeeDialog: () -> Unit,
    onDismissViewEmployeeScheduleDialog: () -> Unit,
    onOpenUpdateAppointmentDialog: (UUID) -> Unit,
    onUpdateEmployee: () -> Unit,
    onUpdateAppointment: () -> Unit,
    onAppointmentStatusChange: (AppointmentStatus) -> Unit,
    onDismissUpdateAppointmentDialog: () -> Unit,
    onServiceSelected: (List<UUID>) -> Unit,
    onAppointmentDateChange: (LocalDate?) -> Unit,
    onAppointmentTimeChange: (LocalTime?) -> Unit,
    onCancellationReasonChange: (String) -> Unit,
    onAppointmentNotesChange: (String) -> Unit,
    onGroomerSelected: (UUID?) -> Unit,
    onDeleteEmployee: () -> Unit
) {
    SemestaNewsAppTheme(
        darkTheme = dashboardUiState.themePreference.isDarkTheme()
    ) {
        Scaffold(
            snackbarHost = {
                GroomiSnackbarHost(snackbarHostState)
            },
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text("Employee Details")
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->

            GroomiScreenBackground ()
                EmployeeSummaryContent(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    uiState = readEmployeeUiState,
                    onEditEmployee = {
                        onEditEmployee(readEmployeeUiState.userId)
                    },
                    onViewSchedule = {
                        onViewSchedule(readEmployeeUiState.userId)
                    },
                    onRemoveEmployee = {
                        onRemoveEmployee(readEmployeeUiState.userId)
                    }
                )
        }
        if(updateEmployeeUiState.updateEmployeeDialogIsOpen){
            UpdateEmployeeDialog(
                uiState = updateEmployeeUiState,
                onDismiss = onDismissUpdateEmployeeDialog,
                onFirstNameChange = onUpdateEmployeeFirstNameChange,
                onLastNameChange = onUpdateEmployeeLastNameChange,
                onEmailChange = onUpdateEmployeeEmailChange,
                onPhoneNumberChange = onUpdateEmployeePhoneNumberChange,
                onBusinessIdChange = onUpdateEmployeeBusinessIdChange,
                onUserTypeChange = onUpdateEmployeeUserTypeChange,
                onSave = onUpdateEmployee
            )
        }
        if(deleteEmployeeUiState.deleteEmployeeDialogIsOpen){
            DeleteEmployeeDialog(
                deleteEmployeeUiState = deleteEmployeeUiState,
                onDismiss = onDismissDeleteEmployeeDialog,
                onConfirmDelete = onDeleteEmployee
            )
        }
        if(employeeScheduleUiState.viewScheduleDialogIsOpen){
            ReadEmployeeScheduleDialog(
                uiState = employeeScheduleUiState,
                onDismiss = onDismissViewEmployeeScheduleDialog,
                onOpenUpdateAppointmentDialog = onOpenUpdateAppointmentDialog,
                updateAppointmentUiState = updateAppointmentUiState,
                onUpdateAppointment = onUpdateAppointment,
                onServiceSelected = onServiceSelected,
                onGroomerSelected = onGroomerSelected,
                onAppointmentDateChange = onAppointmentDateChange,
                onAppointmentTimeChange = onAppointmentTimeChange,
                onAppointmentStatusChange = onAppointmentStatusChange,
                onCancellationReasonChange = onCancellationReasonChange,
                onAppointmentNotesChange = onAppointmentNotesChange,
                onDismissUpdateAppointmentDialog = onDismissUpdateAppointmentDialog,
                appointmentsUiState = appointmentsUiState
            )
        }
    }
}

@Composable
private fun EmployeeSummaryContent(
    modifier: Modifier = Modifier,
    uiState: ReadEmployeeUiState,
    onEditEmployee: () -> Unit,
    onViewSchedule: () -> Unit,
    onRemoveEmployee: () -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            horizontal = 20.dp,
            vertical = 16.dp
        ),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            EmployeeProfileHeader(
                uiState = uiState
            )
        }

        item {
            EmployeeBusinessSection(
                uiState = uiState
            )
        }

        item {
            EmployeeActionsSection(
                onEditEmployee = onEditEmployee,
                onViewSchedule = onViewSchedule,
                onRemoveEmployee = onRemoveEmployee,
            )
        }
    }
}
