package com.dev.groomi.customers.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dev.groomi.customers.ui.components.CustomerCardView
import com.dev.groomi.customers.viewmodel.AllCustomersUiState
import com.dev.groomi.shared.GroomiErrorScreen
import com.dev.groomi.shared.ui.components.background.GroomiScreenBackground
import com.dev.groomi.shared.ui.components.search.GroomiSearchBar
import java.util.UUID


@Composable
fun CustomersScreen(
    customersUiState: AllCustomersUiState,
    onCustomerSelected: (UUID) -> Unit,
) {
    GroomiScreenBackground()
    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    val filteredCustomers = customersUiState.customers.filter { customer ->
        val searchText = searchQuery.trim()

        customer.firstName.contains(searchText, ignoreCase = true) ||
                customer.lastName.contains(searchText, ignoreCase = true) ||
                customer.email.contains(searchText, ignoreCase = true) ||
                customer.phoneNumber.contains(searchText, ignoreCase = true)
    }
    Text(
        text = "Customer Search",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(horizontal = 16.dp)
    )
    when {
        customersUiState.isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center )
                { CircularProgressIndicator() }
        }

        customersUiState.error.isNotEmpty() -> {
            Text(
                text = customersUiState.error,
                color = MaterialTheme.colorScheme.error
            )
        }

        else -> {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                item {
                    GroomiSearchBar(
                        query = searchQuery,
                        onQueryChange = { searchQuery = it },
                        placeholder = "Search customers..."
                    )
                }

                if (filteredCustomers.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            if (searchQuery.isNotBlank()) {
                                Text(
                                    text = "No customers match your search.",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            } else {
                                Text(
                                    text = "No customers found. Add your first customer to get started.",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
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
                            onClick = {onCustomerSelected(customer.id)}
                        )
                    }
                }
            }
        }
    }
}