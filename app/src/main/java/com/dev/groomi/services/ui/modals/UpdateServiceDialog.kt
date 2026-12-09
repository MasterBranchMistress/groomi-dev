package com.dev.groomi.services.ui.modals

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
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.dev.groomi.services.dto.read.ReadServiceResponse
import com.dev.groomi.services.viewmodel.ServiceUiState
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import java.math.BigDecimal
import java.util.UUID

@Composable
fun UpdateServiceDialog(
    uiState: ServiceUiState,
    onDismiss: () -> Unit,
    onUpdateService: () -> Unit,
    onServiceNameChange: (String) -> Unit,
    onServiceDescriptionChange: (String) -> Unit,
    onServiceDurationChange: (String) -> Unit,
    onServicePriceChange: (String) -> Unit,
    onServiceIsActiveChange: (Boolean) -> Unit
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
                        text = "Update Service",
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

                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Service Information",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = "Update the details of the service you offer.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    OutlinedTextField(
                        value = uiState.service?.name ?: "Not Specified",
                        onValueChange = onServiceNameChange,
                        label = { Text("Service Name") },
                        placeholder = { Text("e.g. Full Groom") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = uiState.service?.description ?: "Not Specified.",
                        onValueChange = onServiceDescriptionChange,
                        label = { Text("Description") },
                        placeholder = {
                            Text("Describe what's included in this service")
                        },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                        maxLines = 5
                    )

                    OutlinedTextField(
                        value = uiState.service?.price.toString(),
                        onValueChange = onServicePriceChange,
                        label = { Text("Price") },
                        placeholder = { Text("20.00") },
                        prefix = { Text("$") },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Decimal
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = uiState.service?.duration.toString(),
                        onValueChange = onServiceDurationChange,
                        label = { Text("Duration") },
                        placeholder = { Text("60") },
                        suffix = { Text("minutes") },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "Active Service",
                                style = MaterialTheme.typography.titleSmall
                            )

                            Text(
                                text = if (uiState.service?.isActive ?: false) {
                                    "Customers can book this service."
                                } else {
                                    "This service is currently unavailable."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Switch(
                            checked = uiState.service?.isActive ?: false,
                            onCheckedChange = onServiceIsActiveChange
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Bottom action
                Button(
                    enabled = !uiState.isLoading &&
                            uiState.service?.name?.isNotBlank() == true && uiState.service.price
                        .let { it >= BigDecimal.ZERO } && uiState.service.duration
                        .let { it > 0 },
                    onClick = onUpdateService,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 16.dp)
                ) {
                    if (uiState.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    } else {
                        Text("Save Changes")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun UpdateServiceDialogPreview() {
    SemestaNewsAppTheme(darkTheme = false) {
        UpdateServiceDialog(
            uiState = ServiceUiState(
                isLoading = false,
                service = ReadServiceResponse(
                    serviceId = UUID.randomUUID(),
                    name = "Test Service",
                    description = "Testing Description",
                    price = 10.toBigDecimal(),
                    duration = 20,
                    isActive = true,
                    createdAt = "",
                    updatedAt = ""
                )
            ),
            onDismiss = {},
            onUpdateService = {},
            onServiceNameChange = {},
            onServiceDescriptionChange = {},
            onServiceDurationChange = {},
            onServicePriceChange = {},
            onServiceIsActiveChange = {}
        )
    }
}
