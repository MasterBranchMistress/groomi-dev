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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.dev.groomi.appointment.ui.components.AppointmentMultiSelectionField
import com.dev.groomi.appointment.ui.components.AppointmentSelectionField
import com.dev.groomi.appointment.ui.components.AppointmentServiceOption
import com.dev.groomi.appointment.ui.components.dropdown_dto.GroomerDropdownOption
import com.dev.groomi.appointment.viewmodel.CreateAppointmentUiState
import com.dev.groomi.customers.viewmodel.OwnerSummaryUiState
import com.dev.groomi.pets.viewmodel.PetUiState
import com.dev.groomi.shared.ui.components.datepickers.GroomiDatePicker
import com.dev.groomi.shared.ui.components.timepicker.GroomiTimePicker
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import java.time.LocalDate
import java.time.LocalTime
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CreateAppointmentDialog(
    ownerSummaryUiState: OwnerSummaryUiState,
    petUiState: PetUiState,
    uiState: CreateAppointmentUiState,
    groomerOptions: List<com.dev.groomi.business.dto.dropdown.GroomerDropdownOption>,
    onDismiss: () -> Unit,
    onCreateAppointment: (UUID?) -> Unit,
    onServiceSelected: (List<UUID>) -> Unit,
    onGroomerSelected: (UUID?) -> Unit,
    onAppointmentDateChange: (LocalDate?) -> Unit,
    onAppointmentTimeChange: (LocalTime?) -> Unit,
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
//                     Customer and Pet
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Customer & Pet",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Customer
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                AsyncImage(
                                    model = ownerSummaryUiState.ownerPhotoUrl,
                                    contentDescription = "${ownerSummaryUiState.ownerFirstName} ${ownerSummaryUiState.ownerLastName}",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(76.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )

                                Text(
                                    text = "${ownerSummaryUiState.ownerFirstName} ${ownerSummaryUiState.ownerLastName}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold
                                )

                                Text(
                                    text = "Customer",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            // Pet
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                AsyncImage(
                                    model = petUiState.pet.photoUrl,
                                    contentDescription = petUiState.pet.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(76.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )

                                Text(
                                    text = petUiState.pet.name,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold
                                )

                                Text(
                                    text = "Pet",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }



                    }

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
                                serviceId = service.serviceId,
                                name = service.name,
                                durationMinutes = service.durationMinutes,
                                price = service.price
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
                            GroomerDropdownOption(
                                groomer.memberId,
                                groomer.groomerId,
                                groomer.groomerFirstName,
                                groomer.groomerLastName,
                                groomer.userType
                            )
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
                            value = uiState.chosenAppointmentDate,
                            onDateSelected = onAppointmentDateChange,
                            label = "Appointment Start Date",
                            allowFuture = true
                        )

                        Text(
                            text = "Start Time",
                            style = MaterialTheme.typography.titleSmall
                        )

                        GroomiTimePicker(
                            value = uiState.chosenAppointmentTime,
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
                    enabled = !uiState.isLoading
                            && uiState.serviceIds.isNotEmpty()
                            && uiState.chosenAppointmentDate.isNotBlank()
                            && uiState.chosenAppointmentTime.isNotBlank(),
                    onClick = {onCreateAppointment(uiState.petId)},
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
            serviceOptions = emptyList(),
            groomerOptions = emptyList(),
            onDismiss = {},
            onCreateAppointment = {},
            onServiceSelected = {},
            onGroomerSelected = {},
            onAppointmentTimeChange = {},
            onNotesChange = {},
            onAppointmentDateChange = {},
            ownerSummaryUiState = OwnerSummaryUiState(),
            petUiState = PetUiState()
        )
    }
}
