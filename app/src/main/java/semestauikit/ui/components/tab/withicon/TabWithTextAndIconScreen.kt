package com.semestalabs.semestauikit.ui.components.tab.withicon

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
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
import androidx.compose.ui.util.fastForEachIndexed
import com.dev.groomi.R
import semestauikit.data.TabItem
import com.semestalabs.semestauikit.ui.components.topappbar.small.SmallAppBarView
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun TabWithTextAndIconScreen() {

    SemestaUIKitTheme {
        Scaffold(
            topBar = { SmallAppBarView("Text & Icon") },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ) { innerPadding ->

            Column(modifier = Modifier
                .padding(innerPadding)
                .fillMaxWidth()
                .fillMaxHeight()) {

                TabWithTextAndIconView()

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
fun TabWithTextAndIconView() {

    var selectedTabIndex by remember { mutableIntStateOf(0) }

    val tabItems: List<TabItem> = listOf(
        TabItem(icon = R.drawable.flight_24px, title = "Flights"),
        TabItem(icon = R.drawable.trip_24px, title = "Trips"),
        TabItem(icon = R.drawable.explore_filled_24px, title = "Explore")
    )

    TabRow(
        selectedTabIndex = selectedTabIndex,
        indicator = { tabPositions ->
            if (selectedTabIndex < tabPositions.size) {
                TabRowDefaults.PrimaryIndicator(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex])
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = contentColorFor(MaterialTheme.colorScheme.onPrimary),
    ) {
        tabItems.fastForEachIndexed { index, tabItem ->
            Tab(
                text = { Text(
                    text = tabItem.title,
                    style = MaterialTheme.typography.titleSmall
                ) },
                selected = selectedTabIndex == index,
                onClick = { selectedTabIndex = index },
                icon = {
                    Icon(
                        imageVector = ImageVector.vectorResource(tabItem.icon),
                        contentDescription = tabItem.title
                    )
                },
                selectedContentColor = MaterialTheme.colorScheme.primaryContainer,
                unselectedContentColor = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}
@Preview
@Composable
private fun TabWithTextAndIconPreview() {
    SemestaUIKitTheme {
        TabWithTextAndIconView()
    }
}