package com.semestalabs.semestauikit.ui.templates.messagingapp.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideIn
import androidx.compose.animation.slideOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.users
import com.semestalabs.semestauikit.ui.templates.messagingapp.navigation.ChatScreenNav
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.MessageItem
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.SearchAppBar
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.UserItem
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme


@Composable
fun MainScreen(navHostController: NavHostController) {

    val listState = rememberLazyListState()
    val isScrolledOnTop by remember {
        derivedStateOf { listState.firstVisibleItemIndex == 0 }
    }
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            SearchAppBar() {
                expanded = it
            }
        },
        floatingActionButton = {
            AnimatedVisibility(
                visible = isScrolledOnTop && !expanded,
                enter = slideIn(tween(100, easing = LinearOutSlowInEasing)) { fullSize ->
                    IntOffset(0, 100)
                },
                exit = slideOut(tween(100, easing = FastOutSlowInEasing)) {
                    IntOffset(-0, 50)
                }
            ) {
                FloatingActionButton(
                    onClick = { /*TODO*/ },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = contentColorFor(MaterialTheme.colorScheme.primary)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.add_24px),
                        contentDescription = "Add"
                    )
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.primaryContainer
    ) { innerPadding ->

        LazyColumn(
            state = listState,
            modifier = Modifier.padding(innerPadding)
        ) {

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.padding(vertical = 16.dp)
                ) {
                    items(users) { user ->
                        UserItem(
                            user = user,
                        ) { }
                    }
                }
            }

            item {
                TitleSection(
                    title = "Pinned Messages (2)",
                    icon = R.drawable.keep_24px,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(
                                topStart = 24.dp,
                                topEnd = 24.dp
                            )
                        )
                        .padding(start = 16.dp, top = 24.dp, end = 16.dp, bottom = 16.dp)
                )

            }

            items(users.take(2)) { user ->
                MessageItem(
                    user = user,
                    onMessageItemClicked = {
                        navHostController.navigate(ChatScreenNav(userId = user.id))
                    }
                )
            }

            item {
                TitleSection(
                    title = "All Messages (10)",
                    icon = R.drawable.forum_24px,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = MaterialTheme.colorScheme.surface
                        )
                        .padding(start = 16.dp, top = 24.dp, end = 16.dp, bottom = 16.dp)
                )
            }

            items(users.subList(2, 9)) { user ->
                MessageItem(
                    user = user,
                    onMessageItemClicked = {
                        navHostController.navigate(ChatScreenNav(userId = user.id))
                    }
                )
            }

        }

    }
}


@PreviewLightDark
@Composable
private fun HomeScreenPreview() {
    SemestaNewsAppTheme {
        MainScreen(rememberNavController())
    }
}