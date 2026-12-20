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
import com.dev.groomi.dashboard.ui.schedule.components.ScheduleTopFilters
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.dev.groomi.shared.ui.components.search.GroomiSearchBar
import java.time.LocalDate
import java.util.UUID


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ScheduleScreen(
    uiState: AppointmentsUiState,
    modifier: Modifier,
    snackbarHostState: SnackbarHostState,
    onSearchQueryChange: (String) -> Unit
) {
    val filteredAppointments = uiState.appointments.filter { appointment ->
        val searchText = uiState.searchQuery.trim()

        appointment.customer.firstName.contains(searchText, ignoreCase = true) ||
                appointment.customer.lastName.contains(searchText, ignoreCase = true) ||
                appointment.pet.name.contains(searchText, ignoreCase = true) ||
                appointment.groomerName?.contains(searchText, ignoreCase = true) == true ||
                appointment.assignedGroomer?.contains(searchText, ignoreCase = true) == true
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
                    selectedFilter = "All",
                    onFilterSelected = {}
                )
            }
            Column(
                modifier = Modifier.fillMaxSize().padding(top = 30.dp)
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
                                AppointmentCardFull(appointment = appointment)
                            }
                        }
                    }
                }
            }
        }
    }
}
