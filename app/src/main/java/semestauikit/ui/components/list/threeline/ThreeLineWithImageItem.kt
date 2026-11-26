package com.semestalabs.semestauikit.ui.components.list.threeline

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.components.list.twoline.TwoLineImageItem
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun ThreeLineWithImageItem() {

    val items = listOf(
        TwoLineImageItem(
            title = "Mountains View",
            subtitle = "Experience the serenity of snow-capped peaks, where towering mountains " +
                    "touch the sky, offering breathtaking vistas and a sense of peace found only " +
                    "in high altitudes.",
            image = R.drawable.sample_image_mountain
        ),
        TwoLineImageItem(
            title = "Forests Escape",
            subtitle = "Discover the beauty of lush greenery and misty woods, where the sound of " +
                    "rustling leaves and the scent of pine create an immersive escape into nature's " +
                    "heart.",
            image = R.drawable.sample_image_forest
        ),
        TwoLineImageItem(
            title = "Deserts Adventure",
            subtitle = "Feel the heat and admire vast sandy landscapes stretching endlessly, with " +
                    "golden dunes and unique flora adapted to survive in extreme conditions.",
            image = R.drawable.sample_image_desert
        ),
        TwoLineImageItem(
            title = "Oceans & Beaches",
            subtitle = "Waves crashing along a peaceful shoreline, where the blue horizon meets the " +
                    "sky, providing a soothing backdrop and the timeless rhythm of the sea.",
            image = R.drawable.sample_image_ocean
        ),
        TwoLineImageItem(
            title = "Lakes & Rivers",
            subtitle = "Waves crashing along a peaceful shoreline, where the blue horizon meets the " +
                    "sky, providing a soothing backdrop and the timeless rhythm of the sea.",
            image = R.drawable.sample_image_lake
        ),
        TwoLineImageItem(
            title = "Grasslands & Meadows",
            subtitle = "Expansive grasslands and wildflower-filled meadows stretch across the " +
                    "horizon, offering a peaceful retreat into nature where open skies meet rolling " +
                    "fields.",
            image = R.drawable.sample_image_grassland
        ),
        TwoLineImageItem(
            title = "Winter Landscapes",
            subtitle = "Snow-covered landscapes with frosted trees, where every branch glistens " +
                    "under a blanket of snow, creating a magical, frosty atmosphere.",
            image = R.drawable.sample_image_winter
        ),
        TwoLineImageItem(
            title = "Canyons & Cliffs",
            subtitle = "Marvel at the dramatic rock faces and deep valleys carved over millennia, " +
                    "showcasing layers of earth’s history in striking formations and breathtaking " +
                    "vistas.",
            image = R.drawable.sample_image_canyon
        ),
        TwoLineImageItem(
            title = "Coastal Cliffs",
            subtitle = "Experience the awe of steep cliffs overlooking the endless ocean, where " +
                    "waves crash against rocky shores, creating a dynamic and powerful seascape.",
            image = R.drawable.sample_image_cliff
        ),
        TwoLineImageItem(
            title = "Countryside",
            subtitle = "Rolling hills and golden fields at sunset, where nature meets pastoral " +
                    "life, capturing the essence of peaceful rural landscapes in warm evening light.",
            image = R.drawable.sample_image_countryside
        )
    )

    LazyColumn(
        modifier = Modifier.background(MaterialTheme.colorScheme.surface)
    ) {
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
                Image(
                    painter = painterResource(item.image),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(12.dp)),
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

                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.keyboard_arrow_right_24px),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                )

            }

            HorizontalDivider(
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                modifier = Modifier.padding(start = 88.dp)
            )

        }
    }
}


@Preview
@Composable
private fun ThreeLineWithImageItemPreview() {
    SemestaUIKitTheme {
        Surface {
            ThreeLineWithImageItem()
        }
    }
}