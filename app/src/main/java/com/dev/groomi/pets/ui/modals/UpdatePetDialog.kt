package com.dev.groomi.pets.ui.modals

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.dev.groomi.pets.dto.enums.PetGender
import com.dev.groomi.pets.dto.enums.PetSpecies
import com.dev.groomi.pets.viewmodel.PetUiState
import com.dev.groomi.pets.viewmodel.UpdatePetUiState
import com.dev.groomi.shared.ui.components.buttons.GroomiButton
import com.dev.groomi.shared.ui.components.datepickers.GroomiDatePicker
import com.dev.groomi.shared.ui.components.images.ImageUploader
import com.dev.groomi.shared.ui.components.inputs.text.GroomiTextField
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun UpdatePetDialog(
    uiState: UpdatePetUiState,
    onNameChange: (String) -> Unit,
    onSpeciesChange: (PetSpecies) -> Unit,
    onBreedChange: (String) -> Unit,
    onGenderChange: (PetGender) -> Unit,
    onDateOfBirthChange: (LocalDate?) -> Unit,
    onWeightChange: (String?) -> Unit,
    onNotesChange: (String) -> Unit,
    onPhotoUrlChange: (String?) -> Unit,
    onUpdateClick: () -> Unit,
    onBackClick: () -> Unit
) {
    var speciesExpanded by remember { mutableStateOf(false) }
    var genderExpanded by remember { mutableStateOf(false) }

    BasicAlertDialog(
        onDismissRequest = onBackClick,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Edit Pet",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Update pet information",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close"
                        )
                    }
                }

                HorizontalDivider()

                // Form
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp, vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        ImageUploader(
                            uiState.photoUrl,
                            onPhotoUrlChange
                        )
                    }

                    HorizontalDivider()

                    Text(
                        text = "Pet Information",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    GroomiTextField(
                        uiState.name,
                        onNameChange,
                        "Pet Name"
                    )

                    // Species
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
                                Text(uiState.species.name ?: "Select Species")
                            }

                            DropdownMenu(
                                expanded = speciesExpanded,
                                onDismissRequest = { speciesExpanded = false }
                            ) {
                                PetSpecies.entries.forEach { species ->
                                    DropdownMenuItem(
                                        text = { Text(species.name) },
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
                        uiState.breed,
                        onBreedChange,
                        "Breed"
                    )

                    // Gender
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
                                Text(uiState.gender.name ?: "Select Gender")
                            }

                            DropdownMenu(
                                expanded = genderExpanded,
                                onDismissRequest = { genderExpanded = false }
                            ) {
                                PetGender.entries.forEach { gender ->
                                    DropdownMenuItem(
                                        text = { Text(gender.name) },
                                        onClick = {
                                            onGenderChange(gender)
                                            genderExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    HorizontalDivider()

                    Text(
                        text = "Additional Information",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    GroomiDatePicker(
                        value = uiState.dateOfBirth,
                        onDateSelected = onDateOfBirthChange,
                        modifier = Modifier,
                        label = "Date of Birth",
                        allowFuture = false,
                    )

                    GroomiTextField(
                        uiState.weight.toString(),
                        onWeightChange,
                        "Weight (lbs)",
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Decimal
                        )
                    )

                    GroomiTextField(
                        uiState.notes,
                        onNotesChange,
                        "Care Notes"
                    )
                }

                HorizontalDivider()

                // Actions
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    GroomiButton(
                        onUpdateClick,
                        "Save",
                        isLoading = uiState.isLoading
                    )
                }
            }
        }
    }
}
