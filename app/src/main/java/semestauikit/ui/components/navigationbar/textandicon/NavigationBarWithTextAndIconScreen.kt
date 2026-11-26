package com.semestalabs.semestauikit.ui.components.navigationbar.textandicon

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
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
import com.semestalabs.semestauikit.ui.components.topappbar.small.SmallAppBarView
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun NavigationBarWithTextAndIconScreen() {

    SemestaUIKitTheme {
        Scaffold(
            topBar = { SmallAppBarView("Text & Icon") },
            bottomBar = { NavigationBarWithTextAndIconView() },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ) { innerPadding ->

            Box(
                modifier = Modifier
                    .padding(innerPadding)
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

@Composable
fun NavigationBarWithTextAndIconView() {

    val tabItems = listOf(
        NavigationItem(title = "Home", unselectedIcon = R.drawable.home_24px, selectedIcon = R.drawable.home_filled_24px),
        NavigationItem(title = "News", unselectedIcon = R.drawable.news_24px, selectedIcon = R.drawable.news_filled_24px),
        NavigationItem(title = "Bookmark", unselectedIcon = R.drawable.bookmark_24px, selectedIcon = R.drawable.bookmark_filled_24px),
        NavigationItem(title = "Settings", unselectedIcon = R.drawable.settings_24px, selectedIcon = R.drawable.settings_filled_24px)
    )

    var selectedTabIndex by remember { mutableIntStateOf(0) }

    NavigationBar {
        tabItems.forEachIndexed { index, tabItem ->
            val isSelected = selectedTabIndex == index
            NavigationBarItem(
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
private fun NavigationBarWithTextAndIconPreview() {
    SemestaUIKitTheme {
        NavigationBarWithTextAndIconView()
    }
}
