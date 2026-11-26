package com.semestalabs.semestauikit.ui.templates.eduapp.ui.screen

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
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.EduHomeAppBar
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.EduHomeNavigationBar
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme

@Composable
fun MainScreen(navHostController: NavHostController) {

    var selectedTabIndex by rememberSaveable { mutableIntStateOf(0) }
    var title by rememberSaveable { mutableStateOf("Academy") }

    Scaffold(
        topBar = {
            EduHomeAppBar(
                title = title,
                actions = {
                    when (selectedTabIndex) {
                        0 -> HomeActions()
                        1 -> ExploreActions()
                        2 -> MyCoursesActions()
                        3 -> AccountActions()
                    }
                }
            )
        },
        bottomBar = {
            EduHomeNavigationBar(
                selectedTabIndex = selectedTabIndex,
                onTabClicked = { selected ->
                    selectedTabIndex = selected
                    title = when (selectedTabIndex) {
                        0 -> "Academy"
                        1 -> "Explore"
                        2 -> "My Courses"
                        3 -> "Account"
                        else -> "Academy"
                    }
                }
            )
        },
        containerColor = MaterialTheme.colorScheme.surfaceContainer
    ) { innerPadding ->

        Box(modifier = Modifier.padding(innerPadding)) {
            when(selectedTabIndex) {
                0 -> HomeContent(navHostController = navHostController)
                1 -> ExploreContent(navHostController = navHostController)
                2 -> MyCoursesContent(navHostController = navHostController)
                3 -> AccountContent(navHostController = navHostController)
            }
        }

    }
}

@Composable
fun HomeActions() {
    IconButton(
        onClick = {

        }
    ) {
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
fun ExploreActions() {

}


@Composable
fun MyCoursesActions() {
    IconButton(
        onClick = {

        }
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.alarm_24px),
            contentDescription = "Notification",
        )
    }
}


@Composable
fun AccountActions() {
    IconButton(
        onClick = {

        }
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.more_vert_24px),
            contentDescription = "Notification",
        )
    }
}




@PreviewLightDark
@Composable
private fun MainScreenPreview() {
    SemestaEduAppTheme {
        MainScreen(rememberNavController())
    }
}