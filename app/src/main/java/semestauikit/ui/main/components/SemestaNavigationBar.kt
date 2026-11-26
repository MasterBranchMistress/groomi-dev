package com.semestalabs.semestauikit.ui.main.components

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.main.data.TabItem
import com.semestalabs.semestauikit.ui.main.data.homeTabItems
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun SemestaNavigationBar(
    modifier: Modifier = Modifier,
    tabItems: List<TabItem> = homeTabItems,
    selectedTabIndex: Int = 0,
    onNavigationItemClicked: (Int) -> Unit = {}
) {

    NavigationBar(modifier = modifier) {
        tabItems.forEachIndexed { index, tabItem ->

            val isSelected = selectedTabIndex == index

            NavigationBarItem(
                selected = isSelected,
                onClick = {
                    onNavigationItemClicked(index)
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
                label = { tabItem.title?.let { Text(text = it) } }
            )
        }
    }
}


@Preview
@Composable
fun SemestaNavigationBarPreview() {
    SemestaUIKitTheme {
        SemestaNavigationBar()
    }
}
