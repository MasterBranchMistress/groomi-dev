package com.semestalabs.semestauikit.ui.components.list.threeline

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.components.list.twoline.TwoLineIconItem
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import kotlin.random.Random
import kotlin.random.nextInt

@Composable
fun ThreeLineWithIconItem() {

    val items = listOf(
        TwoLineIconItem(
            title = "Mountain View",
            subtitle = "Experience the serenity of snow-capped peaks, where towering mountains " +
                    "touch the sky, offering breathtaking vistas and a sense of peace found only " +
                    "in high altitudes.",
            icon = R.drawable.landscape_24px
        ),
        TwoLineIconItem(
            title = "Forest Escape",
            subtitle = "Discover the beauty of lush greenery and misty woods, where the sound of " +
                    "rustling leaves and the scent of pine create an immersive escape into nature's " +
                    "heart.",
            icon = R.drawable.forest_24px
        ),
        TwoLineIconItem(
            title = "Desert Adventure",
            subtitle = "Feel the heat and admire vast sandy landscapes stretching endlessly, with " +
                    "golden dunes and unique flora adapted to survive in extreme conditions.",
            icon = R.drawable.landscape_24px
        ),
        TwoLineIconItem(
            title = "Ocean Bliss",
            subtitle = "Waves crashing along a peaceful shoreline, where the blue horizon meets the " +
                    "sky, providing a soothing backdrop and the timeless rhythm of the sea.",
            icon = R.drawable.waves_24px
        ),
        TwoLineIconItem(
            title = "Tranquil Lake",
            subtitle = "Waves crashing along a peaceful shoreline, where the blue horizon meets the " +
                    "sky, providing a soothing backdrop and the timeless rhythm of the sea.",
            icon = R.drawable.water_drop_24px
        ),
        TwoLineIconItem(
            title = "Urban Skyline",
            subtitle = "City lights illuminating the night sky, creating a vibrant contrast of " +
                    "modern architecture against a backdrop of stars, showcasing the energy of " +
                    "urban life.",
            icon = R.drawable.cloud_24px
        ),
        TwoLineIconItem(
            title = "Countryside Charm",
            subtitle = "Rolling hills and golden fields at sunset, where nature meets pastoral " +
                    "life, capturing the essence of peaceful rural landscapes in warm evening light.",
            icon = R.drawable.yard_24px
        ),
        TwoLineIconItem(
            title = "Starry Night",
            subtitle = "Gaze up at a sky full of stars and wonder, where constellations reveal " +
                    "themselves against a pitch-black canvas, offering a celestial spectacle above.",
            icon = R.drawable.bedtime_24px
        ),
        TwoLineIconItem(
            title = "Winter Wonderland",
            subtitle = "Snow-covered landscapes with frosted trees, where every branch glistens " +
                    "under a blanket of snow, creating a magical, frosty atmosphere.",
            icon = R.drawable.ac_unit_24px
        ),
        TwoLineIconItem(
            title = "Golden Hour",
            subtitle = "Witness the warmth of sunrise over open fields, as the golden light casts " +
                    "long shadows and bathes the landscape in a soft, ethereal glow.",
            icon = R.drawable.wb_twilight_24px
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
                Icon(
                    imageVector = ImageVector.vectorResource(item.icon),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                )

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
private fun ThreeLineWithIconItemPreview() {
    SemestaUIKitTheme {
        Surface {
            ThreeLineWithIconItem()
        }
    }
}