package com.semestalabs.semestauikit.ui.components.list.twoline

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
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun TwoLineWithTextAvatarItem() {

    val items = listOf(
        TwoLineTextItem(
            title = "Alice Johnson",
            subtitle = "Software Engineer"
        ),
        TwoLineTextItem(
            title = "Michael Smith",
            subtitle = "Product Manager"
        ),
        TwoLineTextItem(
            title = "Jessica Brown",
            subtitle = "Graphic Designer"
        ),
        TwoLineTextItem(
            title = "Daniel Lee",
            subtitle = "Marketing Specialist"
        ),
        TwoLineTextItem(
            title = "Sarah Wilson",
            subtitle = "Data Analyst"
        ),
        TwoLineTextItem(
            title = "David Martinez",
            subtitle = "Sales Representative"
        ),
        TwoLineTextItem(
            title = "Emily Davis",
            subtitle = "Human Resources"
        ),
        TwoLineTextItem(
            title = "James Taylor",
            subtitle = "Accountant"
        ),
        TwoLineTextItem(
            title = "Olivia Anderson",
            subtitle = "UX/UI Designer"
        ),
        TwoLineTextItem(
            title = "William Thomas",
            subtitle = "Customer Support"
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
                        maxLines = 1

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
private fun TwoLineWithTextAvatarItemPreview() {
    SemestaUIKitTheme {
        Surface {
            TwoLineWithTextAvatarItem()
        }
    }
}