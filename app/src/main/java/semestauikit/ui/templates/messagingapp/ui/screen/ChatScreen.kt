package com.semestalabs.semestauikit.ui.templates.messagingapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.users
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.ChatAppBar
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.MessageBox
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.SemestaMessagingAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    navHostController: NavHostController,
    userId: Int) {

    val user = users.find { user -> user.id == userId } ?: users[0]

    var messageValue by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            ChatAppBar(user, navHostController)
        }
    ) { innerPadding ->
        Column(modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
        ) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                state = rememberLazyListState(),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(
                        color = MaterialTheme.colorScheme.surfaceContainer
                    )
            ) {
                items(user.messages) { message ->
                    MessageBox(message)
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.primaryContainer
                    )
            ) {
                OutlinedTextField(
                    value = messageValue,
                    onValueChange = {
                        messageValue = it
                    },
                    maxLines = 1,
                    singleLine = true,
                    placeholder = {
                        Text(
                            text = "Type a message",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    trailingIcon = {
                        IconButton(
                            onClick = { },
                            modifier = Modifier
                                .padding(end = 4.dp)
                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.mic_24px),
                                contentDescription = "Mic"
                            )
                        }
                    },
                    shape = RoundedCornerShape(32.dp),
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 16.dp, top = 16.dp, bottom = 16.dp)
                )

                FilledIconButton (
                    onClick = { },
                    modifier = Modifier
                        .padding(end = 8.dp)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.add_24px),
                        contentDescription = "Send"
                    )
                }
            }
        }
    }

}

@PreviewLightDark
@Composable
private fun ChatScreenPreview() {
    SemestaMessagingAppTheme {
        ChatScreen(
            navHostController = rememberNavController(),
            userId = users[9].id
        )
    }
}