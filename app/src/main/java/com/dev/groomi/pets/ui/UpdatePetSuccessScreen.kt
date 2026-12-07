package com.dev.groomi.pets.ui


import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dev.groomi.R
import com.dev.groomi.customers.ui.components.PetDetailRow
import com.dev.groomi.pets.dto.enums.PetGender
import com.dev.groomi.pets.dto.enums.PetSpecies
import com.dev.groomi.pets.viewmodel.UpdatePetUiState
import com.dev.groomi.ui.theme.Amethyst
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import java.time.LocalDate
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdatePetSuccessScreen(
    uiState: UpdatePetUiState,
    onBackClick: () -> Unit,
    onViewDashboardClick: () -> Unit,
) {
    SemestaNewsAppTheme(darkTheme = false) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Pet Updated") },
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
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            },
            containerColor = MaterialTheme.colorScheme.primary
        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(innerPadding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Box(contentAlignment = Alignment.TopCenter) {

                    Column(
                        modifier = Modifier
                            .padding(top = 32.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(MaterialTheme.colorScheme.surface)
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.outlineVariant,
                                RoundedCornerShape(16.dp)
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Changes Saved!",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(top = 64.dp)
                        )

                        Text(
                            text = "Your pet's information has been updated successfully.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(
                                start = 16.dp,
                                end = 16.dp,
                                bottom = 32.dp
                            )
                        )

                        AsyncImage(
                            model = uiState.photoUrl
                                ?.takeIf { it.isNotBlank() }
                                ?: "https://images.unsplash.com/photo-1568572933382-74d440642117",
                            contentDescription = "Pet photo",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape)
                                .border(
                                    BorderStroke(4.dp, Amethyst),
                                    CircleShape
                                )
                                .padding(4.dp)
                                .border(
                                    BorderStroke(
                                        4.dp,
                                        MaterialTheme.colorScheme.surface
                                    ),
                                    CircleShape
                                )
                        )

                        HorizontalDivider(
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant,
                            modifier = Modifier.padding(
                                start = 24.dp,
                                end = 24.dp,
                                top = 24.dp,
                                bottom = 8.dp
                            )
                        )

                        PetDetailRow(
                            title = "Name",
                            value = uiState.name
                        )

                        PetDetailRow(
                            title = "Species",
                            value = uiState.species.name
                        )

                        PetDetailRow(
                            title = "Breed",
                            value = uiState.breed.ifBlank { "Not specified" }
                        )

                        PetDetailRow(
                            title = "Gender",
                            value = uiState.gender.name
                        )

                        PetDetailRow(
                            title = "Date of Birth",
                            value = uiState.dateOfBirth ?: "Not specified"
                        )

                        PetDetailRow(
                            title = "Weight",
                            value = uiState.weight
                                ?.takeIf { it.isNotBlank() }
                                ?.let { "$it lbs" }
                                ?: "Not specified",
                            isLast = true
                        )
                    }

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .background(
                                MaterialTheme.colorScheme.surface,
                                CircleShape
                            )
                            .padding(8.dp)
                            .background(
                                Color(0xFF0BC17D),
                                CircleShape
                            )
                            .padding(16.dp)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(
                                R.drawable.check_thick_24px
                            ),
                            contentDescription = "Success",
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }

                Button(
                    onClick = onViewDashboardClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Back to Dashboard")
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
private fun UpdatePetSuccessScreenPreview() {
    SemestaNewsAppTheme(false) {
        UpdatePetSuccessScreen(
            uiState = UpdatePetUiState(
                isLoading = false,
                customerId = UUID.randomUUID(),
                name = "Max",
                species = PetSpecies.DOG,
                breed = "German Shepherd",
                gender = PetGender.MALE,
                dateOfBirth = LocalDate.of(2021, 5, 12).toString(),
                chosenLocalDate = LocalDate.of(2021, 5, 12),
                weight = "38.0",
                notes = "Test Note",
                photoUrl = "",
                error = "",
                groomerToken = ""
            ),
            onBackClick = {},
            onViewDashboardClick = {}
        )
    }
}