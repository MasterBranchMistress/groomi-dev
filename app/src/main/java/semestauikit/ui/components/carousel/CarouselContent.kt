package com.semestalabs.semestauikit.ui.components.carousel

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.carousel.multibrowse.MultiBrowseCarouselView
import com.semestalabs.semestauikit.ui.components.carousel.uncontained.UncontainedCarouselView
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarouselContent() {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        // Multi Browse Carousel
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Multi Browse Carousel")
            MultiBrowseCarouselView()
        }

        // Uncontained Carousel
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Uncontained Carousel")
            UncontainedCarouselView()
        }
    }
}


@Preview
@Composable
private fun RadioButtonContentPreview() {
    SemestaUIKitTheme {
        Surface {
            CarouselContent()
        }
    }
}