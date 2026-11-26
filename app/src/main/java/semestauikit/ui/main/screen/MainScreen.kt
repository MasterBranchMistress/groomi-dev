package com.semestalabs.semestauikit.ui.main.screen

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import semestauikit.repository.DarkModePreference
import com.semestalabs.semestauikit.ui.main.components.SemestaAppBar
import com.semestalabs.semestauikit.ui.main.components.SemestaNavigationBar
import com.semestalabs.semestauikit.ui.main.data.homeTabItems
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import com.semestalabs.semestauikit.utils.openUrlInBrowser


@Composable
fun MainScreen(context: Context, navHostController: NavHostController) {

    val context = LocalContext.current
    val CODECANYON_URL = "https://codecanyon.net/item/semesta-ui-kit-the-ultimate-android-jetpack-compose-ui-kit/56761808?ref=semestalabs"

    var isDialogOpen by remember { mutableStateOf(false) }

    var selectedTabIndex by rememberSaveable { mutableIntStateOf(0) }

    val darkModePreference = remember { DarkModePreference(context) }
    val isDarkMode = darkModePreference.isDarkMode

    SemestaUIKitTheme {
        Scaffold(
            topBar = {
                SemestaAppBar(
                    isDarkTheme = isDarkMode,
                    onThemeIconClicked = { isDark ->
                        darkModePreference.updateDarkMode(isDark)

                    },
                    onInfoIconClicked = {
                        isDialogOpen = true
                    }
                )
            },
            bottomBar = {
                SemestaNavigationBar(
                    tabItems = homeTabItems,
                    selectedTabIndex = selectedTabIndex,
                    onNavigationItemClicked = { selectedIndex ->
                        selectedTabIndex = selectedIndex
                    })
            }
        ) { innerPadding ->

            if (isDialogOpen) {
                AppInfoDialog {
                    isDialogOpen = false
                    openUrlInBrowser(context, CODECANYON_URL)
                }
            }

            Box(modifier = Modifier.padding(innerPadding)) {
                when (selectedTabIndex) {
                    0 -> ComponentListContent(navHostController)
                    1 -> PageListContent(navHostController)
                    2 -> TemplateListContent(navHostController)
                }
            }

        }
    }

}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppInfoDialog(
    onDialogActionClick: () -> Unit
) {

    BasicAlertDialog(
        onDismissRequest = { onDialogActionClick() }
    ) {
        Surface(
            modifier = Modifier
                .wrapContentWidth()
                .wrapContentHeight(),
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = AlertDialogDefaults.TonalElevation
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.padding(24.dp)
            ) {

                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.calendar_month_24px),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .size(24.dp)
                )
                Text(
                    text = "Semesta UI Kit",
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                )
                Text(
                    text = "The Ultimate Jetpack Compose UI Kit to help developer build mobile app " +
                            "faster with ready to use components and app templates.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                )


                Button(
                    onClick = { onDialogActionClick() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Get Source Code",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

            }
        }
    }
}



@Preview
@Composable
fun HomeScreenPreview() {
    SemestaUIKitTheme {

        MainScreen(LocalContext.current, rememberNavController())
    }
}
