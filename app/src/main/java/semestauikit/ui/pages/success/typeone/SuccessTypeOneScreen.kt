package com.semestalabs.semestauikit.ui.pages.success.typeone

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import semestauikit.data.ContentData
import com.semestalabs.semestauikit.ui.pages.success.RoundedStarShape
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


val transactionDetails = listOf(
    ContentData(
        image = R.drawable.credit_card_24px,
        title = "Reference Number",
        subtitle = "DA123400008908"
    ),
    ContentData(
        image = R.drawable.credit_card_24px,
        title = "Date",
        subtitle = "Jan 17, 2024 10:24"
    ),
    ContentData(
        image = R.drawable.credit_card_24px,
        title = "Transaction Type",
        subtitle = "Money Transfer"
    ),
    ContentData(
        image = R.drawable.credit_card_24px,
        title = "Recipient's Number",
        subtitle = "1189 0909 1232"
    ),
    ContentData(
        image = R.drawable.credit_card_24px,
        title = "Amount",
        subtitle = "144,90 USD"
    ),
    ContentData(
        image = R.drawable.credit_card_24px,
        title = "Admin Fee",
        subtitle = "1,00 USD"
    ),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuccessTypeOneScreen() {

    SemestaUIKitTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { },
                    navigationIcon = {
                        IconButton(
                            onClick = { }
                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.arrow_back_24px),
                                contentDescription = "Arrow Back"
                            )
                        }
                    }
                )
            },
            containerColor = MaterialTheme.colorScheme.surface
        ) { innerPadding ->

            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(innerPadding)
            ) {

                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.check_thick_24px),
                    contentDescription = "Check",
                    tint = Color(0xFFFFFFFF),
                    modifier = Modifier
                        .background(
                            color = Color(0xFF0BC17D),
                            shape = RoundedStarShape(
                                sides = 12,
                                curve = 0.06,
                            )
                        )
                        .padding(24.dp)
                        .size(48.dp)
                )

                Text(
                    text = "Payment Success",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 24.dp)
                )
                Text(
                    text = "145,90 USD",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant,
                            shape = RoundedCornerShape(16.dp)
                        )
                ) {
                    Text(
                        text = "Detail Transaction",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, top = 16.dp, end = 16.dp)
                    )

                    transactionDetails.forEachIndexed { index, item ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(
                                start = 16.dp,
                                end = 16.dp,
                                top = if (index == 0) 16.dp else 8.dp,
                                bottom = if (index == transactionDetails.lastIndex) 16.dp else 8.dp
                            )
                        ) {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier
                                    .weight(1f)
                            )
                            Text(
                                text = item.subtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.SemiBold,
                            )
                        }
                    }

                    HorizontalDivider(
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.outlineVariant,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Total Amount",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier
                                .weight(1f)
                        )
                        Text(
                            text = "145,90 USD",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }

                }

                Button(
                    onClick = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, top = 16.dp)
                ) {
                    Text(text = "See Detail Transaction")
                }

                OutlinedButton(
                    onClick = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp)
                ) {
                    Text(text = "Go to Home")
                }

            }

        }
    }
}


@Preview
@Composable
private fun SuccessTypeOneScreenPreview() {
    SemestaUIKitTheme {
        SuccessTypeOneScreen()
    }
}