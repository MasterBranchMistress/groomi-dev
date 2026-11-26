package com.semestalabs.semestauikit.ui.components.list.oneline

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


data class OneLineImageItem(
    val title: String,
    @DrawableRes val image: Int
)

@Composable
fun OneLineWithImageItem() {

    val items = listOf(
        OneLineImageItem(
            title = "Mountains",
            image = R.drawable.sample_image_mountain
        ),
        OneLineImageItem(
            title = "Forests",
            image = R.drawable.sample_image_forest
        ),
        OneLineImageItem(
            title = "Deserts",
            image = R.drawable.sample_image_desert
        ),
        OneLineImageItem(
            title = "Oceans & Beaches",
            image = R.drawable.sample_image_ocean
        ),
        OneLineImageItem(
            title = "Lakes & Rivers",
            image = R.drawable.sample_image_lake
        ),
        OneLineImageItem(
            title = "Grasslands & Meadows",
            image = R.drawable.sample_image_grassland
        ),
        OneLineImageItem(
            title = "Winter Landscapes",
            image = R.drawable.sample_image_winter
        ),
        OneLineImageItem(
            title = "Canyons & Cliffs",
            image = R.drawable.sample_image_canyon
        ),
        OneLineImageItem(
            title = "Coastal Cliffs",
            image = R.drawable.sample_image_cliff
        ),
        OneLineImageItem(
            title = "Countryside",
            image = R.drawable.sample_image_countryside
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
                Image(
                    painter = painterResource(item.image),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(12.dp)),
                )

                Text(
                    text = item.title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 16.dp)
                )

                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.keyboard_arrow_right_24px),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                )

            }

        }
    }
}


@Preview
@Composable
private fun OneLineWithImageItemPreview() {
    SemestaUIKitTheme {
        Surface {
            OneLineWithImageItem()
        }
    }
}