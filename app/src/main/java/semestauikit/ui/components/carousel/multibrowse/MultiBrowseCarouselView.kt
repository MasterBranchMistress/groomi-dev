package com.semestalabs.semestauikit.ui.components.carousel.multibrowse

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import semestauikit.data.CarouselItem
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@ExperimentalMaterial3Api
@Composable
fun MultiBrowseCarouselView() {

    val items =
        listOf(
            CarouselItem(0, R.drawable.sample_image_mountain, "Image 1"),
            CarouselItem(1, R.drawable.sample_image_desert, "Image 2"),
            CarouselItem(2, R.drawable.sample_image_lake, "Image 3"),
            CarouselItem(3, R.drawable.sample_image_forest, "Image 4"),
            CarouselItem(4, R.drawable.sample_image_grassland, "Image 5"),
        )

    val state = rememberCarouselState { items.count() }

    HorizontalMultiBrowseCarousel(
        state = state,
        preferredItemWidth = 186.dp,
        itemSpacing = 8.dp
    ) { index ->
        val item = items[index]

        Image(
            modifier = Modifier
                .height(205.dp)
                .maskClip(MaterialTheme.shapes.extraLarge),
            painter = painterResource(id = item.image),
            contentDescription = item.contentDescription,
            contentScale = ContentScale.Crop
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
private fun MultiBrowseCarouselPreview() {
    SemestaUIKitTheme {
        Surface {
            MultiBrowseCarouselView()
        }
    }
}
