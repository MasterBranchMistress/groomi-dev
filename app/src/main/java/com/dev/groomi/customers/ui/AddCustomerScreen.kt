package com.dev.groomi.customers.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.dev.groomi.customers.viewmodel.AddCustomerUiState
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.shared.enums.isDarkTheme
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.components.buttons.GroomiButton
import com.dev.groomi.shared.ui.components.buttons.GroomiTextButton
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.dev.groomi.shared.ui.components.images.ImageUploader
import com.dev.groomi.shared.ui.components.inputs.text.GroomiTextField
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun AddCustomerScreen(
    onFirstNameChange: (String) -> Unit,
    onLastNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPhoneNumberChange: (String) -> Unit,
    onPhotoUrlChange: (String?) -> Unit,
    uiState: AddCustomerUiState,
    onSubmit: () -> Unit,
    onCancel: () -> Unit,
    snackbarHostState: SnackbarHostState,
    dashboardUiState: DashboardUiState
) {

    SemestaNewsAppTheme(darkTheme = dashboardUiState.themePreference.isDarkTheme()) {
        Scaffold(
            snackbarHost = {
                GroomiSnackbarHost(hostState = snackbarHostState)
            },
                    containerColor = MaterialTheme.colorScheme.surface
        ) { innerPadding ->
            GroomiScreenBackground()
            Box(
                contentAlignment = Alignment.TopEnd,
            ) {

                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.account_box_24px),
                    contentDescription = "App Logo",
                    tint = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier
                        .padding(16.dp)
                        .offset(56.dp, -80.dp)
                        .size(200.dp)
                )

                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.toys_fan_24px),
                            contentDescription = "App Logo",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .size(32.dp)
                                .padding(end = 8.dp)
                        )
                        Text(
                            text = "Groomr.",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold,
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
                                text = "Add Customer",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .fillMaxWidth()
                            )

                            Text(
                                text = "Quick Actions",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier
                                    .fillMaxWidth()
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                        )

                        {
                            ImageUploader(uiState.photoUrl, onPhotoUrlChange)
                        }
                        GroomiTextField(uiState.firstName, onFirstNameChange, "First Name")
                        GroomiTextField(uiState.lastName, onLastNameChange, "Last Name")
                        GroomiTextField(
                            uiState.email,
                            onEmailChange,
                            "Email",
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Email
                            )
                        )
                        GroomiTextField(
                            uiState.phoneNumber,
                            onPhoneNumberChange,
                            "Phone Number",
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp)
                        ) {
                            Box(modifier = Modifier.weight(1f)) {
                                GroomiButton(onSubmit, "Add Customer", uiState.isLoading)
                            }

                            Box(modifier = Modifier.weight(1f)) {
                                GroomiTextButton("Cancel", onClick = onCancel)
                            }
                        }
                    }
                }
            }
        }
    }
}


@Preview
@Composable
private fun AddCustomerScreenPreview() {
    SemestaUIKitTheme {
        AddCustomerScreen(
            onFirstNameChange = {},
            onLastNameChange = {},
            onEmailChange = {},
            onPhoneNumberChange = {},
            onPhotoUrlChange = {},
            uiState = AddCustomerUiState(),
            onSubmit = {},
            onCancel = {},
            snackbarHostState = SnackbarHostState(),
            dashboardUiState = DashboardUiState()
        )
    }
}