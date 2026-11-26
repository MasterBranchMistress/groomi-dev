package com.semestalabs.semestauikit.ui.components.grid.imagewithtext

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


data class ImageWithTextItem(
    val title: String,
    val subtitle: String,
    @DrawableRes val image: Int
)

@Composable
fun ImageWithTextItem() {


    val items = listOf(
        ImageWithTextItem(
            title = "Mountains View",
            subtitle = "15 destinations",
            image = R.drawable.sample_image_mountain
        ),
        ImageWithTextItem(
            title = "Forests Escape",
            subtitle = "36 destinations",
            image = R.drawable.sample_image_forest
        ),
        ImageWithTextItem(
            title = "Deserts Adventure",
            subtitle = "12 destinations",
            image = R.drawable.sample_image_desert
        ),
        ImageWithTextItem(
            title = "Oceans & Beaches",
            subtitle = "24 destinations",
            image = R.drawable.sample_image_ocean
        ),
        ImageWithTextItem(
            title = "Lakes & Rivers",
            subtitle = "27 destinations",
            image = R.drawable.sample_image_lake
        ),
        ImageWithTextItem(
            title = "Grasslands & Meadows",
            subtitle = "14 destinations",
            image = R.drawable.sample_image_grassland
        ),
        ImageWithTextItem(
            title = "Winter Landscapes",
            subtitle = "4 destinations",
            image = R.drawable.sample_image_winter
        ),
        ImageWithTextItem(
            title = "Canyons & Cliffs",
            subtitle = "11 destinations",
            image = R.drawable.sample_image_canyon
        ),
        ImageWithTextItem(
            title = "Coastal Cliffs",
            subtitle = "12 destinations",
            image = R.drawable.sample_image_cliff
        ),
        ImageWithTextItem(
            title = "Countryside",
            subtitle = "25 destinations",
            image = R.drawable.sample_image_countryside
        )
    )

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 128.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(items) { item ->

            OutlinedCard(
                onClick = {  },
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Image(
                    painter = painterResource(item.image),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .clip(shape = RoundedCornerShape(16.dp))
                        .fillMaxWidth()
                        .height(168.dp),
                )

                Column(
                    modifier = Modifier
                        .padding(16.dp)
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
            }

        }
    }
}


@Preview
@Composable
private fun ImageWithTextItemPreview() {
    SemestaUIKitTheme {
        Surface {
            ImageWithTextItem()
        }
    }
}