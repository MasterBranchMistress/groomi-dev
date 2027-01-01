package com.dev.groomi.shared.ui.layouts

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.People
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.groomi.notifications.viewmodel.ReadNotificationsUiState

enum class GroomiDestination(
    val title: String,
    val label: String
) {
    DASHBOARD("My Dashboard", "Home"),
    SCHEDULE("My Schedule", "My Schedule"),
    CUSTOMERS("My Customers", "My Customers"),
    ACCOUNT("My Account", "Account")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroomiMainScreen(
    dashboardContent: @Composable () -> Unit,
    scheduleContent: @Composable () -> Unit,
    customersContent: @Composable () -> Unit,
    accountContent: @Composable () -> Unit,
    readNotificationsUiState: ReadNotificationsUiState,
    onOpenNotificationsDialog: () -> Unit
) {
    var selectedTab by rememberSaveable {
        mutableStateOf(GroomiDestination.DASHBOARD)
    }
    val unreadCount = readNotificationsUiState.notifications.count { !it.isRead }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(selectedTab.title)
                },
                actions = {
                    when (selectedTab) {
                        GroomiDestination.DASHBOARD -> {
                            BadgedBox(
                                badge = {
                                    if (unreadCount > 0) {
                                        Badge(
                                            modifier = Modifier.offset(x = (-12).dp, y = 12.dp).size(13.dp)
                                        ) {
                                            Text(
                                                text = if (unreadCount > 99) "99+" else unreadCount.toString()
                                            )
                                        }
                                    }
                                }
                            ) {
                                IconButton(onClick = onOpenNotificationsDialog) {
                                    Icon(
                                        imageVector = Icons.Default.Notifications,
                                        contentDescription = "Notifications"
                                    )
                                }
                            }
                        }

                        GroomiDestination.SCHEDULE -> {
                            IconButton(onClick = {}) {
                                Icon(
                                    imageVector = Icons.Outlined.CalendarMonth,
                                    contentDescription = "Schedule actions"
                                )
                            }
                        }

                        GroomiDestination.CUSTOMERS -> Unit
                        GroomiDestination.ACCOUNT -> Unit
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == GroomiDestination.DASHBOARD,
                    onClick = {
                        selectedTab = GroomiDestination.DASHBOARD
                    },
                    icon = {
                        Icon(Icons.Outlined.Dashboard, contentDescription = null)
                    },
                    label = { Text("Home") }
                )

                NavigationBarItem(
                    selected = selectedTab == GroomiDestination.SCHEDULE,
                    onClick = {
                        selectedTab = GroomiDestination.SCHEDULE
                    },
                    icon = {
                        Icon(Icons.Outlined.CalendarMonth, contentDescription = null)
                    },
                    label = { Text("Schedule") }
                )

                NavigationBarItem(
                    selected = selectedTab == GroomiDestination.CUSTOMERS,
                    onClick = {
                        selectedTab = GroomiDestination.CUSTOMERS
                    },
                    icon = {
                        Icon(Icons.Outlined.People, contentDescription = null)
                    },
                    label = { Text("Customers") }
                )

                NavigationBarItem(
                    selected = selectedTab == GroomiDestination.ACCOUNT,
                    onClick = {
                        selectedTab = GroomiDestination.ACCOUNT
                    },
                    icon = {
                        Icon(Icons.Outlined.AccountCircle, contentDescription = null)
                    },
                    label = { Text("Account") }
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.surface
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedTab) {
                GroomiDestination.DASHBOARD -> dashboardContent()
                GroomiDestination.SCHEDULE -> scheduleContent()
                GroomiDestination.CUSTOMERS -> customersContent()
                GroomiDestination.ACCOUNT -> accountContent()
            }
        }
    }
}