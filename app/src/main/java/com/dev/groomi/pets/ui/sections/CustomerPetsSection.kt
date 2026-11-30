
package com.dev.groomi.pets.ui.sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dev.groomi.pets.ui.card.PetCard
import com.dev.groomi.pets.viewmodel.OwnerPetsUistate

@Composable
fun CustomerPetsSection(
    petsUistate: OwnerPetsUistate,
    onPetSelected: () -> Unit,
    onAddPetClick: () -> Unit
) {
    val pets = petsUistate.pets

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "Their Pets",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Manage this customer's pets",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            OutlinedButton(
                onClick = onAddPetClick,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Add Pet")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when {
            petsUistate.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            petsUistate.error.isNotEmpty() -> {
                Text(
                    text = petsUistate.error,
                    color = MaterialTheme.colorScheme.error
                )
            }

            pets.isEmpty() -> {
                Text(
                    text = "No pets found.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            else -> {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    pets.forEach { pet ->
                        PetCard(
                            id = pet.id,
                            name = pet.name,
                            breed = pet.breed,
                            gender = pet.gender,
                            photoUrl = pet.photoUrl,
                            species = pet.species,
                            notes = pet.notes,
                            dob = pet.dob,
                            weight = pet.weight,
                            onPetSelected = onPetSelected,
                            onEditPet = {}
                        )
                    }
                }
            }
        }
    }
}
