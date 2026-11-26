package com.semestalabs.semestauikit.ui.templates.travelapp.ui.component

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.theme.SemestaTravelAppTheme


@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun TravelDetailAppBar(
    modifier: Modifier = Modifier,
    title: String,
    scrollBehavior: TopAppBarScrollBehavior,
    onNavigationIconClicked: () -> Unit = {},
    onActionIconClicked: () -> Unit = {},
) {
    TopAppBar(
        title = { Text(text = title) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            scrolledContainerColor = MaterialTheme.colorScheme.primary
        ),
        scrollBehavior = scrollBehavior,
        navigationIcon = {
            IconButton(
                onClick = { onNavigationIconClicked() }
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.arrow_back_24px),
                    contentDescription = "Back"
                )
            }
        },
        actions = {
            IconButton(onClick = {
                onActionIconClicked()
            }) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.share_24px),
                    contentDescription = "Share"
                )
            }
            IconButton(onClick = {
                onActionIconClicked()
            }) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.more_vert_24px),
                    contentDescription = "More"
                )
            }
        },
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@PreviewLightDark
@Composable
private fun TravelDetailAppBarPreview() {
    SemestaTravelAppTheme {
        TravelDetailAppBar(
            title = "Detail",
            scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior()
        )
    }
}