package com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.User
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.users
import com.semestalabs.semestauikit.ui.templates.messagingapp.navigation.ProfileScreenNav
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.SemestaMessagingAppTheme


@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun ChatAppBar(
    user: User,
    navHostController: NavHostController
) {

    var isMenuExpanded by remember { mutableStateOf(false) }

    val menuList = listOf(
        "Search in Chat",
        "Mute Notifications",
        "Clear Chat History",
        "Report User"
    )

    TopAppBar(
        title = {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        navHostController.navigate(ProfileScreenNav(userId = user.id))
                    }
            ) {
                Image(
                    painter = painterResource(user.image),
                    contentDescription = "User Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                )
                Column {

                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(
                                    color = Color(0xFF4CAF50),
                                    shape = CircleShape
                                )
                        )
                        Text(
                            text = "Online",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Normal,
                            maxLines = 1,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        },
        navigationIcon = {
            IconButton(
                onClick = {
                    navHostController.popBackStack()
                }
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.arrow_back_24px),
                    contentDescription = "Back"
                )
            }
        },
        actions = {
            IconButton(
                onClick = { }
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.video_call_24px),
                    contentDescription = "More"
                )
            }
            IconButton(
                onClick = { }
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.call_24px),
                    contentDescription = "More"
                )
            }
            IconButton(
                onClick = {
                    isMenuExpanded = !isMenuExpanded
                }
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.more_vert_24px),
                    contentDescription = "More"
                )
            }
            DropDownMenu(
                menuList = menuList,
                isMenuExpanded = isMenuExpanded
            ) {
                isMenuExpanded = it
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = contentColorFor(MaterialTheme.colorScheme.primaryContainer),
            navigationIconContentColor = contentColorFor(MaterialTheme.colorScheme.primaryContainer),
            actionIconContentColor = contentColorFor(MaterialTheme.colorScheme.primaryContainer)
        )
    )
}

@Composable
fun DropDownMenu(
    menuList: List<String>,
    isMenuExpanded: Boolean,
    onExpandedChange: (Boolean) -> Unit = {},
) {
    DropdownMenu(
        expanded = isMenuExpanded,
        onDismissRequest = {
            onExpandedChange(!isMenuExpanded)
        }
    ) {


        menuList.forEach {item ->
            DropdownMenuItem(
                text = {
                    Text(
                        text = item,
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Normal,
                        modifier = Modifier.widthIn(min = 112.dp, max = 280.dp)
                    )
                },
                onClick = {
                    onExpandedChange(!isMenuExpanded)
                }
            )
        }

    }
}

@PreviewLightDark
@Composable
private fun ChatAppBarPreview() {
    SemestaMessagingAppTheme {
        ChatAppBar(
            user = users[0],
            navHostController = rememberNavController()
        )
    }
}