package com.dev.groomi.shared

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.dev.groomi.shared.ui.darkmode.DarkModePreference

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroomiErrorScreen(
    title: String = "Something Went Wrong",
    subtitle: String = "We couldn't find what you're looking for. Please try again.",
    backButtonText: String = "Go Back",
    retryButtonText: String = "Try Again",
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    showRetryButton: Boolean = true,
    showBackButton: Boolean =  true
) {
    val darkModePreference = DarkModePreference(LocalContext.current)
    val isDarkMode = darkModePreference.isDarkMode

    val errorImage = if (isDarkMode) {
        R.drawable.falling_night
    } else {
        R.drawable.falling
    }

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(32.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(216.dp)
                        .background(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = CircleShape
                        )
                ) {
                    Image(
                        imageVector = ImageVector.vectorResource(errorImage),
                        contentDescription = null,
                        modifier = Modifier.size(216.dp)
                    )
                }

                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 32.dp)
                )

                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 8.dp)
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    if(showBackButton){
                        OutlinedButton(onClick = onBackClick) {
                            Text(backButtonText)
                        }
                    }

                    if (showRetryButton) {
                        Button(onClick = onRetryClick) {
                            Text(retryButtonText)
                        }
                    }
                }
            }
        }
    }
