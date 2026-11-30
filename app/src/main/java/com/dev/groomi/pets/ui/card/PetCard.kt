package com.dev.groomi.pets.ui.card

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dev.groomi.R
import com.dev.groomi.pets.dto.PetGender
import com.dev.groomi.pets.dto.PetSpecies
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID

//UUID id,
//UUID customerId,
//String name,
//PetSpecies species,
//String breed,
//PetGender gender,
//LocalDate dateOfBirth,
//BigDecimal weight,
//String notes,
//String photoUrl


@Composable
fun PetCard(
    id: UUID,
    name: String,
    species: PetSpecies?,
    breed: String?,
    gender: PetGender?,
    dob: LocalDate?,
    weight: BigDecimal?,
    notes: String?,
    photoUrl: String?,
    onPetSelected: () -> Unit,
    onEditPet: () -> Unit
) {
    val subTags = "$breed | $species"

     fun producePhoto(): String {
         return if(photoUrl.isNullOrEmpty()){
             "https://images.unsplash.com/vector-1786964005415-381a1bc571e8?q=80&w=1196&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D"
         } else {
             photoUrl
         }
    }

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AsyncImage(
                    model = producePhoto(),
                    contentDescription = name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(275.dp)
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = name,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Normal,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (breed != null) {
                        Text(
                            text = breed,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Normal,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontStyle = FontStyle.Italic,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                    }
                    if (notes != null) {
                        Text(
                            text = notes,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Normal,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(end = 16.dp, bottom = 8.dp)
                ) {
                    OutlinedButton(
                        onClick = onEditPet
                    ) {
                        Text(
                            text = "View Pet",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                    Button(
                        onClick = onPetSelected
                    ) {
                        Text(
                            text = "Edit Pet",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }


                }

            }
        }
    }
}

