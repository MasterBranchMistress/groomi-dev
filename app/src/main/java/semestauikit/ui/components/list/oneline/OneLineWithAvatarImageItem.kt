package com.semestalabs.semestauikit.ui.components.list.oneline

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
import androidx.compose.foundation.shape.CircleShape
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


@Composable
fun OneLineWithAvatarImageItem() {

    val items = listOf(
        OneLineImageItem(
            title = "Alex Taylor",
            image = R.drawable.sample_user_profile_01
        ),
        OneLineImageItem(
            title = "Jordan Smith",
            image = R.drawable.sample_user_profile_02
        ),
        OneLineImageItem(
            title = "Casey Brown",
            image = R.drawable.sample_user_profile_03
        ),
        OneLineImageItem(
            title = "Jamie Lee",
            image = R.drawable.sample_user_profile_04
        ),
        OneLineImageItem(
            title = "Morgan White",
            image = R.drawable.sample_user_profile_05
        ),
        OneLineImageItem(
            title = "Sam Parker",
            image = R.drawable.sample_user_profile_06
        ),
        OneLineImageItem(
            title = "Taylor Reed",
            image = R.drawable.sample_user_profile_07
        ),
        OneLineImageItem(
            title = "Drew Johnson",
            image = R.drawable.sample_user_profile_08
        ),
        OneLineImageItem(
            title = "Riley Adams",
            image = R.drawable.sample_user_profile_09
        ),
        OneLineImageItem(
            title = "Avery Campbell",
            image = R.drawable.sample_user_profile_10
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
                        .size(40.dp)
                        .clip(CircleShape),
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
private fun OneLineWithAvatarImageItemPreview() {
    SemestaUIKitTheme {
        Surface {
            OneLineWithAvatarImageItem()
        }
    }
}