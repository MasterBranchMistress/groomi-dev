package com.dev.groomi.employees.ui.modals

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.dev.groomi.appointment.ui.components.AppointmentCardFull
import com.dev.groomi.appointment.ui.modals.UpdateAppointmentDialog
import com.dev.groomi.appointment.viewmodel.AppointmentsUiState
import com.dev.groomi.appointment.viewmodel.ReadEmployeeScheduleUiState
import com.dev.groomi.appointment.viewmodel.UpdateAppointmentUiState
import com.dev.groomi.dashboard.dto.dashboard_summary.AppointmentStatus
import com.dev.groomi.shared.ui.components.datepickers.EmployeeCalendar
import com.dev.groomi.shared.utils.toLocalDateTimeOrNull
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.UUID


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ReadEmployeeScheduleDialog(
    uiState: ReadEmployeeScheduleUiState,
    updateAppointmentUiState: UpdateAppointmentUiState,
    appointmentsUiState: AppointmentsUiState,
    onUpdateAppointment: () -> Unit,
    onServiceSelected: (List<UUID>) -> Unit,
    onGroomerSelected: (UUID?) -> Unit,
    onAppointmentDateChange: (LocalDate?) -> Unit,
    onAppointmentTimeChange: (LocalTime?) -> Unit,
    onAppointmentStatusChange: (AppointmentStatus) -> Unit,
    onCancellationReasonChange: (String) -> Unit,
    onAppointmentNotesChange: (String) -> Unit,
    onDismissUpdateAppointmentDialog: () -> Unit,
    onOpenUpdateAppointmentDialog: (UUID) -> Unit,
    onDismiss: () -> Unit
) {
    val appointments = uiState.appointments.orEmpty()

    var selectedDate by remember {
        mutableStateOf(LocalDate.now())
    }

    // Convert appointment timestamps into calendar dates.
    val appointmentDates = remember(appointments) {
        appointments.mapNotNull { appointment ->
            appointment.appointmentDate.toLocalDateTimeOrNull()?.toLocalDate()
        }.toSet()
    }

    // Only show appointments belonging to the selected calendar date.
    val selectedAppointments = remember(appointments, selectedDate) {
        appointments
            .filter { appointment ->
                appointment.appointmentDate.toLocalDateTimeOrNull()?.toLocalDate() == selectedDate
            }
            .sortedBy { it.appointmentDate }
    }

    if(appointmentsUiState.updateAppointmentDialogIsOpen){
        UpdateAppointmentDialog(
            uiState = updateAppointmentUiState,
            onDismiss = onDismissUpdateAppointmentDialog,
            onUpdateAppointment = onUpdateAppointment,
            onServiceSelected = onServiceSelected,
            onGroomerSelected = onGroomerSelected,
            onAppointmentDateChange = onAppointmentDateChange,
            onAppointmentTimeChange = onAppointmentTimeChange,
            onStatusChange = onAppointmentStatusChange,
            onCancellationReasonChange = onCancellationReasonChange,
            onNotesChange = onAppointmentNotesChange
        )
    }

    BasicAlertDialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = AlertDialogDefaults.TonalElevation
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Close schedule"
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Employee Schedule",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = uiState.employeeName,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                HorizontalDivider()

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    // Employee information
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = uiState.employeeName,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )

                        Text(
                            text = uiState.employeeEmail,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Text(
                            text = "${appointments.size} total appointments",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    HorizontalDivider()

                    // Calendar section
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Schedule Calendar",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )

                        EmployeeCalendar(
                            selectedDate = selectedDate,
                            appointmentDates = appointmentDates,
                            onDateSelected = { date ->
                                selectedDate = date
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    HorizontalDivider()

                    // Selected date appointments
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = selectedDate.format(
                                        DateTimeFormatter.ofPattern("EEEE")
                                    ),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold
                                )

                                Text(
                                    text = selectedDate.format(
                                        DateTimeFormatter.ofPattern("MMMM d, yyyy")
                                    ),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Text(
                                text = "${selectedAppointments.size} appointments",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        when {
                            uiState.isLoading -> {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 32.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    CircularProgressIndicator()
                                }
                            }

                            !uiState.error.isNullOrBlank() -> {
                                Text(
                                    text = uiState.error.orEmpty(),
                                    color = MaterialTheme.colorScheme.error,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }

                            selectedAppointments.isEmpty() -> {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 32.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.EventAvailable,
                                            contentDescription = null,
                                            modifier = Modifier.size(40.dp),
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                                        )

                                        Text(
                                            text = "No appointments scheduled",
                                            style = MaterialTheme.typography.titleSmall
                                        )

                                        Text(
                                            text = "There are no recorded appointments for this date.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }

                            else -> {
                                selectedAppointments.forEach { appointment ->
                                    AppointmentCardFull(
                                        appointment = appointment,
                                        onOpenUpdateDialog = { onOpenUpdateAppointmentDialog(appointment.id) },
                                        onDelete = {}
                                    )
                                }
                            }
                        }
                    }
                }

                // Bottom action
                HorizontalDivider()

                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text("Close Schedule")
                }
            }
        }
    }
}
