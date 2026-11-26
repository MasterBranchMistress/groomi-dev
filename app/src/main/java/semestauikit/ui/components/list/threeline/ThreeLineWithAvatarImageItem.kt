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
import androidx.compose.foundation.shape.CircleShape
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
fun ThreeLineWithAvatarImageItem() {

    val items = listOf(
        TwoLineImageItem(
            title = "Alex Taylor",
            subtitle = "Hi, could you please review the latest software update and provide feedback " +
                    "by the end of the week? Thanks!",
            image = R.drawable.sample_user_profile_01
        ),
        TwoLineImageItem(
            title = "Jordan Smith",
            subtitle = "The team is looking forward to your presentation on the new product launch " +
                    "strategy. Let us know if you need any assistance.",
            image = R.drawable.sample_user_profile_02
        ),
        TwoLineImageItem(
            title = "Casey Brown",
            subtitle = "Please send over the final designs for the marketing campaign by tomorrow. " +
                    "We’re excited to see your creative ideas!",
            image = R.drawable.sample_user_profile_03
        ),
        TwoLineImageItem(
            title = "Jamie Lee",
            subtitle = "Can you share an update on the current marketing performance metrics? We " +
                    "need the report by EOD today.",
            image = R.drawable.sample_user_profile_04
        ),
        TwoLineImageItem(
            title = "Morgan White",
            subtitle = "Could you analyze last quarter’s data and prepare a summary for the team " +
                    "meeting on Friday? Thanks!",
            image = R.drawable.sample_user_profile_05
        ),
        TwoLineImageItem(
            title = "Sam Parker",
            subtitle = "Please confirm the schedule for next week’s sales training sessions. Let’s " +
                    "make sure everyone is on board.",
            image = R.drawable.sample_user_profile_06
        ),
        TwoLineImageItem(
            title = "Taylor Reed",
            subtitle = "Hi, could you update the HR portal with the latest policies? Let’s aim to " +
                    "complete this by the end of the day.",
            image = R.drawable.sample_user_profile_07
        ),
        TwoLineImageItem(
            title = "Drew Johnson",
            subtitle = "Please review the latest financial report and identify any discrepancies. " +
                    "Your input is invaluable.",
            image = R.drawable.sample_user_profile_08
        ),
        TwoLineImageItem(
            title = "Riley Adams",
            subtitle = "Can you finalize the wireframes for the app redesign project by Thursday? " +
                    "We’re eager to move forward.",
            image = R.drawable.sample_user_profile_09
        ),
        TwoLineImageItem(
            title = "Avery Campbell",
            subtitle = "There’s an increase in customer support requests this week. Please " +
                    "prioritize and ensure timely responses.",
            image = R.drawable.sample_user_profile_10
        )

    )

    LazyColumn(modifier = Modifier.background(MaterialTheme.colorScheme.surface)) {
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
                modifier = Modifier.padding(start = 72.dp)
            )

        }
    }
}


@Preview
@Composable
private fun ThreeLineWithAvatarImageItemPreview() {
    SemestaUIKitTheme {
        Surface {
            ThreeLineWithAvatarImageItem()
        }
    }
}