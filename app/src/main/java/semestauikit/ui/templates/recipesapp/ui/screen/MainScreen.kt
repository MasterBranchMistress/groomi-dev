package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.drawerRecipeMainMenu
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.drawerRecipeSettingMenu
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.DefaultHomeAppBar
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.RecipeDrawerAccountHeader
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.RecipeHomeAppBar
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.RecipeNavDrawerItem
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.SemestaRecipeAppTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navHostController: NavHostController) {

    var isSearchBoxVisible by remember { mutableStateOf(false) }

    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(rememberTopAppBarState())
    val isCollapsed by remember { derivedStateOf { scrollBehavior.state.collapsedFraction >= 0.5f } }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(drawerState = drawerState) {

                RecipeDrawerAccountHeader()

                drawerRecipeMainMenu.forEachIndexed { index, menu ->
                    RecipeNavDrawerItem(
                        menu = menu,
                        selectedItem = drawerRecipeMainMenu[selectedIndex],
                        scope = scope,
                        drawerState = drawerState,
                        onDrawerItemClicked = {
                            selectedIndex = index
                        })
                }

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
                    modifier = Modifier.padding(
                        start = 28.dp, top = 16.dp, bottom = 16.dp, end = 28.dp
                    )
                )

                drawerRecipeSettingMenu.forEachIndexed { index, menu ->
                    RecipeNavDrawerItem(
                        menu = menu,
                        selectedItem = drawerRecipeMainMenu[selectedIndex],
                        scope = scope,
                        drawerState = drawerState,
                        onDrawerItemClicked = {
                            selectedIndex = index
                        })
                }


            }
        }
    ) {
        Scaffold(
            topBar = {
                if (drawerRecipeMainMenu[selectedIndex] == drawerRecipeMainMenu[0]) {
                    RecipeHomeAppBar(
                        isSearchBoxVisible = isSearchBoxVisible,
                        isCollapsed = isCollapsed,
                        scrollBehavior = scrollBehavior,
                        onNavigationIconClicked = {
                            scope.launch {
                                drawerState.apply {
                                    if (isClosed) open() else close()
                                }
                            }
                        })
                }
                else {
                    DefaultHomeAppBar(
                        title = drawerRecipeMainMenu[selectedIndex].title,
                        onNavigationIconClicked = {
                            scope.launch {
                                drawerState.apply {
                                    if (isClosed) open() else close()
                                }
                            }
                        })
                }

            },
            modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection)
        ) { innerPadding ->

            Box(modifier = Modifier.padding(innerPadding)) {
                when(drawerRecipeMainMenu[selectedIndex]) {
                    drawerRecipeMainMenu[0] -> {
                        HomeContent(
                            navHostController = navHostController,
                            onSearchBoxVisibleChange = {
                                isSearchBoxVisible = it
                            }
                        )
                    }
                    drawerRecipeMainMenu[1] -> {
                        MealPlanContent(navHostController = navHostController)
                    }
                    drawerRecipeMainMenu[2] -> {
                        BookmarkContent(navHostController = navHostController)
                    }
                    drawerRecipeMainMenu[3] -> {
                        ShoppingListContent(navHostController = navHostController)
                    }
                    else -> {}
                }

            }

        }
    }

}



@PreviewLightDark
@Composable
private fun MainScreenPreview() {
    SemestaRecipeAppTheme {
        MainScreen(rememberNavController())
    }
}