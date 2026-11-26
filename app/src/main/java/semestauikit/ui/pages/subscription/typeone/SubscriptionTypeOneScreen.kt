package com.semestalabs.semestauikit.ui.pages.subscription.typeone

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


data class SubscriptionData(
    val id: Int,
    val period: String,
    val totalAmount: String,
    val price: String,
    val discount: String = "",
)

val subscriptions = listOf(
    SubscriptionData(
        id = 1,
        period = "Monthly",
        totalAmount = "$9.99",
        price = "$9.99",
        discount = ""
    ),
    SubscriptionData(
        id = 2,
        period = "Quarterly",
        totalAmount = "$26.97",
        price = "$8.99",
        discount = "10% off"
    ),
    SubscriptionData(
        id = 3,
        period = "Yearly",
        totalAmount = "$95.88",
        price = "$7.99",
        discount = "20% off"
    )
)



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscriptionTypeOneScreen() {

    var selectedOption by remember { mutableStateOf(subscriptions[0]) }

    SemestaUIKitTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { },
                    actions = {
                        TextButton(
                            onClick = { }
                        ) {
                            Text(text = "Skip")
                        }
                    }
                )
            },
            containerColor = MaterialTheme.colorScheme.surface
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {

                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.toys_fan_24px),
                    contentDescription = "App Logo",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .padding(top = 16.dp)
                        .size(64.dp)
                        .align(Alignment.CenterHorizontally)
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(top = 16.dp)
                ) {
                    Text(
                        text = "Semesta UI Kit",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = "Pro",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                Text(
                    text = "Choose a plan after your 14-days free trial",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 32.dp, top = 4.dp)
                )


                subscriptions.forEach { item ->

                    OutlinedCard(
                        onClick = {
                            selectedOption = item
                        },
                        border = BorderStroke(
                            width = if (selectedOption == item) 2.dp else 1.dp,
                            color = if (selectedOption == item) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outlineVariant
                            }
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .padding(top = 16.dp, bottom = 16.dp, end = 16.dp)
                        ) {

                            IconToggleButton(
                                checked = selectedOption == item,
                                onCheckedChange = {
                                    selectedOption = item
                                }
                            ) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(R.drawable.check_circle_24px),
                                    contentDescription = "Check",
                                    tint = if (selectedOption == item) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.outlineVariant
                                    }
                                )
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.period,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "${item.price} / Month",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }

                            Column(
                                horizontalAlignment = Alignment.End
                            ) {
                                Text(
                                    text = item.totalAmount,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Bold

                                )

                                if (item.discount.isNotEmpty()) {
                                    Text(
                                        text = item.discount,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.tertiary,
                                    )
                                }
                            }

                        }
                    }

                }


                Button(
                    onClick = {

                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                ) {
                    Text(
                        text = "Start 14-Days Free Trial"
                    )
                }

                Text(
                    text = "After that you will be charged for ${selectedOption.totalAmount} per month",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign =  TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                        .background(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(16.dp)
                        )
                        .padding(16.dp)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.info_24px),
                        contentDescription = "Info",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = "You can cancel the subscription anytime from your profile. " +
                                "By subscribing our pro plan you are agree with our subscription term of services.",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Normal,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                }
            }
        }
    }
}


@PreviewLightDark
@Composable
private fun SubscriptionTypeOneScreenPreview() {
    SemestaUIKitTheme {
        SubscriptionTypeOneScreen()
    }
}