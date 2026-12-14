package com.dev.groomi.appointment.ui.modals

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.dev.groomi.appointment.ui.components.AppointmentMultiSelectionField
import com.dev.groomi.appointment.ui.components.AppointmentSelectionField
import com.dev.groomi.appointment.ui.components.AppointmentServiceOption
import com.dev.groomi.appointment.ui.components.DropdownOption
import com.dev.groomi.appointment.ui.components.dropdown_dto.CustomerDropdownOption
import com.dev.groomi.appointment.ui.components.dropdown_dto.GroomerDropdownOption
import com.dev.groomi.appointment.ui.components.dropdown_dto.PetDropdownOption
import com.dev.groomi.appointment.ui.components.dropdown_dto.ServiceDropdownOption
import com.dev.groomi.appointment.viewmodel.CreateAppointmentUiState
import com.dev.groomi.shared.ui.components.datepickers.GroomiDatePicker
import com.dev.groomi.shared.ui.components.timepicker.GroomiTimePicker
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import java.time.LocalDate
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CreateAppointmentDialog(
    uiState: CreateAppointmentUiState,
    customerOptions: List<CustomerDropdownOption>,
    petOptions: List<PetDropdownOption>,
    groomerOptions: List<GroomerDropdownOption>,
    onDismiss: () -> Unit,
    onCreateAppointment: () -> Unit,
    onCustomerSelected: (UUID) -> Unit,
    onPetSelected: (UUID) -> Unit,
    onServiceSelected: (List<ServiceDropdownOption>) -> Unit,
    onGroomerSelected: (UUID?) -> Unit,
    onAppointmentDateChange: (LocalDate) -> Unit,
    onAppointmentTimeChange: (String) -> Unit,
    onNotesChange: (String) -> Unit,
    serviceOptions: List<AppointmentServiceOption>
) {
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
                modifier = Modifier
                    .fillMaxSize()
                    .imePadding()
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Close"
                        )
                    }

                    Text(
                        text = "Create Appointment",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.weight(1f)
                    )
                }

                // Form
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Customer and Pet
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Customer & Pet",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Select the customer and the pet being groomed.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    AppointmentSelectionField(
                        label = "Customer",
                        placeholder = "Select a customer",
                        options = customerOptions.map { customer ->
                            DropdownOption(
                                id = customer.id,
                                name = customer.name
                            )
                        },
                        selectedId = uiState.customerId,
                        onSelected = onCustomerSelected
                    )

                    AppointmentSelectionField(
                        label = "Pet",
                        placeholder = "Select a pet",
                        options = petOptions.map { pet ->
                            DropdownOption(
                                id = pet.id,
                                name = pet.name
                            )
                        },
                        selectedId = uiState.petId,
                        onSelected = onPetSelected,
                        enabled = true
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Services
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Appointment Services",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Choose the services included in this appointment.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    AppointmentMultiSelectionField(
                        label = "Services",
                        placeholder = "Select services",
                        options = serviceOptions.map {
                            service ->
                            AppointmentServiceOption(
                                serviceId =service.serviceId,
                                name =service.name,
                                durationMinutes = service.durationMinutes
                            )
                        },
                        selectedIds = uiState.serviceIds,
                        onSelected = onServiceSelected
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Schedule and Assignment
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Schedule & Assignment",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Set the appointment schedule and assigned groomer.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    AppointmentSelectionField(
                        label = "Assigned Groomer",
                        placeholder = "Unassigned",
                        options = groomerOptions.map {
                            groomer ->
                            DropdownOption(groomer.id, groomer.name)
                        },
                        selectedId = uiState.assignedGroomerId,
                        onSelected = onGroomerSelected,
                        allowNone = true
                    )

// Appointment Schedule
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "Appointment Schedule",
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "Choose the appointment start time. The end time is calculated from the selected services.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Text(
                            text = "Start Date",
                            style = MaterialTheme.typography.titleSmall
                        )

                        GroomiDatePicker(
                            value = uiState.appointmentDate.toString(),
                            onDateSelected = onAppointmentDateChange,
                            label = "Appointment Start Date",
                            allowFuture = true
                        )

                        Text(
                            text = "Start Time",
                            style = MaterialTheme.typography.titleSmall
                        )

                        GroomiTimePicker(
                            value = uiState.appointmentTime,
                            onValueChange = onAppointmentTimeChange
                        )

                        Column(
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "Estimated End Time",
                                style = MaterialTheme.typography.titleSmall
                            )

                            Text(
                                text = uiState.calculatedEndTime.ifBlank {
                                    "Select services and start time"
                                },
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Text(
                                text = "Total duration: ${uiState.totalDurationMinutes} minutes",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))

                    // Additional Information
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Additional Information",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Add any notes relevant to this appointment.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    OutlinedTextField(
                        value = uiState.notes,
                        onValueChange = onNotesChange,
                        label = { Text("Notes") },
                        placeholder = {
                            Text("Special instructions or additional details")
                        },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                        maxLines = 5
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Bottom action
                Button(
                    enabled = !uiState.isLoading &&
                            uiState.serviceIds?.isNotEmpty() == true &&
                            uiState.appointmentDate.toString().isNotBlank() &&
                            uiState.endDate.isNotBlank(),
                    onClick = onCreateAppointment,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 16.dp)
                ) {
                    if (uiState.isLoading) CircularProgressIndicator()
                    else Text("Create Appointment")

                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
private fun CreateAppointmentDialogPreview() {
    SemestaUIKitTheme {
        CreateAppointmentDialog(
            uiState = CreateAppointmentUiState(),
            customerOptions = emptyList(),
            petOptions = emptyList(),
            serviceOptions = emptyList(),
            groomerOptions = emptyList(),
            onDismiss = {},
            onCreateAppointment = {},
            onCustomerSelected = {},
            onPetSelected = {},
            onServiceSelected = {},
            onGroomerSelected = {},
            onAppointmentTimeChange = {},
            onNotesChange = {},
            onAppointmentDateChange = {}
        )
    }
}
