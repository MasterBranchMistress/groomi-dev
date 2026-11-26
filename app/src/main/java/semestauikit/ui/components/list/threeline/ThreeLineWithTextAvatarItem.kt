package com.semestalabs.semestauikit.ui.components.list.threeline

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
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
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.components.list.twoline.TwoLineTextItem
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun ThreeLineWithTextAvatarItem() {

    val items = listOf(
        TwoLineTextItem(
            title = "Alice Johnson",
            subtitle = "Hi, could you please review the latest software update and provide " +
                    "feedback by the end of the week? Thanks!"
        ),
        TwoLineTextItem(
            title = "Michael Smith",
            subtitle = "The team is looking forward to your presentation on the new product launch " +
                    "strategy. Let us know if you need any assistance."
        ),
        TwoLineTextItem(
            title = "Jessica Brown",
            subtitle = "Please send over the final designs for the marketing campaign by tomorrow. " +
                    "We’re excited to see your creative ideas!"
        ),
        TwoLineTextItem(
            title = "Daniel Lee",
            subtitle = "Can you share an update on the current marketing performance metrics? We " +
                    "need the report by EOD today."
        ),
        TwoLineTextItem(
            title = "Sarah Wilson",
            subtitle = "Could you analyze last quarter’s data and prepare a summary for the team " +
                    "meeting on Friday? Thanks!"
        ),
        TwoLineTextItem(
            title = "David Martinez",
            subtitle = "Please confirm the schedule for next week’s sales training sessions. Let’s " +
                    "make sure everyone is on board."
        ),
        TwoLineTextItem(
            title = "Emily Davis",
            subtitle = "Hi, could you update the HR portal with the latest policies? Let’s aim to " +
                    "complete this by the end of the day."
        ),
        TwoLineTextItem(
            title = "James Taylor",
            subtitle = "Please review the latest financial report and identify any discrepancies. " +
                    "Your input is invaluable."
        ),
        TwoLineTextItem(
            title = "Olivia Anderson",
            subtitle = "Can you finalize the wireframes for the app redesign project by Thursday? " +
                    "We’re eager to move forward."
        ),
        TwoLineTextItem(
            title = "William Thomas",
            subtitle = "There’s an increase in customer support requests this week. Please " +
                    "prioritize and ensure timely responses."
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
                Text(
                    text = item.title.substring(startIndex = 0, endIndex = 1),
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer)
                        .wrapContentHeight(Alignment.CenterVertically),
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
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            )

        }
    }
}

@Preview
@Composable
private fun ThreeLineWithTextAvatarItemPreview() {
    SemestaUIKitTheme {
        Surface {
            ThreeLineWithTextAvatarItem()
        }
    }
}