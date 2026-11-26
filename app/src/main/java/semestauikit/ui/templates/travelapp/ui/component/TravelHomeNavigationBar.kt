package com.semestalabs.semestauikit.ui.templates.travelapp.ui.component

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.semestalabs.semestauikit.ui.templates.travelapp.data.TabItem
import com.semestalabs.semestauikit.ui.templates.travelapp.data.tabItems
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.theme.SemestaTravelAppTheme


@Composable
fun TravelHomeNavigationBar(
    modifier: Modifier = Modifier,
    tabs: List<TabItem> = tabItems,
    selectedTabIndex: Int,
    onTabClicked: (Int) -> Unit
) {

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        modifier = modifier
    ) {
        tabs.forEachIndexed { index, tabItem ->
            val isSelected = selectedTabIndex == index
            NavigationBarItem(
                selected = isSelected,
                onClick = {
                    onTabClicked(index)
                },
                label = {
                    Text(
                        text = tabItem.title ?: "",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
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
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )

                }
            )
        }
    }
}


@PreviewLightDark
@Composable
private fun TravelHomeNavigationBarPreview() {
    SemestaTravelAppTheme {
        TravelHomeNavigationBar(
            selectedTabIndex = 0
        ) {

        }
    }
}
