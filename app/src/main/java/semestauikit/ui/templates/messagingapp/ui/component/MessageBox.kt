package com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.Message
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.users
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.SemestaMessagingAppTheme


@Composable
fun MessageBox(message: Message) {
    Box(
        contentAlignment = if (message.isSentByMe) Alignment.CenterEnd else Alignment.CenterStart,
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = if (message.isSentByMe) 24.dp else 0.dp,
                bottom = 16.dp,
                end = if (message.isSentByMe) 0.dp else 24.dp
            )
    ) {
        Column(
            horizontalAlignment = Alignment.End,
            modifier = Modifier
                .background(
                    color = if (message.isSentByMe) {
                        MaterialTheme.colorScheme.tertiaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceContainerHighest
                    },
                    shape = RoundedCornerShape(
                        topStart = 24.dp,
                        topEnd = 24.dp,
                        bottomStart = if (message.isSentByMe) 24.dp else 0.dp,
                        bottomEnd = if (message.isSentByMe) 0.dp else 24.dp,
                    )
                )
                .padding(16.dp)
        ) {
            Text(
                text = message.text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = message.time,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)

            )
        }
    }
}

@PreviewLightDark
@Composable
private fun MessageBoxPreview() {
    SemestaMessagingAppTheme {
        MessageBox(users[1].messages[0])
    }
}