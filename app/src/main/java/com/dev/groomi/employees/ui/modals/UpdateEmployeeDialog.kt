package com.dev.groomi.employees.ui.modals

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.dev.groomi.employees.ui.components.employee_summary.BusinessSelectionField
import com.dev.groomi.employees.viewmodel.UpdateEmployeeUiState
import com.dev.groomi.shared.enums.UserType
import com.dev.groomi.shared.ui.components.Dropdown.UserTypeDropdownOption
import com.dev.groomi.shared.ui.components.images.ImageUploader
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateEmployeeDialog(
    uiState: UpdateEmployeeUiState,
    onDismiss: () -> Unit,
    onFirstNameChange: (String) -> Unit,
    onLastNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPhoneNumberChange: (String?) -> Unit,
    onBusinessIdChange: (UUID) -> Unit,
    onUserTypeChange: (UserType) -> Unit,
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
                        imageVector = Icons.Default.Edit,
                        contentDescription = null
                    )

                    Text(
                        text = "Update Employee",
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

                    Row(
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        AsyncImage(
                            model = uiState.employee?.photoUrl,
                            contentDescription = "${uiState.employee?.firstName}'s profile photo",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape)
                        )
                    }

                    Text(
                        text = "Employee Information",
                        style = MaterialTheme.typography.titleSmall
                    )

                    OutlinedTextField(
                        value = uiState.firstName,
                        onValueChange = onFirstNameChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("First Name") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = uiState.lastName,
                        onValueChange = onLastNameChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Last Name") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = uiState.email,
                        onValueChange = onEmailChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Email Address") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = uiState.phoneNumber.orEmpty(),
                        onValueChange = onPhoneNumberChange,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Phone Number (Optional)") },
                        singleLine = true
                    )

                    BusinessSelectionField(
                        label = "Select Business",
                        options = uiState.businessList,
                        placeholder = "Select Business",
                        selectedId = uiState.businessId,
                        onSelected = onBusinessIdChange,
                        enabled = true,
                        allowNone = false
                    )

                    UserTypeDropdownOption(
                        selectedUserType = uiState.userType,
                        onUserTypeChange = onUserTypeChange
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
                                uiState.firstName.isNotBlank() &&
                                uiState.lastName.isNotBlank() &&
                                uiState.email.isNotBlank(),
                        modifier = Modifier.weight(1f)
                    ) {
                        if (uiState.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.height(20.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text("Update Employee")
                        }
                    }
                }
            }
        }
    }
}