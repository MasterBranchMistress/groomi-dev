package semestauikit.ui.templates.newsapp.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgeDefaults
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.NewsHomeAppBar
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.NewsHomeNavigationBar
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.screen.AccountContent
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.screen.BookmarkContent
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.screen.DiscoverContent
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.screen.HomeContent
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme

@Composable
fun MainScreen(navHostController: NavHostController) {

    var selectedTabIndex by rememberSaveable { mutableIntStateOf(0) }
    var title by rememberSaveable { mutableStateOf("News App") }

    Scaffold(
        topBar = {
            NewsHomeAppBar(
                title = title,
                actions = {
                    when (selectedTabIndex) {
                        0 -> HomeActions()
                        1 -> DiscoverActions()
                        2 -> BookmarkActions()
                        3 -> AccountActions()
                        else -> HomeActions()
                    }
                }
            )
        },
        bottomBar = {
            NewsHomeNavigationBar(
                selectedTabIndex = selectedTabIndex,
                onTabClicked = { selected ->
                    selectedTabIndex = selected
                    title = when (selectedTabIndex) {
                        0 -> "News App"
                        1 -> "Discover"
                        2 -> "Bookmark"
                        3 -> "Account"
                        else -> "News App"
                    }
                }
            )
        },
        containerColor = MaterialTheme.colorScheme.surface
    ) { innerPadding ->

        Box(modifier = Modifier.padding(innerPadding)) {
            when(selectedTabIndex) {
                0 -> HomeContent(navHostController = navHostController)
                1 -> DiscoverContent(navHostController = navHostController)
                2 -> BookmarkContent(navHostController = navHostController)
                3 -> AccountContent()
            }
        }

    }
}

@Composable
fun HomeActions() {
    IconButton(onClick = {}) {

        BadgedBox(
            badge = {
                Badge(
                    containerColor = BadgeDefaults.containerColor,
                    contentColor = contentColorFor(BadgeDefaults.containerColor)
                )
            }
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.notifications_24px),
                contentDescription = "Notification",
            )
        }
    }
}

@Composable
fun DiscoverActions() {

}

@Composable
fun BookmarkActions() {
    IconButton(onClick = {}) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.edit_24px),
            contentDescription = "Edit",
        )
    }
}

@Composable
fun AccountActions() {
    IconButton(onClick = {}) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.more_vert_24px),
            contentDescription = "More",
        )
    }
}





@PreviewLightDark
@Composable
private fun HomeScreenPreview() {
    SemestaNewsAppTheme {
        MainScreen(rememberNavController())
    }
}