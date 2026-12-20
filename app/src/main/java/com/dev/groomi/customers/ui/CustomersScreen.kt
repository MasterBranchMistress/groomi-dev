package com.dev.groomi.customers.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dev.groomi.customers.ui.components.CustomerCardView
import com.dev.groomi.customers.viewmodel.AllCustomersUiState
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.components.feedback.GroomiSnackbarHost
import com.dev.groomi.shared.ui.components.search.GroomiSearchBar
import java.util.UUID

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun CustomersScreen(
    customersUiState: AllCustomersUiState,
    onCustomerSelected: (UUID) -> Unit,
    snackbarHostState: SnackbarHostState,
    ) {
    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    val filteredCustomers = customersUiState.customers.filter { customer ->
        val searchText = searchQuery.trim()

        searchText.isEmpty() ||
                customer.firstName.contains(searchText, ignoreCase = true) ||
                customer.lastName.contains(searchText, ignoreCase = true) ||
                customer.email.contains(searchText, ignoreCase = true) ||
                customer.phoneNumber.contains(searchText, ignoreCase = true)
    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            GroomiSnackbarHost(hostState = snackbarHostState)
        }) {_ ->
        GroomiScreenBackground()
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
                Text(
                    text = "Manage Customers",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
            Column(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                GroomiSearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it },
                    placeholder = "Search customers...",
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Customer content
                when {
                    customersUiState.isLoading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }

                    customersUiState.error.isNotEmpty() -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = customersUiState.error,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }

                    filteredCustomers.isEmpty() -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (searchQuery.isNotBlank()) {
                                    "No customers match your search."
                                } else {
                                    "No customers found. Add your first customer to get started."
                                },
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier.weight(1f).fillMaxWidth(),
                            contentPadding = PaddingValues(vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            items(
                                items = filteredCustomers,
                                key = { customer -> customer.id }
                            ) { customer ->
                                CustomerCardView(
                                    firstName = customer.firstName,
                                    lastName = customer.lastName,
                                    email = customer.email,
                                    phoneNumber = customer.phoneNumber,
                                    photoUrl = customer.photoUrl,
                                    onClick = {
                                        onCustomerSelected(customer.id)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
