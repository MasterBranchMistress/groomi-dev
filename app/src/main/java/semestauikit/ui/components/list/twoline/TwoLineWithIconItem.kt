package com.semestalabs.semestauikit.ui.components.list.twoline

import androidx.annotation.DrawableRes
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
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import kotlin.random.Random
import kotlin.random.nextInt


data class TwoLineIconItem(
    val title: String,
    val subtitle: String,
    @DrawableRes val icon: Int
)


@Composable
fun TwoLineWithIconItem() {

    val items = listOf(
        TwoLineIconItem(
            title = "Mountain View",
            subtitle = "Experience the serenity of snow-capped peaks",
            icon = R.drawable.landscape_24px
        ),
        TwoLineIconItem(
            title = "Forest Escape",
            subtitle = "Discover the beauty of lush greenery and misty woods",
            icon = R.drawable.forest_24px
        ),
        TwoLineIconItem(
            title = "Desert Adventure",
            subtitle = "Feel the heat and admire vast sandy landscapes",
            icon = R.drawable.landscape_24px
        ),
        TwoLineIconItem(
            title = "Ocean Bliss",
            subtitle = "Waves crashing along a peaceful shoreline",
            icon = R.drawable.waves_24px
        ),
        TwoLineIconItem(
            title = "Tranquil Lake",
            subtitle = "A calm lake reflecting the sky at dawn",
            icon = R.drawable.water_drop_24px
        ),
        TwoLineIconItem(
            title = "Urban Skyline",
            subtitle = "City lights illuminating the night sky",
            icon = R.drawable.cloud_24px
        ),
        TwoLineIconItem(
            title = "Countryside Charm",
            subtitle = "Rolling hills and golden fields at sunset",
            icon = R.drawable.yard_24px
        ),
        TwoLineIconItem(
            title = "Starry Night",
            subtitle = "Gaze up at a sky full of stars and wonder",
            icon = R.drawable.bedtime_24px
        ),
        TwoLineIconItem(
            title = "Winter Wonderland",
            subtitle = "Snow-covered landscapes with frosted trees",
            icon = R.drawable.ac_unit_24px
        ),
        TwoLineIconItem(
            title = "Golden Hour",
            subtitle = "Witness the warmth of sunrise over open fields",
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
                        maxLines = 1

                    )

                }


                Text(
                    text = Random.nextInt(10..100).toString(),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelSmall,
                    textAlign = TextAlign.End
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
private fun TwoLineWithIconItemPreview() {
    SemestaUIKitTheme {
        Surface {
            TwoLineWithIconItem()
        }
    }
}