package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgeDefaults
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.shoppingapp.navigation.MyCartScreenNav
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.ShoppingAppBar
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.ShoppingNavigationBar
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme

@Composable
fun MainScreen(navHostController: NavHostController) {

    var selectedTabIndex by rememberSaveable { mutableIntStateOf(0) }
    var title by rememberSaveable { mutableStateOf("Shopping") }

    Scaffold(
        topBar = {
            ShoppingAppBar(
                title = title,
                actions = { HomeActions(navHostController) }
            )
        },
        bottomBar = {
            ShoppingNavigationBar(
                selectedTabIndex = selectedTabIndex
            ) {selected ->
                selectedTabIndex = selected
                title = when (selectedTabIndex) {
                    0 -> "Shopping"
                    1 -> "Wishlist"
                    2 -> "Transactions"
                    3 -> "Account"
                    else -> "Shopping"
                }
            }
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier.padding(innerPadding)
        ) {
            when (selectedTabIndex) {
                0 -> HomeContent(navHostController = navHostController)
                1 -> WishlistContent(navHostController = navHostController)
                2 -> TransactionsContent(navHostController = navHostController)
                3 -> AccountContent(navHostController = navHostController)
            }
        }
    }
}

@Composable
fun HomeActions(navHostController: NavHostController) {
    IconButton(
        onClick = {
            navHostController.navigate(MyCartScreenNav)
        }
    ) {

        BadgedBox(
            badge = {
                Badge(
                    containerColor = BadgeDefaults.containerColor,
                    contentColor = contentColorFor(BadgeDefaults.containerColor)
                ) {
                    Text(
                        text = "5",
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.shopping_bag_24px),
                contentDescription = "Notification",
            )
        }
    }

    IconButton(onClick = {}) {

        BadgedBox(
            badge = {
                Badge(
                    containerColor = BadgeDefaults.containerColor,
                    contentColor = contentColorFor(BadgeDefaults.containerColor)
                ) {
                    Text(
                        text = "7",
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.notifications_24px),
                contentDescription = "Notification",
            )
        }
    }
}


@PreviewLightDark
@Composable
private fun MainScreenPreview() {
    SemestaShoppingAppTheme {
        MainScreen(rememberNavController())
    }
}