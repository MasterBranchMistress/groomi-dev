package com.semestalabs.semestauikit.ui.main.components

import androidx.annotation.DrawableRes
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun SemestaAppBar(
    modifier: Modifier = Modifier,
    title: String = "Semesta UI Kit",
    @DrawableRes logo: Int = R.drawable.planet_24px,
    isDarkTheme: Boolean,
    onThemeIconClicked: (Boolean) -> Unit = {},
    onInfoIconClicked: () -> Unit = {},
) {

    TopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge
            )
        },
        navigationIcon = {
            IconButton(onClick = { }) {
                Icon(
                    imageVector = ImageVector.vectorResource(logo),
                    contentDescription = "Logo"
                )
            }
        },
        actions = {
            IconButton(onClick = {
                onThemeIconClicked(!isDarkTheme)
            }) {
                Icon(
                    imageVector = if (isDarkTheme) {
                        ImageVector.vectorResource(R.drawable.light_mode_24px)
                    } else {
                        ImageVector.vectorResource(R.drawable.dark_mode_24px)
                    },
                    contentDescription = "Dark Mode"
                )
            }
            IconButton(onClick = {
                onInfoIconClicked()
            }) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.info_24px),
                    contentDescription = "Info"
                )
            }
        },
        colors = TopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            scrolledContainerColor = MaterialTheme.colorScheme.primary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimary,
        ),
        modifier = modifier
    )
}


@Preview
@Composable
fun SemestaAppBarPreview() {
    SemestaUIKitTheme {
        SemestaAppBar(
            isDarkTheme = false
        )
    }
}

