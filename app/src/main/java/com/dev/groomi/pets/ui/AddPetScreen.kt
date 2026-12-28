package com.dev.groomi.pets.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.pets.dto.enums.PetGender
import com.dev.groomi.pets.dto.enums.PetSpecies
import com.dev.groomi.pets.viewmodel.AddPetUiState
import com.dev.groomi.shared.enums.isDarkTheme
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.components.buttons.GroomiButton
import com.dev.groomi.shared.ui.components.buttons.GroomiTextButton
import com.dev.groomi.shared.ui.components.datepickers.GroomiDatePicker
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.dev.groomi.shared.ui.components.images.ImageUploader
import com.dev.groomi.shared.ui.components.inputs.text.GroomiTextField
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import java.time.LocalDate
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AddPetScreen(
    uiState: AddPetUiState,
    dashboardUiState: DashboardUiState,
    onNameChange: (String) -> Unit,
    onSpeciesChange: (PetSpecies) -> Unit,
    onBreedChange: (String) -> Unit,
    onGenderChange: (PetGender) -> Unit,
    onDateOfBirthChange: (LocalDate?) -> Unit,
    onWeightChange: (String?) -> Unit,
    onNotesChange: (String) -> Unit,
    onPhotoUrlChange: (String?) -> Unit,
    onSubmit: () -> Unit,
    onCancel: () -> Unit,
    snackbarHostState: SnackbarHostState
) {
    var speciesExpanded by remember { mutableStateOf(false) }
    var genderExpanded by remember { mutableStateOf(false) }

    SemestaNewsAppTheme(dashboardUiState.themePreference.isDarkTheme()) {
        Scaffold(
            snackbarHost = {
                GroomiSnackbarHost(hostState = snackbarHostState)
            },
            containerColor = MaterialTheme.colorScheme.surface
        ) { innerPadding ->

            GroomiScreenBackground()

            Column(
                modifier = Modifier.padding(innerPadding)
            ) {

                // Header
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(
                            R.drawable.toys_fan_24px
                        ),
                        contentDescription = "Groomi Logo",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .size(32.dp)
                            .padding(end = 8.dp)
                    )

                    Text(
                        text = "Groomr.",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp)
                        .verticalScroll(rememberScrollState())
                ) {

                    Column {
                        Text(
                            text = "Add Pet",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Create a new pet profile",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Pet Photo
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        ImageUploader(
                            uiState.photoUrl,
                            onPhotoUrlChange
                        )
                    }

                    // Basic Information
                    Text(
                        text = "Pet Information",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    GroomiTextField(
                        value = uiState.name,
                        onValueChange = onNameChange,
                        label = "Pet Name",
                        isLoading = uiState.isLoading

                    )

                    // Species Dropdown
                    Column {
                        Text(
                            text = "Species",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Box {
                            OutlinedButton(
                                onClick = { speciesExpanded = true },
                                modifier = Modifier.fillMaxWidth(),
                                enabled = !uiState.isLoading
                            ) {
                                Text(
                                    uiState.species?.name ?: "Select Species"
                                )
                            }

                            DropdownMenu(
                                expanded = speciesExpanded,
                                onDismissRequest = {
                                    speciesExpanded = false
                                }
                            ) {
                                PetSpecies.entries.forEach { species ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(species.name)
                                        },
                                        onClick = {
                                            onSpeciesChange(species)
                                            speciesExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    GroomiTextField(
                        value = uiState.breed.toString(),
                        onValueChange = onBreedChange,
                        label = "Breed",
                        isLoading = uiState.isLoading
                    )

                    // Gender Dropdown
                    Column {
                        Text(
                            text = "Gender",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Box {
                            OutlinedButton(
                                onClick = { genderExpanded = true },
                                modifier = Modifier.fillMaxWidth(),
                                enabled = !uiState.isLoading
                            ) {
                                Text(
                                    uiState.gender?.name ?: "Select Gender"
                                )
                            }

                            DropdownMenu(
                                expanded = genderExpanded,
                                onDismissRequest = {
                                    genderExpanded = false
                                },
                            ) {
                                PetGender.entries.forEach { gender ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(gender.name)
                                        },
                                        onClick = {
                                            onGenderChange(gender)
                                            genderExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // Additional Information
                    Text(
                        text = "Additional Information",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

//                    GroomiTextField(
//                        value = uiState.dateOfBirth.toString(),
//                        onValueChange = onDateOfBirthChange,
//                        label = "Date of Birth (YYYY-MM-DD)",
//                        isLoading = uiState.isLoading
//                    )
                    GroomiDatePicker(
                        value = uiState.dateOfBirth,
                        onDateSelected = onDateOfBirthChange,
                        modifier = Modifier,
                        label = "Date of Birth",
                        allowFuture = false
                    )

                    GroomiTextField(
                        value = uiState.weight,
                        onValueChange = onWeightChange,
                        label = "Weight (lbs)",
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Decimal
                        ),
                        isLoading = uiState.isLoading
                    )

                    GroomiTextField(
                        value = uiState.notes,
                        onValueChange = onNotesChange,
                        label = "Care Notes",
                        isLoading = uiState.isLoading
                    )

                    // Actions
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp)
                    ) {
                        Box(modifier = Modifier.weight(1f)) {
                            GroomiButton(
                                onSubmit,
                                "Add Pet",
                                uiState.isLoading
                            )
                        }

                        Box(modifier = Modifier.weight(1f)) {
                            GroomiTextButton(
                                "Cancel",
                                onClick = onCancel,
                                isLoading = uiState.isLoading
                            )
                        }
                    }
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
private fun AddPetScreenPreview() {
    SemestaUIKitTheme {
        AddPetScreen(
            uiState = AddPetUiState(
                isLoading = false,
                customerId = UUID.randomUUID(),
                name = "Fido",
                species = PetSpecies.DOG,
                breed = "Labrador",
                gender = PetGender.UNKNOWN,
                dateOfBirth = "2021/10/10",
                weight = "10 lbs",
                notes = "Enjoys bath time. Careful when clipping the nails.",
                photoUrl = "",
                error = "",
                chosenLocalDate = LocalDate.now(),
                groomerToken = ""
            ),
            onNameChange = {},
            onSpeciesChange = {},
            onBreedChange = {},
            onGenderChange = {},
            onDateOfBirthChange = {},
            onWeightChange = {},
            onNotesChange = {},
            onPhotoUrlChange = {},
            onSubmit = {},
            onCancel = {},
            snackbarHostState = SnackbarHostState(),
            dashboardUiState = DashboardUiState()
        )
    }
}