package com.semestalabs.semestauikit.ui.components.carousel.uncontained

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.carousel.CarouselDefaults
import androidx.compose.material3.carousel.HorizontalUncontainedCarousel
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


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UncontainedCarouselView() {

    val items =
        listOf(
            CarouselItem(0, R.drawable.sample_image_cliff, "Image 1"),
            CarouselItem(1, R.drawable.sample_image_ocean, "Image 2"),
            CarouselItem(2, R.drawable.sample_image_winter, "Image 3"),
            CarouselItem(3, R.drawable.sample_image_grassland, "Image 4"),
            CarouselItem(4, R.drawable.sample_image_canyon, "Image 5"),
        )

    val state = rememberCarouselState { items.count() }

    HorizontalUncontainedCarousel(
        state = state,
        itemWidth = 140.dp,
        itemSpacing = 8.dp,
        flingBehavior = CarouselDefaults.singleAdvanceFlingBehavior(state = state)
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


@Preview
@Composable
private fun UncontainedCarouselViewPreview() {
    SemestaUIKitTheme {
        Surface {
            UncontainedCarouselView()
        }
    }
}
