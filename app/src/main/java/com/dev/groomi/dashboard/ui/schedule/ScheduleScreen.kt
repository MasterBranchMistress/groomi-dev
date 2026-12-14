package com.dev.groomi.dashboard.ui.schedule

import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dev.groomi.appointment.ui.components.AppointmentCardFull
import com.dev.groomi.appointment.ui.components.dropdown_dto.ServiceDropdownOption
import com.dev.groomi.appointment.ui.modals.CreateAppointmentDialog
import com.dev.groomi.appointment.viewmodel.AppointmentsUiState
import com.dev.groomi.appointment.viewmodel.CreateAppointmentUiState
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import java.time.LocalDate
import java.util.UUID


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ScheduleScreen(
    uiState: AppointmentsUiState,
    createAppointmentsUiState: CreateAppointmentUiState,
    onAddAppointment: () -> Unit,
    onCloseCreateAppointmentDialog: () -> Unit,
    modifier: Modifier,
    snackbarHostState: SnackbarHostState,
    onCustomerSelected: (UUID) -> Unit,
    onPetSelected: (UUID) -> Unit,
    onServiceSelected: (List<ServiceDropdownOption>) -> Unit,
    onGroomerSelected: (UUID?) -> Unit,
    onAppointmentDateChange: (LocalDate) -> Unit,
    onAppointmentTimeChange: (String) -> Unit,
    onNotesChange: (String) -> Unit
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        snackbarHost = {
            GroomiSnackbarHost(hostState = snackbarHostState)
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddAppointment,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add appointment"
                )
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) {  _ ->
        GroomiScreenBackground()
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Text(
                text = "Manage Schedule",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            when {
                uiState.isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                uiState.error.isNotBlank() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = uiState.error,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }

                uiState.appointments.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No appointments yet")
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(
                            horizontal = 16.dp,
                            vertical = 8.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = uiState.appointments,
                            key = { it.id }
                        ) { appointment ->
                            AppointmentCardFull(appointment = appointment)
                        }
                    }
                }
            }
            if (uiState.addAppointmentDialogIsOpen) {
                CreateAppointmentDialog(
                    uiState = createAppointmentsUiState,
                    customerOptions = emptyList(),
                    petOptions = emptyList(),
                    groomerOptions = emptyList(),
                    serviceOptions = emptyList(),
                    onDismiss = onCloseCreateAppointmentDialog,
                    onCreateAppointment = {},
                    onCustomerSelected = onCustomerSelected,
                    onPetSelected = onPetSelected,
                    onServiceSelected = onServiceSelected,
                    onGroomerSelected = onGroomerSelected,
                    onAppointmentDateChange = onAppointmentDateChange,
                    onAppointmentTimeChange = onAppointmentTimeChange,
                    onNotesChange = onNotesChange
                )
            }
        }
    }
}
