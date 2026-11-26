package com.semestalabs.semestauikit.ui.components.list.threeline

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.list.twoline.TwoLineTextItem
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import kotlin.random.Random
import kotlin.random.nextInt

@Composable
fun ThreeLineTextOnlyItem() {

    val items = listOf(
        TwoLineTextItem(
            title = "Mountain View",
            subtitle = "Experience the serenity of snow-capped peaks, where towering mountains touch the sky, offering breathtaking vistas and a sense of peace found only in high altitudes."
        ),
        TwoLineTextItem(
            title = "Forest Escape",
            subtitle = "Discover the beauty of lush greenery and misty woods, where the sound of rustling leaves and the scent of pine create an immersive escape into nature's heart."
        ),
        TwoLineTextItem(
            title = "Desert Adventure",
            subtitle = "Feel the heat and admire vast sandy landscapes stretching endlessly, with golden dunes and unique flora adapted to survive in extreme conditions."
        ),
        TwoLineTextItem(
            title = "Ocean Bliss",
            subtitle = "Waves crashing along a peaceful shoreline, where the blue horizon meets the sky, providing a soothing backdrop and the timeless rhythm of the sea."
        ),
        TwoLineTextItem(
            title = "Tranquil Lake",
            subtitle = "Waves crashing along a peaceful shoreline, where the blue horizon meets the sky, providing a soothing backdrop and the timeless rhythm of the sea."
        ),
        TwoLineTextItem(
            title = "Urban Skyline",
            subtitle = "City lights illuminating the night sky, creating a vibrant contrast of modern architecture against a backdrop of stars, showcasing the energy of urban life."
        ),
        TwoLineTextItem(
            title = "Countryside Charm",
            subtitle = "Rolling hills and golden fields at sunset, where nature meets pastoral life, capturing the essence of peaceful rural landscapes in warm evening light."
        ),
        TwoLineTextItem(
            title = "Starry Night",
            subtitle = "Gaze up at a sky full of stars and wonder, where constellations reveal themselves against a pitch-black canvas, offering a celestial spectacle above."
        ),
        TwoLineTextItem(
            title = "Winter Wonderland",
            subtitle = "Snow-covered landscapes with frosted trees, where every branch glistens under a blanket of snow, creating a magical, frosty atmosphere."
        ),
        TwoLineTextItem(
            title = "Golden Hour",
            subtitle = "Witness the warmth of sunrise over open fields, as the golden light casts long shadows and bathes the landscape in a soft, ethereal glow."
        )
    )

    LazyColumn {
        items(items) { item ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .clickable { }
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 16.dp)
                ) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )

                    Text(
                        text = item.subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 2

                    )

                }

                Text(
                    text = Random.nextInt(10..100).toString(),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelSmall,
                    textAlign = TextAlign.End,
                    modifier = Modifier
                        .align(Alignment.Top)
                        .padding(top = 16.dp)
                )

            }

            HorizontalDivider(
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            )

        }
    }
}


@Preview
@Composable
private fun ThreeLineTextOnlyItemPreview() {
    SemestaUIKitTheme {
        Surface {
            ThreeLineTextOnlyItem()
        }
    }
}