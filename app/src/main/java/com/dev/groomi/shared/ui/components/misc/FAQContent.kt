package com.dev.groomi.shared.ui.components.misc

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private data class FaqItem(
    val question: String,
    val answer: String
)

@Composable
fun FAQContent(
    modifier: Modifier = Modifier
) {
    val faqItems = listOf(
        FaqItem(
            question = "How do I create a business profile?",
            answer = "Navigate to Business Settings and select the option to create a business. Follow the prompts to enter your business information."
        ),
        FaqItem(
            question = "How do I add employees to my business?",
            answer = "Business owners and authorized managers can add employees through the Business Settings or team management section."
        ),
        FaqItem(
            question = "How do I add a customer?",
            answer = "Navigate to the Customers section and select Add Customer. Enter the customer's contact information to create a profile."
        ),
        FaqItem(
            question = "How do I register a pet?",
            answer = "Open a customer profile and add a pet using the pet management options. You can include details such as name, breed, date of birth, and notes."
        ),
        FaqItem(
            question = "How do I manage grooming services?",
            answer = "Navigate to the Services section to create, edit, or deactivate the services your business offers."
        ),
        FaqItem(
            question = "How do I schedule an appointment?",
            answer = "Open the Appointments section and select the option to create a new appointment. Choose a customer, pet, services, date, and assigned groomer."
        ),
        FaqItem(
            question = "Can I manage multiple business locations?",
            answer = "Groomr supports business groups that can organize multiple business locations under one organization."
        ),
        FaqItem(
            question = "How do I update my account information?",
            answer = "Navigate to Personal Information under Settings to review and update your account details."
        )
    )

    var expandedIndex by remember { mutableIntStateOf(-1) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Header
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Frequently Asked Questions",
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = "Find answers to common questions about using Groomr.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // FAQ Items
        faqItems.forEachIndexed { index, item ->

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 56.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.question,
                            style = MaterialTheme.typography.titleSmall,
                            modifier = Modifier.weight(1f)
                        )

                        IconButton(
                            onClick = {
                                expandedIndex =
                                    if (expandedIndex == index) -1 else index
                            }
                        ) {
                            Icon(
                                imageVector = if (expandedIndex == index)
                                    Icons.Default.ExpandLess
                                else
                                    Icons.Default.ExpandMore,
                                contentDescription = if (expandedIndex == index)
                                    "Collapse answer"
                                else
                                    "Expand answer"
                            )
                        }
                    }

                    if (expandedIndex == index) {
                        HorizontalDivider()

                        Text(
                            text = item.answer,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(
                                vertical = 16.dp
                            )
                        )
                    }
                }
            }
        }
    }
}
