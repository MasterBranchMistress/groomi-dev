package com.dev.groomi.pets.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dev.groomi.R
import com.dev.groomi.customers.ui.components.PetDetailRow
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.pets.dto.enums.PetGender
import com.dev.groomi.pets.dto.enums.PetSpecies
import com.dev.groomi.pets.dto.read.ReadPetResponse
import com.dev.groomi.pets.ui.modals.ConfirmDeletePetDialog
import com.dev.groomi.pets.ui.modals.UpdatePetDialog
import com.dev.groomi.pets.viewmodel.PetUiState
import com.dev.groomi.pets.viewmodel.UpdatePetUiState
import com.dev.groomi.shared.enums.isDarkTheme
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.dev.groomi.ui.theme.Error
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import java.time.LocalDate
import java.util.UUID

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetSummaryScreen(
    uiState: PetUiState,
    updatePetUiState: UpdatePetUiState,
    dashboardUiState: DashboardUiState,
    snackbarHostState: SnackbarHostState,
    onBackClick: () -> Unit,
    onOpenDeletePetDialog: () -> Unit,
    onDismissDeleteModal: () -> Unit,
    onConfirmDeletePet: (UUID) -> Unit,
    onOpenUpdatePetDialog: () -> Unit,
    onClosePetDialog: () -> Unit,
    onPetNameChange: (String) -> Unit,
    onPetSpeciesChange: (PetSpecies) -> Unit,
    onPetBreedChange: (String) -> Unit,
    onPetNoteChange: (String) -> Unit,
    onPetWeightChange: (String?) -> Unit,
    onPetDobChange: (LocalDate?) -> Unit,
    onPetGenderChange: (PetGender) -> Unit,
    onPetPhotoUrlChange: (String?) -> Unit,
    onSavePetEdit: () -> Unit,
) {
    SemestaNewsAppTheme(dashboardUiState.themePreference.isDarkTheme()) {
        Scaffold(
            snackbarHost = {
                GroomiSnackbarHost(snackbarHostState)
            },
            topBar = {
                TopAppBar(
                    title = { Text("View Pet") },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = ImageVector.vectorResource(
                                    R.drawable.arrow_back_24px
                                ),
                                contentDescription = "Back"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            },
            containerColor = MaterialTheme.colorScheme.surface,
            content = { innerPadding: PaddingValues ->

                LazyColumn(
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(innerPadding)
                ) {

                    // Pet profile
                    item {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Spacer(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(72.dp)
                                            .background(
                                                color = MaterialTheme.colorScheme.primary,
                                                shape = RoundedCornerShape(
                                                    bottomStart = 16.dp,
                                                    bottomEnd = 16.dp
                                                )
                                            )
                                    )

                                    Spacer(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(64.dp)
                                            .background(
                                                MaterialTheme.colorScheme.surface
                                            )
                                    )
                                }

                                AsyncImage(
                                    model = uiState.pet.photoUrl,
                                    contentDescription = "Pet profile photo",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(104.dp)
                                        .clip(CircleShape)
                                        .border(
                                            width = 6.dp,
                                            color = MaterialTheme.colorScheme.surfaceContainer,
                                            shape = CircleShape
                                        )
                                )
                            }

                            Text(
                                text = uiState.pet.name,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp)
                            )

                            uiState.pet.breed.let { breed ->
                                Text(
                                    text = breed,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp)
                                )
                            }
                            OutlinedButton(
                                onClick = onOpenUpdatePetDialog,
                                shape = RoundedCornerShape(16.dp),
                                contentPadding = PaddingValues(horizontal = 16.dp),
                                border = BorderStroke(
                                    width = 1.dp,
                                    color = MaterialTheme.colorScheme.outlineVariant
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = "Edit Info",
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    // Section divider
                    item {
                        Spacer(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(12.dp)
                                .background(
                                    MaterialTheme.colorScheme.surfaceContainerHigh
                                )
                        )
                    }

                    // Pet details
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "Pet Details",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    PetDetailRow(
                                        "Species",
                                        uiState.pet.species.name
                                    )

                                    PetDetailRow(
                                        "Breed",
                                        uiState.pet.breed
                                    )

                                    PetDetailRow(
                                        "Gender",
                                        uiState.pet.gender.name ?: "not specified"
                                    )

                                    PetDetailRow(
                                        "Date of Birth",
                                        uiState.pet.dateOfBirth
                                    )

                                    PetDetailRow(
                                        "Weight",
                                        uiState.pet.weight.toString()
                                    )
                                }
                            }
                        }
                    }

                    // Care notes
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "Care Notes",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = uiState.pet.notes
                                        .takeIf { it.isNotBlank() }
                                        ?: "No care notes have been added.",
                                    modifier = Modifier.padding(16.dp),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    item {
                        OutlinedButton(
                            onClick = onOpenDeletePetDialog,
                            shape = RoundedCornerShape(16.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            border = BorderStroke(
                                width = 1.dp,
                                color = Error
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                        ) {
                            Text(
                                text = "Delete Pet",
                                fontWeight = FontWeight.SemiBold,
                                color = Error
                            )
                        }
                    }
                }
                if(uiState.isDeletePetDialogOpen){
                    ConfirmDeletePetDialog(uiState, onDismissDeleteModal,
                        onConfirmDeletePet
                    )
                }
                if(uiState.isUpdatePetDialogOpen){
                    UpdatePetDialog(
                        updatePetUiState,
                        onNameChange = onPetNameChange,
                        onSpeciesChange = onPetSpeciesChange,
                        onBreedChange = onPetBreedChange,
                        onGenderChange = onPetGenderChange,
                        onDateOfBirthChange = onPetDobChange,
                        onWeightChange = onPetWeightChange,
                        onNotesChange = onPetNoteChange,
                        onPhotoUrlChange = onPetPhotoUrlChange,
                        onUpdateClick = onSavePetEdit,
                        onBackClick = onClosePetDialog,
                    )
                }
            }
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
private fun PetSummaryScreenPreview() {
    SemestaNewsAppTheme(false) {
        val snackbarHostState = remember {
            SnackbarHostState()
        }

        val pet = ReadPetResponse(
            id = UUID.randomUUID(),
            customerId = UUID.randomUUID(),
            name = "Luna",
            species = PetSpecies.DOG,
            breed = "Golden Retriever",
            gender = PetGender.FEMALE,
            dateOfBirth = "2022-04-15",
            weight = 28.5.toBigDecimal(),
            notes = "Friendly, energetic, and loves playing fetch. "
                    + "Prefers a gentle approach when brushing.",
            photoUrl = "https://images.unsplash.com/photo-1612536057832-2ff7ead58194"
        )

        PetSummaryScreen(
            uiState = PetUiState(
                pet = pet,
                isLoading = false
            ),
            updatePetUiState = UpdatePetUiState(
                isLoading = false,
                customerId = pet.customerId,
                name = pet.name,
                species = pet.species,
                breed = pet.breed,
                gender = pet.gender,
                dateOfBirth = pet.dateOfBirth,
                chosenLocalDate = LocalDate.of(2022, 4, 15),
                weight = "28.5",
                notes = pet.notes,
                photoUrl = pet.photoUrl,
                error = "",
                groomerToken = "preview-token"
            ),
            snackbarHostState = snackbarHostState,
            onBackClick = {},
            onOpenDeletePetDialog = {},
            onDismissDeleteModal = {},
            onConfirmDeletePet = {},
            onOpenUpdatePetDialog = {},
            onClosePetDialog = {},
            onPetNameChange = {},
            onPetSpeciesChange = {},
            onPetBreedChange = {},
            onPetNoteChange = {},
            onPetWeightChange = {},
            onPetDobChange = {},
            onPetGenderChange = {},
            onPetPhotoUrlChange = {},
            onSavePetEdit = {},
            dashboardUiState = DashboardUiState(),
        )
    }
}