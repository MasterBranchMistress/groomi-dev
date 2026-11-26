package com.semestalabs.semestauikit.ui.components.grid.staggered

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun StaggeredItem() {

    val images = listOf(
        R.drawable.sample_image_mountain_2,
        R.drawable.sample_image_forest,
        R.drawable.sample_image_desert,
        R.drawable.sample_image_ocean,
        R.drawable.sample_image_lake,
        R.drawable.sample_image_grassland,
        R.drawable.sample_image_winter,
        R.drawable.sample_image_canyon_2,
        R.drawable.sample_image_cliff,
        R.drawable.sample_image_countryside,
    )

    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Adaptive(minSize = 128.dp),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalItemSpacing = 16.dp,
    ) {
        items(images) { image ->

            Image(
                painter = painterResource(image),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .clip(RoundedCornerShape(8.dp)),
            )

        }
    }
}


@Preview
@Composable
private fun StaggeredItemPreview() {
    SemestaUIKitTheme {
        Surface {
            StaggeredItem()
        }
    }
}