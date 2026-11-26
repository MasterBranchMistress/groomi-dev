package com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.User
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.users
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.SemestaMessagingAppTheme

@Composable
fun PhotoItem(
    modifier: Modifier = Modifier,
    user: User,
    onMessageItemClicked: () -> Unit,
    ) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.surface)
            .clickable {
                onMessageItemClicked()
            }
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = user.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = user.messages.last().text,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                fontWeight = if (user.messages.last().isUnread) { FontWeight.SemiBold } else { FontWeight.Normal },
                overflow = TextOverflow.Ellipsis
            )
        }

        Box(
            contentAlignment = Alignment.BottomEnd
        ) {
            user.messages.last().image?.let {
                Image(
                    painter = painterResource(it),
                    contentDescription = "Avatar",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(64.dp)
                        .padding(4.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
            }
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.photo_camera_24px),
                contentDescription = "Photo",
                tint = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.5f),
                modifier = Modifier
                    .size(24.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = CircleShape
                    )
                    .padding(4.dp)
            )
        }

    }
}

@PreviewLightDark
@Composable
private fun MessageItemPreview() {
    SemestaMessagingAppTheme {
        Surface {
            PhotoItem(
                user = users[9]
            ) { }
        }
    }
}