package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.NavDrawerItem
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.drawerRecipeMainMenu
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.SemestaRecipeAppTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


@Composable
fun RecipeNavDrawerItem(
    modifier: Modifier = Modifier,
    menu: NavDrawerItem,
    selectedItem: NavDrawerItem,
    scope: CoroutineScope,
    drawerState: DrawerState,
    onDrawerItemClicked: (NavDrawerItem) -> Unit
) {
    NavigationDrawerItem(
        label = {
            Text(
                text = menu.title,
                style = MaterialTheme.typography.labelLarge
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
                contentDescription = menu.title
            )
        },
        onClick = {
            onDrawerItemClicked(menu)
            scope.launch {
                drawerState.apply {
                    if (isClosed) open() else close()
                }
            }
        },
        colors = NavigationDrawerItemDefaults.colors(
            selectedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            selectedIconColor = MaterialTheme.colorScheme.onSurface,
            selectedTextColor = MaterialTheme.colorScheme.onSurface,
            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        modifier = modifier.padding(start = 12.dp, end = 12.dp)
    )
}

@PreviewLightDark
@Composable
private fun RecipeNavDrawerItemPreview() {

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    var selectedDrawerItem by remember { mutableStateOf(drawerRecipeMainMenu[0]) }


    SemestaRecipeAppTheme {
        RecipeNavDrawerItem(
            menu = drawerRecipeMainMenu[0],
            selectedItem = selectedDrawerItem,
            scope = scope,
            drawerState = drawerState,
            onDrawerItemClicked = {
                selectedDrawerItem = it
            }
        )
    }
}