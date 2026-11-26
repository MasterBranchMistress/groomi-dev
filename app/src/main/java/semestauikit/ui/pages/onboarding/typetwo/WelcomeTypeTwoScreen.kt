package com.semestalabs.semestauikit.ui.pages.onboarding.typetwo

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import semestauikit.data.ContentData
import semestauikit.repository.DarkModePreference
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun WelcomeTypeTwoScreen() {


    val darkModePreference = DarkModePreference(LocalContext.current)
    val isDarkMode = darkModePreference.isDarkMode

    val contentDataData = ContentData(
        image = if (isDarkMode) R.drawable.idea_launch_night else R.drawable.idea_launch,
        title = "Launch Your Product",
        subtitle = "Showcase your innovation and reach the right audience effortlessly."
    )

    SemestaUIKitTheme {
        Scaffold { innerPadding ->
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {

                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.toys_fan_24px),
                        contentDescription = "App Logo",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .size(32.dp)
                            .padding(end = 8.dp)
                    )
                    Text(
                        text = "Logoipsum",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold,
                    )
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .padding(24.dp)

                ) {
                    Image(
                        imageVector = ImageVector.vectorResource(id = contentDataData.image),
                        contentDescription = "Image",
                        modifier = Modifier
                            .weight(1f)
                            .size(320.dp)
                    )

                    Text(
                        text = contentDataData.title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = contentDataData.subtitle,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center
                    )
                }


                Button(
                    onClick = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                ) {
                    Text(text = "Get Started")
                }


            }

        }
    }
}

@Preview
@Composable
private fun WelcomeTypeTwoScreenPreview() {
    SemestaUIKitTheme {
        WelcomeTypeTwoScreen()
    }
}