package com.semestalabs.semestauikit.ui.components.navigationrail.menuandfab

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import semestauikit.data.NavigationItem
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun NavigationRailWithMenuAndFabScreen() {

    SemestaUIKitTheme {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        ) { innerPadding ->

            Row(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth()
                    .fillMaxHeight()) {

                NavigationRailWithMenuAndFabView()

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.potted_plant_24px),
                        contentDescription = "Plant",
                        tint = MaterialTheme.colorScheme.outlineVariant,
                        modifier = Modifier.size(160.dp)
                    )

                }
            }
        }


    }

}


@Composable
fun NavigationRailWithMenuAndFabView() {

    val tabItems = listOf(
        NavigationItem(title = "Home", unselectedIcon = R.drawable.home_24px, selectedIcon = R.drawable.home_filled_24px),
        NavigationItem(title = "News", unselectedIcon = R.drawable.news_24px, selectedIcon = R.drawable.news_filled_24px),
        NavigationItem(title = "Bookmark", unselectedIcon = R.drawable.bookmark_24px, selectedIcon = R.drawable.bookmark_filled_24px),
        NavigationItem(title = "Settings", unselectedIcon = R.drawable.settings_24px, selectedIcon = R.drawable.settings_filled_24px)
    )

    var selectedTabIndex by remember { mutableIntStateOf(0) }

    NavigationRail(
        header = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 16.dp),
                ) {

                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.menu_24px),
                            contentDescription = "Menu"
                        )
                    }

                    FloatingActionButton(
                        onClick = {  }
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.edit_24px),
                            contentDescription = "Write"
                        )
                    }
                    Spacer(modifier = Modifier.padding(16.dp))
            }
        }
    ) {
        tabItems.forEachIndexed { index, tabItem ->
            val isSelected = selectedTabIndex == index
            NavigationRailItem(
                selected = isSelected,
                onClick = {
                    selectedTabIndex = index
                },
                icon = {
                    Icon(
                        imageVector = if (isSelected) {
                            ImageVector.vectorResource(tabItem.selectedIcon)
                        } else {
                            ImageVector.vectorResource(tabItem.unselectedIcon)
                        },
                        contentDescription = tabItem.title,
                        tint = if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        }
                    )

                },
                label = {
                    if (tabItem.title != null) {
                        Text(text = tabItem.title)
                    } else {
                        null
                    }
                }
            )
        }
    }
}


@Preview
@Composable
private fun NavigationRailWithMenuAndFabScreenPreview() {
    SemestaUIKitTheme {
        NavigationRailWithMenuAndFabScreen()
    }
}
