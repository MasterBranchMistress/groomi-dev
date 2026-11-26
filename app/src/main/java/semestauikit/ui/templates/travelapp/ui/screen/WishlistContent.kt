package com.semestalabs.semestauikit.ui.templates.travelapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.semestalabs.semestauikit.ui.templates.travelapp.data.tourPackages
import com.semestalabs.semestauikit.ui.templates.travelapp.navigation.TravelDetailScreenNav
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.component.TravelListItem
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.theme.SemestaTravelAppTheme

@Composable
fun WishlistContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {

    LazyColumn(
        contentPadding = PaddingValues(bottom = 8.dp),
        modifier = modifier.background(
            color = MaterialTheme.colorScheme.surface
        )
    ) {

        itemsIndexed(tourPackages) { index, tourPackage ->
            TravelListItem(
                tourPackage = tourPackage,
                modifier = Modifier.padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = if (index == 0) 16.dp else 8.dp,
                    bottom = if (index == tourPackages.lastIndex) 16.dp else 8.dp
                )
            ) {
                navHostController.navigate(
                    TravelDetailScreenNav(travelId = it)
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun WishlistContentPreview() {
    SemestaTravelAppTheme {
        Surface {
            WishlistContent(navHostController = NavHostController(LocalContext.current))
        }
    }
}