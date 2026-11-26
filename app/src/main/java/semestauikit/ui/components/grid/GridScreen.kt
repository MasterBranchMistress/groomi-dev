package com.semestalabs.semestauikit.ui.components.grid

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.semestalabs.semestauikit.ui.components.grid.imageonly.ImageOnlyItem
import com.semestalabs.semestauikit.ui.components.grid.imagewithtext.ImageWithTextItem
import com.semestalabs.semestauikit.ui.components.grid.staggered.StaggeredItem
import com.semestalabs.semestauikit.ui.components.topappbar.small.SmallAppBarView
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


enum class GridType {
    ImageOnly, ImageWithText, Staggered
}

@Composable
fun GridScreen(
    gridType: String,
    title: String,
    navHostController: NavHostController
) {

    SemestaUIKitTheme {
        Scaffold(
            topBar = { SmallAppBarView(title) },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ) { innerPadding ->


            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth()
                    .fillMaxHeight()
            ) {
                when(gridType) {
                    GridType.ImageOnly.name -> ImageOnlyItem()
                    GridType.ImageWithText.name -> ImageWithTextItem()
                    GridType.Staggered.name -> StaggeredItem()

                }


            }
        }
    }
}