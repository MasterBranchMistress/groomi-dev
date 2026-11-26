package com.semestalabs.semestauikit.ui.templates.travelapp.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.component.TravelHomeAppBar
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.component.TravelHomeNavigationBar
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.theme.SemestaTravelAppTheme

@Composable
fun MainScreen(navHostController: NavHostController) {

    var selectedTabIndex by rememberSaveable { mutableIntStateOf(0) }
    var title by rememberSaveable { mutableStateOf("Travel App") }

    Scaffold(
        topBar = {
            TravelHomeAppBar(
                title = title
            )
        },
        bottomBar = {
            NavigationBar {
                TravelHomeNavigationBar(
                    selectedTabIndex = selectedTabIndex,
                    onTabClicked = { selected ->
                        selectedTabIndex = selected
                        title = when (selectedTabIndex) {
                            0 -> "Travel App"
                            1 -> "Booking"
                            2 -> "Wishlist"
                            3 -> "Account"
                            else -> "Travel App"
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding)
        ) {
            when (selectedTabIndex) {
                0 -> HomeContent(navHostController = navHostController)
                1 -> BookingContent(navHostController = navHostController)
                2 -> WishlistContent(navHostController = navHostController)
                3 -> AccountContent(navHostController = navHostController)
                else -> HomeContent(navHostController = navHostController)
            }
        }
    }
}



@PreviewLightDark
@Composable
private fun MainScreenPreview() {
    SemestaTravelAppTheme {
        MainScreen(rememberNavController())
    }
}