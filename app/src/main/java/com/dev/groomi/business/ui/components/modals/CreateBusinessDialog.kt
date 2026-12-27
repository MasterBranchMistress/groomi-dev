package com.dev.groomi.business.ui.components.modals

import com.dev.groomi.shared.ui.components.images.ImageUploader
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.dev.groomi.business.viewmodel.CreateBusinessUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateBusinessDialog(
    uiState: CreateBusinessUiState,
    onDismiss: () -> Unit,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPhoneNumberChange: (String?) -> Unit,
    onAddressLine1Change: (String?) -> Unit,
    onAddressLine2Change: (String?) -> Unit,
    onCityChange: (String?) -> Unit,
    onStateChange: (String?) -> Unit,
    onPostalCodeChange: (String?) -> Unit,
    onCountryChange: (String?) -> Unit,
    onBusinessLogoChange: (String?) -> Unit,
    onSave: () -> Unit
) {
    BasicAlertDialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.surfaceContainerHigh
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
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Business,
                        contentDescription = null
                    )

                    Text(
                        text = "Create Business",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 12.dp)
                    )

                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close"
                        )
                    }
                }

                // Form
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Business Logo",
                            style = MaterialTheme.typography.titleSmall
                        )

                        ImageUploader(
                            uiState.businessLogo,
                            onBusinessLogoChange
                        )
                    }

                    Text(
                        text = "Business Information",
                        style = MaterialTheme.typography.titleSmall
                    )

                    OutlinedTextField(
                        value = uiState.name,
                        onValueChange = onNameChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Business Name") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = uiState.email,
                        onValueChange = onEmailChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Business Email") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = uiState.phoneNumber.orEmpty(),
                        onValueChange = { onPhoneNumberChange(it) },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Phone Number") },
                        singleLine = true
                    )

                    Text(
                        text = "Business Address",
                        style = MaterialTheme.typography.titleSmall
                    )

                    OutlinedTextField(
                        value = uiState.addressLine1.orEmpty(),
                        onValueChange = onAddressLine1Change,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Address Line 1") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = uiState.addressLine2.orEmpty(),
                        onValueChange = onAddressLine2Change,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Address Line 2 (Optional)") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = uiState.city.orEmpty(),
                        onValueChange = onCityChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("City") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = uiState.state.orEmpty(),
                        onValueChange = onStateChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("State") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = uiState.postalCode.orEmpty(),
                        onValueChange = onPostalCodeChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Postal Code") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = uiState.country.orEmpty(),
                        onValueChange = onCountryChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Country") },
                        singleLine = true
                    )

                    if (!uiState.error.isNullOrBlank()) {
                        Text(
                            text = uiState.error,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(Modifier.height(8.dp))
                }

                // Footer
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onDismiss,
                        enabled = !uiState.isLoading,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    ) {
                        Text("Cancel")
                    }

                    Button(
                        onClick = onSave,
                        enabled = !uiState.isLoading &&
                                uiState.name.isNotBlank() &&
                                uiState.email.isNotBlank(),
                        modifier = Modifier.weight(1f)
                    ) {
                        if (uiState.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.height(20.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text("Create Business")
                        }
                    }
                }
            }
        }
    }
}
