package com.dev.groomi.business.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.PersonAdd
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dev.groomi.R
import com.dev.groomi.business.ui.components.modals.CreateBusinessDialog
import com.dev.groomi.business.ui.components.modals.DeleteBusinessDialog
import com.dev.groomi.business.ui.components.modals.UpdateBusinessDialog
import com.dev.groomi.business.ui.components.team.BusinessTeamSection
import com.dev.groomi.business.viewmodel.BusinessUiState
import com.dev.groomi.business.viewmodel.DeleteBusinessUiState
import com.dev.groomi.business.viewmodel.UpdateBusinessUiState
import com.dev.groomi.dashboard.viewmodel.DashboardUiState
import com.dev.groomi.employees.ui.modals.CreateEmployeeDialog
import com.dev.groomi.employees.viewmodel.CreateEmployeeUiState
import com.dev.groomi.shared.enums.UserType
import com.dev.groomi.shared.enums.isDarkTheme
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.dev.groomi.ui.theme.Error
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BusinessSummaryScreen(
    uiState: BusinessUiState,
    updateBusinessUiState: UpdateBusinessUiState,
    deleteBusinessUiState: DeleteBusinessUiState,
    dashboardUiState: DashboardUiState,
    createEmployeeUiState: CreateEmployeeUiState,
    snackbarHostState: SnackbarHostState,
    onBackClick: () -> Unit,
    onOpenUpdateBusinessDialog: () -> Unit,
    onOpenDeleteBusinessDialog: () -> Unit,
    onOpenAddEmployeeDialog: () -> Unit,
    onUpdateBusinessNameChange: (String) -> Unit,
    onUpdateBusinessEmailChange: (String) -> Unit,
    onUpdateBusinessPhoneNumberChange: (String?) -> Unit,
    onUpdateBusinessAddressLine1Change: (String?) -> Unit,
    onUpdateBusinessAddressLine2Change: (String?) -> Unit,
    onUpdateBusinessCityChange: (String?) -> Unit,
    onUpdateBusinessPostalCodeChange: (String?) -> Unit,
    onUpdateBusinessStateChange: (String?) -> Unit,
    onUpdateBusinessCountryChange: (String?) -> Unit,
    onUpdateBusinessBusinessLogoChange: (String?) -> Unit,
    onDismissUpdateBusinessDialog: () -> Unit,
    onDismissDeleteBusinessDialog: () -> Unit,
    onDismissCreateEmployeeDialog: () -> Unit,
    onCreateEmployeeFirstNameChange: (String) -> Unit,
    onCreateEmployeeLastNameChange: (String) -> Unit,
    onCreateEmployeeEmailChange: (String) -> Unit,
    onCreateEmployeePhoneNumberChange: (String?) -> Unit,
    onCreateEmployeeBusinessLogoChange: (String?) -> Unit,
    onCreateEmployeeBusinessIdChange: (UUID) -> Unit,
    onCreateEmployee: () -> Unit,
    onDeleteBusiness: () -> Unit,
    onUpdateBusiness: () -> Unit,
    onEmployeeClick: (UUID) -> Unit,
    onCreateEmployeeUserTypeChange: (UserType) -> Unit
) {
    SemestaNewsAppTheme(dashboardUiState.themePreference.isDarkTheme()) {
        Scaffold(
            snackbarHost = {
                GroomiSnackbarHost(snackbarHostState)
            },
            topBar = {
                TopAppBar(
                    title = { Text("View Business") },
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
            containerColor = MaterialTheme.colorScheme.surface
        ) { innerPadding: PaddingValues ->

            LazyColumn(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(innerPadding)
            ) {

                // Business profile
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
                                model = uiState.businessLogo,
                                contentDescription = "Business logo",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(112.dp)
                                    .clip(RoundedCornerShape(24.dp))
                                    .background(
                                        MaterialTheme.colorScheme.surfaceContainer
                                    )
                            )
                        }

                        Text(
                            text = uiState.name,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                        )

                        Text(
                            text = uiState.email,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 4.dp)
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Button(
                                onClick = onOpenAddEmployeeDialog,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(
                                    horizontal = 8.dp,
                                    vertical = 12.dp
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PersonAdd,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.size(8.dp))
                                Text(
                                    text = "Add Employee",
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            OutlinedButton(
                                onClick = onOpenUpdateBusinessDialog,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(
                                    horizontal = 8.dp,
                                    vertical = 12.dp
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.size(8.dp))
                                Text(
                                    text = "Edit Info",
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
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

                // Business information
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Business Information",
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
                                BusinessDetailRow(
                                    label = "Business Name",
                                    value = uiState.name
                                )

                                BusinessDetailRow(
                                    label = "Email",
                                    value = uiState.email
                                )

                                BusinessDetailRow(
                                    label = "Phone Number",
                                    value = uiState.phoneNumber
                                )
                            }
                        }
                    }
                }

                // Business address
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Business Address",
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
                                BusinessDetailRow(
                                    label = "Address Line 1",
                                    value = uiState.addressLine1
                                )

                                BusinessDetailRow(
                                    label = "Address Line 2",
                                    value = uiState.addressLine2
                                )

                                BusinessDetailRow(
                                    label = "City",
                                    value = uiState.city
                                )

                                BusinessDetailRow(
                                    label = "State",
                                    value = uiState.state
                                )

                                BusinessDetailRow(
                                    label = "Country",
                                    value = uiState.country
                                )
                            }
                        }
                    }
                }
                item {
                    BusinessTeamSection(
                        uiState.memberList,
                        onEmployeeClick = onEmployeeClick
                    )
                }
                // Delete business
                item {
                    OutlinedButton(
                        onClick = onOpenDeleteBusinessDialog,
                        shape = RoundedCornerShape(14.dp),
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
                            text = "Delete Business",
                            fontWeight = FontWeight.SemiBold,
                            color = Error
                        )
                    }
                }
            }
        }
        if(updateBusinessUiState.updateBusinessDialogIsOpen){
            UpdateBusinessDialog(
                uiState = updateBusinessUiState,
                onDismiss = onDismissUpdateBusinessDialog,
                onNameChange = onUpdateBusinessNameChange,
                onEmailChange = onUpdateBusinessEmailChange,
                onPhoneNumberChange = onUpdateBusinessPhoneNumberChange,
                onAddressLine1Change = onUpdateBusinessAddressLine1Change,
                onAddressLine2Change = onUpdateBusinessAddressLine2Change,
                onCityChange = onUpdateBusinessCityChange,
                onStateChange = onUpdateBusinessStateChange,
                onPostalCodeChange = onUpdateBusinessPostalCodeChange,
                onCountryChange = onUpdateBusinessCountryChange,
                onBusinessLogoChange = onUpdateBusinessBusinessLogoChange,
                onSave = onUpdateBusiness
            )
        }
        if(deleteBusinessUiState.deleteBusinessDialogIsOpen){
            DeleteBusinessDialog(
                uiState = deleteBusinessUiState,
                onDismiss = onDismissDeleteBusinessDialog,
                onDelete = onDeleteBusiness
            )
        }
        if(createEmployeeUiState.createEmployeeDialogIsOpen){
            CreateEmployeeDialog(
                uiState = createEmployeeUiState,
                onDismiss = onDismissCreateEmployeeDialog,
                onFirstNameChange = onCreateEmployeeFirstNameChange,
                onLastNameChange = onCreateEmployeeLastNameChange,
                onEmailChange = onCreateEmployeeEmailChange,
                onPhoneNumberChange = onCreateEmployeePhoneNumberChange,
                onSave = onCreateEmployee,
                onPhotoUrlChange = onCreateEmployeeBusinessLogoChange,
                onBusinessIdChange = onCreateEmployeeBusinessIdChange,
                onUserTypeChange = onCreateEmployeeUserTypeChange,
            )
        }
    }
}

@Composable
private fun BusinessDetailRow(
    label: String,
    value: String?
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            text = value?.takeIf { it.isNotBlank() } ?: "Not provided",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(1f)
        )
    }
}
