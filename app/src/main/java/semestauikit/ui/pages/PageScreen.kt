package com.semestalabs.semestauikit.ui.pages

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.navigation.NavHostController
import com.dev.groomi.R
import semestauikit.data.pages
import com.semestalabs.semestauikit.ui.pages.filter.FilterContent
import com.semestalabs.semestauikit.ui.pages.login.LoginContent
import com.semestalabs.semestauikit.ui.pages.onboarding.WelcomeContent
import com.semestalabs.semestauikit.ui.pages.otp.OtpContent
import com.semestalabs.semestauikit.ui.pages.profile.ProfileContent
import com.semestalabs.semestauikit.ui.pages.register.RegisterContent
import com.semestalabs.semestauikit.ui.pages.state.StateContent
import com.semestalabs.semestauikit.ui.pages.subscription.SubscriptionContent
import com.semestalabs.semestauikit.ui.pages.success.SuccessContent
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PageScreen(
    navHostController: NavHostController,
    pageId: Int
) {

    val page = pages.find { page ->
        page.id == pageId
    } ?: pages[0]

    SemestaUIKitTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = page.name ?: "",
                            style = MaterialTheme.typography.titleLarge
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = {
                            navHostController.popBackStack()
                        }) {
                            Icon(
                                imageVector = ImageVector.vectorResource(
                                    R.drawable.arrow_back_24px),
                                contentDescription = "Back"
                            )
                        }
                    },
                    colors = TopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        scrolledContainerColor = MaterialTheme.colorScheme.primary,
                        navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                        actionIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    )
                )
            },
            containerColor = MaterialTheme.colorScheme.surface
        ) { innerPadding ->

            Box(
                modifier = Modifier.padding(innerPadding)
            ) {
                when (page.id) {
                    pages[0].id -> LoginContent(navHostController)
                    pages[1].id -> RegisterContent(navHostController)
                    pages[2].id -> WelcomeContent(navHostController)
                    pages[3].id -> OtpContent(navHostController)
                    pages[4].id -> StateContent(navHostController)
                    pages[5].id -> ProfileContent(navHostController)
                    pages[6].id -> SuccessContent(navHostController)
                    pages[7].id -> SubscriptionContent(navHostController)
                    pages[8].id -> FilterContent()
                }
            }
        }
    }
}

