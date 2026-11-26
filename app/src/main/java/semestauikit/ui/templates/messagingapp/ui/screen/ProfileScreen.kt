package com.semestalabs.semestauikit.ui.templates.messagingapp.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.crusialMenu
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.generalMenu
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.users
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.IconActionButton
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.MenuType
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.ProfileMenuItem
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.SemestaMessagingAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navHostController: NavHostController,
    userId: Int
) {

    val user = users.find { user -> user.id == userId } ?: users[0]

    val rainbowColorsBrush = remember {
        Brush.sweepGradient(
            listOf(
                Color(0xFF9575CD),
                Color(0xFFBA68C8),
                Color(0xFFAED581),
                Color(0xFF4DD0E1),
                Color(0xFF9575CD)
            )
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Profile",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = { navHostController.popBackStack() }
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.arrow_back_24px),
                            contentDescription = "Arrow Back"
                        )
                    }
                },
                actions = {
                    TextButton (
                        onClick = { }
                    ) {
                        Text(text = "Edit")
                    }
                }
            )
        }
    ) { innerPadding ->

        LazyColumn(
            contentPadding = PaddingValues(24.dp),
            modifier = Modifier.padding(innerPadding)
        ) {

            item {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {

                    Box(
                        modifier = Modifier
                            .border(
                                border = BorderStroke(
                                    width = 2.dp,
                                    brush = rainbowColorsBrush
                                ),
                                shape = CircleShape
                            )

                    ) {
                        Image(
                            painter = painterResource(user.image),
                            contentDescription = "User Profile",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(92.dp)
                                .padding(6.dp)
                                .clip(CircleShape)
                        )
                    }

                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                    Text(
                        text = user.phone,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }

            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(vertical = 24.dp)
                ) {

                    IconActionButton(
                        icon = R.drawable.chat_24px,
                        title = "Chat",
                        modifier = Modifier.weight(1f)
                    ) { }

                    IconActionButton(
                        icon = R.drawable.call_24px,
                        title = "Call",
                        modifier = Modifier.weight(1f)
                    ) { }

                    IconActionButton(
                        icon = R.drawable.video_call_24px,
                        title = "Video",
                        modifier = Modifier.weight(1f)
                    ) { }

                    IconActionButton(
                        icon = R.drawable.search_24px,
                        title = "Search",
                        modifier = Modifier.weight(1f)
                    ) { }

                }
            }

            itemsIndexed(generalMenu) { index, menu ->

                val itemModifier = when (index) {
                    0 -> {
                        Modifier.clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    }
                    generalMenu.lastIndex -> {
                        Modifier.clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
                    }
                    else -> {
                        Modifier
                    }
                }


                ProfileMenuItem(
                    modifier = itemModifier,
                    menu = menu,
                )
            }

            item {
                Spacer(modifier = Modifier.size(24.dp))
            }

            itemsIndexed(crusialMenu) { index, menu ->

                val itemModifier = when (index) {
                    0 -> {
                        Modifier.clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    }
                    crusialMenu.lastIndex -> {
                        Modifier.clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
                    }
                    else -> {
                        Modifier
                    }
                }


                ProfileMenuItem(
                    modifier = itemModifier,
                    menu = menu,
                    menuType = MenuType.CRUSIAL
                )
            }
        }
    }
}

@Preview
@Composable
private fun ProfileScreenPreview() {
    SemestaMessagingAppTheme {
        ProfileScreen(
            navHostController = rememberNavController(),
            userId = users[0].id
        )
    }
}