package com.semestalabs.semestauikit.ui.pages.state.typeone

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import semestauikit.data.ContentData
import semestauikit.repository.DarkModePreference
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ErrorStateTypeOneScreen() {

    val darkModePreference = DarkModePreference(LocalContext.current)
    val isDarkMode = darkModePreference.isDarkMode

    val internetErrorData = ContentData(
        image = if (isDarkMode) R.drawable.crashed_error_night else R.drawable.crashed_error,
        title = "Oops! You're Offline",
        subtitle = "Check your connection and try again. We'll be here when you're back online."

    )

    SemestaUIKitTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Error State") },
                    navigationIcon = {
                        IconButton(
                            onClick = { }
                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.arrow_back_24px),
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
        ) { innerPadding ->
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(innerPadding)
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(32.dp)
                ) {

                    Image(
                        imageVector = ImageVector.vectorResource(id = internetErrorData.image),
                        contentDescription = "Image",
                        modifier = Modifier.size(216.dp)
                    )

                    Text(
                        text = internetErrorData.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(top = 32.dp)
                    )

                    Text(
                        text = internetErrorData.subtitle,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 8.dp)
                    )

                    Button(
                        onClick = { },
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text(text = "Try Again")
                    }

                }


            }
        }
    }
}


@Preview
@Composable
private fun ErrorStateTypeOneScreenPreview() {
    SemestaUIKitTheme {
        ErrorStateTypeOneScreen()
    }
}