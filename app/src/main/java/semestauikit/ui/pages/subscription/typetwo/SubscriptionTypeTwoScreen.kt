package com.semestalabs.semestauikit.ui.pages.subscription.typetwo

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


data class BusinessSubscription(
    val id: Int,
    @DrawableRes val icon: Int,
    val name: String,
    val description: String,
    val pricePerMonth: String,
    val features: List<String>,
    val recommended: Boolean
)

val subscriptions = listOf(
    BusinessSubscription(
        id = 1,
        icon = R.drawable.local_fire_department_24px,
        name = "Basic Plan",
        description = "Ideal for Personal Use",
        pricePerMonth = "$9.99",
        features = listOf(
            "100 GB secure cloud storage",
            "File sharing and collaboration",
            "Standard security encryption",
            "Email support",
            "Version history for files (14 days)"
        ),
        recommended = false
    ),
    BusinessSubscription(
        id = 2,
        icon = R.drawable.rocket_launch_24px,
        name = "Standard Plan",
        description = "Perfect for Professional",
        pricePerMonth = "$29.99",
        features = listOf(
            "1 TB secure cloud storage",
            "Advanced file sharing",
            "Two-factor authentication",
            "Priority email support",
            "Version history for files (30 days)"
        ),
        recommended = true
    ),
    BusinessSubscription(
        id = 3,
        icon = R.drawable.diamond_24px,
        name = "Professional Plan",
        description = "Designed for Business Owner",
        pricePerMonth = "$79.99",
        features = listOf(
            "5 TB secure cloud storage",
            "Custom permissions for team members",
            "Advanced security features",
            "Dedicated account manager",
            "Version history for files (90 days)"
        ),
        recommended = false
    ),
    BusinessSubscription(
        id = 4,
        icon = R.drawable.webhook_24px,
        name = "Enterprise Plan",
        description = "Tailored for Large Enterprises",
        pricePerMonth = "199.99",
        features = listOf(
            "Unlimited secure cloud storage",
            "Enterprise-grade security and compliance",
            "24/7 dedicated support",
            "Custom API integrations",
            "Version history for files (1 year)",
        ),
        recommended = false
    )
)




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscriptionTypeTwoScreen() {

    val pagerState = rememberPagerState(pageCount = { subscriptions.size })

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
            ) {

                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.cloud_done_24px),
                    contentDescription = "App Logo",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .padding(top = 16.dp)
                        .size(64.dp)
                        .align(Alignment.CenterHorizontally)
                )

                Text(
                    text = "Upgrade for More Storage",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, top = 16.dp)
                )

                Text(
                    text = "Access advanced features and bigger storage tailored for your business growth.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, bottom = 32.dp, top = 4.dp)
                )


                Box {
                    HorizontalPager(
                        state = pagerState,
                        contentPadding = PaddingValues(horizontal = 24.dp),
                    ) { index ->
                        OutlinedCard(
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.outlinedCardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            ),
                            modifier = Modifier
                                .padding(horizontal = 8.dp)
                                .fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(16.dp)
                            ) {

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .background(
                                                color = MaterialTheme.colorScheme.primaryContainer,
                                                shape = CircleShape
                                            )
                                            .padding(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = ImageVector.vectorResource(subscriptions[index].icon),
                                            contentDescription = "Membership",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    Text(
                                        text = subscriptions[index].name,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )

                                    if (subscriptions[index].recommended) {
                                        Text(
                                            text = "MOST POPULAR",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                                            modifier = Modifier
                                                .background(
                                                    brush = Brush.linearGradient(
                                                        colors = listOf(
                                                            MaterialTheme.colorScheme.tertiaryContainer,
                                                            MaterialTheme.colorScheme.primaryContainer
                                                        ),
                                                        start = Offset(0f, Float.POSITIVE_INFINITY),
                                                        end = Offset(Float.POSITIVE_INFINITY, 0f)
                                                    ),
                                                    shape = RoundedCornerShape(8.dp)
                                                )
                                                .border(
                                                    width = 1.dp,
                                                    color = MaterialTheme.colorScheme.tertiary,
                                                    shape = RoundedCornerShape(8.dp)
                                                )
                                                .padding(horizontal = 12.dp, vertical = 6.dp)
                                        )
                                    }
                                }

                                Text(
                                    text = buildAnnotatedString {
                                        withStyle(
                                            style = SpanStyle(
                                                color = MaterialTheme.colorScheme.onSurface,
                                                fontSize = MaterialTheme.typography.headlineLarge.fontSize,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        ) {
                                            append(
                                                subscriptions[index].pricePerMonth
                                            )
                                        }
                                        withStyle(
                                            style = SpanStyle(
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                fontSize = MaterialTheme.typography.titleMedium.fontSize,
                                                fontWeight = FontWeight.Normal,
                                            )
                                        ) {
                                            append(" /month")
                                        }
                                    },
                                    modifier = Modifier
                                        .padding(top = 12.dp)
                                )

                                Text(
                                    text = "Annual Plan, Billed monthly",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )

                                Text(
                                    text = subscriptions[index].description,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier
                                        .padding(top = 16.dp)
                                )

                                for (feature in subscriptions[index].features) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        modifier = Modifier
                                            .padding(top = 8.dp)

                                    ) {
                                        Icon(
                                            imageVector = ImageVector.vectorResource(R.drawable.check_circle_24px),
                                            contentDescription = "Check",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = feature,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            overflow = TextOverflow.Ellipsis,
                                            maxLines = 1,
                                            modifier = Modifier.weight(1f)
                                        )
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
                                        text = "Select Plan"
                                    )
                                }
                            }
                        }
                    }

                }


                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, top = 24.dp)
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
private fun SubscriptionTypeTwoScreenPreview() {
    SemestaUIKitTheme {
        SubscriptionTypeTwoScreen()
    }
}