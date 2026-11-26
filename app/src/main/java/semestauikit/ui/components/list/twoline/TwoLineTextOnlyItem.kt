package com.semestalabs.semestauikit.ui.components.list.twoline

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
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme
import kotlin.random.Random
import kotlin.random.nextInt

data class TwoLineTextItem(
    val title: String,
    val subtitle: String
)

@Composable
fun TwoLineTextOnlyItem() {

    val items = listOf(
        TwoLineTextItem(
            title = "Mountain View",
            subtitle = "Experience the serenity of snow-capped peaks"
        ),
        TwoLineTextItem(
            title = "Forest Escape",
            subtitle = "Discover the beauty of lush greenery and misty woods"
        ),
        TwoLineTextItem(
            title = "Desert Adventure",
            subtitle = "Feel the heat and admire vast sandy landscapes"
        ),
        TwoLineTextItem(
            title = "Ocean Bliss",
            subtitle = "Waves crashing along a peaceful shoreline"
        ),
        TwoLineTextItem(
            title = "Tranquil Lake",
            subtitle = "A calm lake reflecting the sky at dawn"
        ),
        TwoLineTextItem(
            title = "Urban Skyline",
            subtitle = "City lights illuminating the night sky"
        ),
        TwoLineTextItem(
            title = "Countryside Charm",
            subtitle = "Rolling hills and golden fields at sunset"
        ),
        TwoLineTextItem(
            title = "Starry Night",
            subtitle = "Gaze up at a sky full of stars and wonder"
        ),
        TwoLineTextItem(
            title = "Winter Wonderland",
            subtitle = "Snow-covered landscapes with frosted trees"
        ),
        TwoLineTextItem(
            title = "Golden Hour",
            subtitle = "Witness the warmth of sunrise over open fields"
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
private fun TwoLineTextOnlyItemPreview() {
    SemestaUIKitTheme {
        Surface {
            TwoLineTextOnlyItem()
        }
    }
}