package com.dev.groomi.dashboard.ui.schedule

import android.annotation.SuppressLint
import android.os.Build
import android.util.Log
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
import com.dev.groomi.appointment.ui.modals.UpdateAppointmentDialog
import com.dev.groomi.appointment.viewmodel.AppointmentsUiState
import com.dev.groomi.appointment.viewmodel.CreateAppointmentUiState
import com.dev.groomi.appointment.viewmodel.UpdateAppointmentUiState
import com.dev.groomi.dashboard.dto.dashboard_summary.AppointmentStatus
import com.dev.groomi.dashboard.ui.schedule.components.ScheduleTopFilters
import com.dev.groomi.pets.viewmodel.PetUiState
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.dev.groomi.shared.ui.components.search.GroomiSearchBar
import com.dev.groomi.shared.utils.toDisplayDate
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.UUID


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ScheduleScreen(
    uiState: AppointmentsUiState,
    updateAppointmentUiState: UpdateAppointmentUiState,
    modifier: Modifier,
    snackbarHostState: SnackbarHostState,
    onSearchQueryChange: (String) -> Unit,
    onSelectedFilterChange: (String) -> Unit,
    onOpenUpdateAppointmentDialog: (UUID) -> Unit,
    onOpenDeleteAppointmentModal: (UUID) -> Unit,
    onServiceSelected: (List<UUID>) -> Unit,
    onGroomerSelected: (UUID?) -> Unit,
    onNotesChange: (String?) -> Unit,
    onAppointmentTimeChange: (LocalTime?) -> Unit,
    onAppointmentDateChange: (LocalDate?) -> Unit,
    onAppointmentStatusChange:(AppointmentStatus) -> Unit,
    onCancellationReasonChange: (String) -> Unit,
    onDismissUpdateAppointmentDialog: () -> Unit,
    onUpdateAppointment: () -> Unit
) {
    val filteredAppointments = uiState.appointments.filter { appointment ->
        val searchText = uiState.searchQuery.trim()
        val selectedFilter = uiState.selectedFilter

        val matchesSearch =
            searchText.isEmpty() ||
                    appointment.customer.firstName.contains(searchText, ignoreCase = true) ||
                    appointment.customer.lastName.contains(searchText, ignoreCase = true) ||
                    appointment.pet.name.contains(searchText, ignoreCase = true) ||
                    appointment.groomerName?.contains(searchText, ignoreCase = true) == true

        val matchesFilter = when (selectedFilter) {
            "All" -> true

            else -> {
                if (selectedFilter.contains("Today", ignoreCase = true)) {
                    Log.d("APP1-DATE: ", appointment.appointmentDate.contains(LocalDate.now().toString()).toString())
                    appointment.appointmentDate.contains(LocalDate.now().toString().trim(), ignoreCase = true)
                } else {
                    appointment.appointmentStatus.equals(
                        selectedFilter,
                        ignoreCase = true
                    )
                }
            }
        }

        matchesSearch && matchesFilter
    }


    Scaffold(
        modifier = modifier.fillMaxSize(),
        snackbarHost = {
            GroomiSnackbarHost(hostState = snackbarHostState)
        },
    ) { _ ->
        GroomiScreenBackground()
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = "Manage Schedule",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
                ScheduleTopFilters(
                    selectedFilter = uiState.selectedFilter,
                    onFilterSelected = onSelectedFilterChange
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 30.dp)
            ) {
                GroomiSearchBar(
                    query = uiState.searchQuery,
                    onQueryChange = onSearchQueryChange,
                    placeholder = "Search appointments...",
                    modifier = Modifier.padding(bottom = 12.dp)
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

                    filteredAppointments.isEmpty() -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("No appointments match this search")
                        }
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(
                                items = filteredAppointments,
                                key = { it.id }
                            ) { appointment ->
                                AppointmentCardFull(
                                    appointment = appointment,
                                    onOpenUpdateDialog = {
                                        onOpenUpdateAppointmentDialog(appointment.id)
                                    },
                                    onDelete = {onOpenDeleteAppointmentModal(appointment.id)},
                                )
                            }
                        }
                    }
                }
            }
        }
    }
    if(uiState.updateAppointmentDialogIsOpen){
        UpdateAppointmentDialog(
            uiState = updateAppointmentUiState,
            onDismiss = onDismissUpdateAppointmentDialog,
            onUpdateAppointment = onUpdateAppointment,
            onServiceSelected = onServiceSelected,
            onGroomerSelected = onGroomerSelected,
            onAppointmentDateChange = onAppointmentDateChange,
            onAppointmentTimeChange = onAppointmentTimeChange,
            onNotesChange = onNotesChange,
            onStatusChange = onAppointmentStatusChange,
            onCancellationReasonChange = onCancellationReasonChange,
        )
    }
}
