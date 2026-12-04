package com.dev.groomi.customers.ui.modals

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.customers.ui.components.DeleteItemCustomerRow
import com.dev.groomi.customers.ui.components.DeleteItemPetRow
import com.dev.groomi.customers.viewmodel.OwnerSummaryUiState
import com.dev.groomi.pets.dto.PetGender
import com.dev.groomi.pets.dto.PetSpecies
import com.dev.groomi.pets.dto.ReadPetResponse
import com.dev.groomi.pets.viewmodel.OwnerPetsUistate
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID

@Composable
fun ConfirmDeleteCustomerDialog(
    customer: OwnerSummaryUiState,
    pets: OwnerPetsUistate,
    onDismiss: () -> Unit,
    onConfirmDelete: () -> Unit
) {
    BasicAlertDialog(
        onDismissRequest = onDismiss
    ) {
        Surface(
            modifier = Modifier
                .wrapContentWidth()
                .wrapContentHeight(),
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = AlertDialogDefaults.TonalElevation
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Icon(
                    imageVector = Icons.Default.DeleteForever,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier
                        .fillMaxWidth()
                        .size(28.dp)
                )

                Text(
                    text = "Delete Customer?",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "Deleting ${customer.ownerFirstName} will permanently remove this customer and their associated pets. This action cannot be undone.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                HorizontalDivider()

                Text(
                    text = "Items to be deleted",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )

                DeleteItemCustomerRow(
                    item = customer,
                    label = customer.ownerEmail + " - " + customer.ownerPhoneNumber
                )

                if (pets.isLoading) {
                    CircularProgressIndicator()
                } else if (pets.pets.isNotEmpty()) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        pets.pets.forEach { pet ->
                            DeleteItemPetRow(item = pet)
                        }
                    }
                } else {
                    Text("No associated pets")
                }

                HorizontalDivider()

                Row(
                    modifier = Modifier.align(Alignment.End),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }

                    TextButton(onClick = onConfirmDelete) {
                        Text(
                            text = "Delete",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
private fun ConfirmDeleteCustomerDialogPreview() {
    SemestaNewsAppTheme(darkTheme = false) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            color = MaterialTheme.colorScheme.background
        ) {
            ConfirmDeleteCustomerDialog(
                customer = OwnerSummaryUiState(
                    ownerFirstName = "Sarah Johnson",
                    ownerEmail = "sjohnson@pethappy.net",
                    ownerPhoneNumber = "727-555-8236",
                    ownerPhotoUrl = "https://groomr-assets.s3.us-east-2.amazonaws.com/profile-photo/e949ea6f-b924-4d20-b9e3-27698ad60b41.jpg"
                ),
                pets = OwnerPetsUistate(
                    isLoading = false,
                    pets = listOf(
                        ReadPetResponse(
                            photoUrl = "https://images.unsplash.com/photo-1763718205007-fb085a276026?q=80&w=1171&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                            name = "Max",
                            id = UUID.randomUUID(),
                            customerId = UUID.randomUUID(),
                            species = PetSpecies.DOG,
                            breed = "Corgi",
                            gender = PetGender.UNKNOWN,
                            dateOfBirth = "2024-10/01",
                            weight = BigDecimal.TEN,
                            notes = ""
                        ),
                        ReadPetResponse(
                            photoUrl = "https://images.unsplash.com/photo-1514888286974-6c03e2ca1dba?q=80&w=1143&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                            name = "Bella",
                            id = UUID.randomUUID(),
                            customerId = UUID.randomUUID(),
                            species = PetSpecies.DOG,
                            breed = "Poodle",
                            gender = PetGender.UNKNOWN,
                            dateOfBirth = "2024-10/01",
                            weight = BigDecimal.TEN,
                            notes = ""

                        ),
                        ReadPetResponse(
                            photoUrl = "https://images.unsplash.com/photo-1530281700549-e82e7bf110d6?q=80&w=688&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                            name = "Charlie",
                            id = UUID.randomUUID(),
                            customerId = UUID.randomUUID(),
                            species = PetSpecies.DOG,
                            breed = "English Bulldog",
                            gender = PetGender.UNKNOWN,
                            dateOfBirth = "2024-10/01",
                            weight = BigDecimal.TEN,
                            notes = ""
                        )
                    ),
                ),
                onDismiss = {},
                onConfirmDelete = {}
            )
        }
    }
}

