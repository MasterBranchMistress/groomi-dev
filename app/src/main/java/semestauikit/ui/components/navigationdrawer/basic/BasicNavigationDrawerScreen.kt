package com.semestalabs.semestauikit.ui.components.navigationdrawer.basic

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BasicNavigationDrawerScreen() {

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Open)
    val scope = rememberCoroutineScope()

    val mailMenuItems = listOf(
        NavigationItem(
            title = "Inbox",
            unselectedIcon = R.drawable.mail_24px,
            selectedIcon = R.drawable.mail_filled_24px
        ),
        NavigationItem(
            title = "Outbox",
            unselectedIcon = R.drawable.outbox_24px,
            selectedIcon = R.drawable.outbox_filled_24px
        ),
        NavigationItem(
            title = "Favorites",
            unselectedIcon = R.drawable.favorite_24px,
            selectedIcon = R.drawable.favorite_filled_24px
        ),
        NavigationItem(
            title = "Trash",
            unselectedIcon = R.drawable.delete_24px,
            selectedIcon = R.drawable.delete_filled_24px
        )
    )

    val personalMenuItems = listOf(
        NavigationItem(
            title = "Friends",
            unselectedIcon = R.drawable.folder_24px,
            selectedIcon = R.drawable.folder_filled_24px
        ),
        NavigationItem(
            title = "Valunteering",
            unselectedIcon = R.drawable.folder_24px,
            selectedIcon = R.drawable.folder_filled_24px
        ),
        NavigationItem(
            title = "Works",
            unselectedIcon = R.drawable.folder_24px,
            selectedIcon = R.drawable.folder_filled_24px
        ),
    )

    var selectedItem by remember { mutableStateOf(mailMenuItems[0]) }

    SemestaUIKitTheme {

        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet(drawerState = drawerState) {
                    Text(
                        text = "Mail",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(
                            start = 28.dp, top = 28.dp, end = 28.dp, bottom = 16.dp
                        )
                    )

                    mailMenuItems.forEachIndexed { index, menu ->
                        NavigationDrawerItem(
                            label = {
                                Text(
                                    text = menu.title ?: "",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                    },
                            selected = selectedItem == menu,
                            badge = {
                                Text(
                                    text = if (index == 0) "34" else "",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )},
                            icon = {
                                Icon(
                                    imageVector = if (selectedItem == menu) {
                                        ImageVector.vectorResource(menu.selectedIcon)
                                    } else {
                                        ImageVector.vectorResource(menu.unselectedIcon)
                                    },
                                    contentDescription = menu.title,
                                    tint = if (selectedItem == menu) {
                                        MaterialTheme.colorScheme.onSecondaryContainer
                                    } else{
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                                   },
                            onClick = {
                                selectedItem = menu
                                scope.launch {
                                    drawerState.apply {
                                        if (isClosed) open() else close()
                                    }
                                }
                            },
                            modifier = Modifier.padding(start = 12.dp, end = 12.dp)
                        )
                    }

                    HorizontalDivider(modifier = Modifier.padding(
                        start = 28.dp, top = 16.dp, bottom = 16.dp, end = 28.dp
                        )
                    )

                    Text(
                        text = "Personal Folders",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(start = 28.dp, end = 28.dp, bottom = 16.dp)
                    )

                    personalMenuItems.forEach { menu ->
                        NavigationDrawerItem(
                            label = {
                                Text(
                                    text = menu.title ?: "",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                    },
                            selected = selectedItem == menu,
                            icon = {
                                Icon(
                                    imageVector = if (selectedItem == menu) {
                                        ImageVector.vectorResource(menu.selectedIcon)
                                    } else {
                                        ImageVector.vectorResource(menu.unselectedIcon)
                                    },
                                    contentDescription = menu.title,
                                    tint = if (selectedItem == menu) {
                                        MaterialTheme.colorScheme.onSecondaryContainer
                                    } else{
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            },
                            onClick = {
                                selectedItem = menu
                                scope.launch {
                                    drawerState.apply {
                                        if (isClosed) open() else close()
                                    }
                                }
                            },
                            modifier = Modifier.padding(start = 12.dp, end = 12.dp)
                        )
                    }

                }
            }
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                text = selectedItem.title ?: "Navigation Drawer",
                                style = MaterialTheme.typography.titleLarge
                            )
                        },
                        navigationIcon = {
                            IconButton(onClick = {
                                scope.launch {
                                    drawerState.apply {
                                        if (isClosed) open() else close()
                                    }
                                }
                            }) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(R.drawable.menu_24px),
                                    contentDescription = "Menu"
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
                    )
                },
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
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

}


@Preview
@Composable
private fun BasicNavigationDrawerScreenPreview() {
    SemestaUIKitTheme {
        BasicNavigationDrawerScreen()
    }
}
