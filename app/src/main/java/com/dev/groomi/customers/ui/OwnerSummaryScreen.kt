
package com.dev.groomi.customers.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.media3.common.util.Log
import com.dev.groomi.customers.ui.components.CustomerActionsSection
import com.dev.groomi.customers.ui.components.CustomerStatsSection
import com.dev.groomi.customers.ui.components.OwnerProfileHeader
import com.dev.groomi.customers.ui.menus.CustomerDropDownMenu
import com.dev.groomi.customers.ui.modals.ConfirmDeleteCustomerDialog
import com.dev.groomi.customers.ui.modals.UpdateCustomerDialog
import com.dev.groomi.customers.viewmodel.OwnerSummaryUiState
import com.dev.groomi.customers.viewmodel.UpdateCustomerUiState
import com.dev.groomi.pets.ui.sections.CustomerPetsSection
import com.dev.groomi.pets.viewmodel.OwnerPetsUistate
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import java.util.UUID
import kotlin.uuid.ExperimentalUuidApi

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OwnerSummaryScreen(
    ownerSummaryUiState: OwnerSummaryUiState,
    updateCustomerUiState: UpdateCustomerUiState,
    snackbarHostState: SnackbarHostState,
    onUpdateFirstName: (String) -> Unit,
    onUpdateLastName: (String) -> Unit,
    onUpdateEmail: (String) -> Unit,
    onUpdatePhoneNumber: (String) -> Unit,
    onUpdatePhotoUrl: (String?) -> Unit,
    onUpdateSave: () -> Unit,
    onDismissUpdateModal: () -> Unit,
    onBackClick: () -> Unit = {},
    onEditCustomerClick: () -> Unit = {},
    onBookAppointmentClick: () -> Unit = {},
    onAddPetClick: (UUID?) -> Unit = {},
    onViewPet:(UUID?) -> Unit,
    onDeleteCustomerClick: () -> Unit,
    onDismissDeleteCustomerClick: () -> Unit,
    onConfirmDeleteCustomer: (UUID?) -> Unit,
    petsUiState: OwnerPetsUistate,
) {
    SemestaNewsAppTheme(darkTheme = false) {
        Scaffold(
            snackbarHost = {
                GroomiSnackbarHost(hostState = snackbarHostState)
            },
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text("Customer Profile")
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    },
                    actions = {
                        CustomerDropDownMenu(
                            ownerSummaryUiState,
                            onEditClick = onEditCustomerClick,
                            onDeleteClick = onDeleteCustomerClick
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            },
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ) { innerPadding ->
            GroomiScreenBackground()
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    OwnerProfileHeader(ownerSummaryUiState)
                }

                item {
                    CustomerStatsSection()
                }

                item {
                    CustomerActionsSection(
                        onBookAppointmentClick = onBookAppointmentClick,
                        onEditCustomerClick = onEditCustomerClick
                    )
                }

                item {
                    CustomerPetsSection(
                        petsUistate = petsUiState,
                        onAddPetClick = {onAddPetClick(ownerSummaryUiState.ownerId)},
                        onViewPet = onViewPet
                    )
                }
            }
        }
        if(ownerSummaryUiState.confirmDeleteModalOpen){
            ConfirmDeleteCustomerDialog(ownerSummaryUiState, petsUiState, onDismiss = onDismissDeleteCustomerClick, onConfirmDelete = { onConfirmDeleteCustomer(ownerSummaryUiState.ownerId) })
        }
        if(ownerSummaryUiState.updateCustomerModalOpen){
            UpdateCustomerDialog(
                updateCustomerUiState,
                onFirstNameChange = onUpdateFirstName,
                onLastNameChange = onUpdateLastName,
                onEmailChange = onUpdateEmail,
                onPhoneNumberChange = onUpdatePhoneNumber,
                onPhotoUrlChange = onUpdatePhotoUrl,
                onUpdateClick = onUpdateSave,
                onBackClick = onDismissUpdateModal,
            )
        }

    }
}

@OptIn(ExperimentalUuidApi::class)
@Preview(showBackground = true)
@Composable
private fun OwnerSummaryScreenPreview() {
    SemestaUIKitTheme() {
        OwnerSummaryScreen(
            ownerSummaryUiState = OwnerSummaryUiState(
                ownerFirstName = "Jimmie",
                ownerLastName = "Smith",
                ownerEmail = "j.smith@customer.com",
                ownerPhoneNumber = "777-777-7777",
                ownerPhotoUrl = "https://images.unsplash.com/photo-1594283255808-ee728c775ba6?q=80&w=749&auto=format&fit=crop"
            ),
            onDeleteCustomerClick = {},
            onDismissDeleteCustomerClick = {},
            onConfirmDeleteCustomer = {},
            petsUiState = OwnerPetsUistate(),
            updateCustomerUiState = UpdateCustomerUiState(),
            onUpdateFirstName = {},
            onUpdateLastName = {},
            onUpdateEmail = {},
            onUpdatePhoneNumber = {},
            onUpdatePhotoUrl = {},
            onUpdateSave = {},
            onDismissUpdateModal = {},
            onBackClick = {},
            onEditCustomerClick = {},
            onBookAppointmentClick = {},
            onAddPetClick = {},
            snackbarHostState = SnackbarHostState(),
            onViewPet = {}
        )
    }
}
