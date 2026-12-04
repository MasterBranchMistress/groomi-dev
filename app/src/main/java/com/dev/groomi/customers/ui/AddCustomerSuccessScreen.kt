package com.dev.groomi.customers.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dev.groomi.R
import com.dev.groomi.customers.ui.components.CustomerDetailRow
import com.dev.groomi.customers.viewmodel.AddCustomerUiState
import com.dev.groomi.ui.theme.Amethyst
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCustomerSuccessScreen(
    uiState: AddCustomerUiState,
    onBackClick: () -> Unit,
    onViewCustomersClick: () -> Unit,
    onAddAnotherCustomerClick: () -> Unit
) {
    SemestaNewsAppTheme(darkTheme = false) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text("Customer Created")
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = onBackClick
                        ) {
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
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            },
            containerColor = MaterialTheme.colorScheme.primary
        ) { innerPadding ->

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(innerPadding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Box(
                    contentAlignment = Alignment.TopCenter
                ) {

                    Column(
                        modifier = Modifier
                            .padding(top = 32.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(MaterialTheme.colorScheme.surface)
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.outlineVariant,
                                shape = RoundedCornerShape(16.dp)
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Customer Added!",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(top = 64.dp)
                        )

                        Text(
                            text = "Your customer has been saved successfully.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(
                                start = 16.dp,
                                end = 16.dp,
                                bottom = 32.dp
                            )
                        )

                        if (uiState.photoUrl.isNotBlank()) {
                            AsyncImage(
                                model = uiState.photoUrl,
                                contentDescription = "Customer profile photo",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(120.dp)
                                    .clip(CircleShape)
                                    .border(
                                        BorderStroke(4.dp, Amethyst),
                                        CircleShape
                                    )
                                    .padding(4.dp)
                                    .border(
                                        BorderStroke(
                                            4.dp,
                                            MaterialTheme.colorScheme.surface
                                        ),
                                        CircleShape
                                    )
                            )


                        } else {
                            AsyncImage(
                                model = "https://images.unsplash.com/vector-1749124647885-49713a8d2750?q=80&w=880&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D",
                                contentDescription = "Customer profile photo",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(120.dp)
                                    .clip(CircleShape)
                                    .border(
                                        BorderStroke(4.dp, Amethyst),
                                        CircleShape
                                    )
                                    .padding(4.dp)
                                    .border(
                                        BorderStroke(
                                            4.dp,
                                            MaterialTheme.colorScheme.surface
                                        ),
                                        CircleShape
                                    )
                            )


                        }


                        HorizontalDivider(
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant,
                            modifier = Modifier.padding(
                                start = 24.dp,
                                end = 24.dp,
                                top = 24.dp,
                                bottom = 8.dp
                            )
                        )

                        CustomerDetailRow(
                            title = "First Name",
                            value = uiState.firstName
                        )

                        CustomerDetailRow(
                            title = "Last Name",
                            value = uiState.lastName
                        )

                        CustomerDetailRow(
                            title = "Email",
                            value = uiState.email
                        )

                        CustomerDetailRow(
                            title = "Phone Number",
                            value = uiState.phoneNumber,
                            isLast = true
                        )
                    }

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.surface,
                                shape = CircleShape
                            )
                            .padding(8.dp)
                            .background(
                                color = Color(0xFF0BC17D),
                                shape = CircleShape
                            )
                            .padding(16.dp)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(
                                R.drawable.check_thick_24px
                            ),
                            contentDescription = "Success",
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }

                Button(
                    onClick = onViewCustomersClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Back to Dashboard")
                }

                OutlinedButton(
                    onClick = onAddAnotherCustomerClick,
                    border = BorderStroke(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.surface
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.surface
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Add Another Customer")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddCustomerSuccessScreenPreview() {
    SemestaNewsAppTheme() {
        AddCustomerSuccessScreen(
            uiState = AddCustomerUiState(
                firstName = "Bella",
                lastName = "Johnson",
                email = "bella@example.com",
                phoneNumber = "(813) 555-0198",
                photoUrl = "https://images.unsplash.com/photo-1653159057664-3823f35568f5?q=80&w=1204&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=NHwxMjA3fDA%3D"
            ),
            onBackClick = {},
            onViewCustomersClick = {},
            onAddAnotherCustomerClick = {}
        )
    }
}