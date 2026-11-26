package com.semestalabs.semestauikit.ui.templates.messagingapp.ui.screen

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.User
import com.semestalabs.semestauikit.ui.templates.messagingapp.data.users
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.ContactItem
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.MessageItem
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.PhotoItem
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.SemestaMessagingAppTheme


@Composable
@OptIn(ExperimentalFoundationApi::class)
fun SearchResultScreen(
    modifier: Modifier = Modifier,
    categories: List<String>,
    selectedCategory: String,
    onCategorySelected: (String) -> Unit,
    onItemSelected: (User) -> Unit
) {
    LazyColumn(modifier = modifier) {
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { category ->
                    FilterChip(
                        selected = category == selectedCategory,
                        label = {
                            Text(text = category)
                        },
                        onClick = {
                            onCategorySelected(category)
                        },
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = category == selectedCategory,
                            borderColor = MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                    )
                }
            }
        }

        stickyHeader {
            TitleSection(
                title = "Messages",
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colorScheme.surface)
                    .padding(horizontal = 16.dp)
            )
        }

        items(users.takeLast(2)) { user ->
            MessageItem(
                user = user,
                onMessageItemClicked = {
                    onItemSelected(user)
                }
            )
        }

        stickyHeader {
            TitleSection(
                title = "Contacts",
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colorScheme.surface)
                    .padding(start = 16.dp, top = 8.dp, end = 16.dp)
            )
        }

        items(users.take(3)) { user ->
            ContactItem(
                user = user
            ) {
                onItemSelected(user)
            }
        }

        stickyHeader {
            TitleSection(
                title = "Photos",
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colorScheme.surface)
                    .padding(start = 16.dp, top = 8.dp, end = 16.dp)
            )
        }

        items(users.takeLast(3)) { user ->
            PhotoItem(
                user = user
            ) {
                onItemSelected(user)
            }
        }

    }
}

@PreviewLightDark
@Composable
private fun SearchResultScreenPreview() {

    val categories = listOf("All", "People", "Messages", "Photos", "Files")
    var selectedCategory by remember { mutableStateOf("All") }

    SemestaMessagingAppTheme {
        Surface {
            SearchResultScreen(
                categories = categories,
                selectedCategory = selectedCategory,
                onCategorySelected = {
                    selectedCategory = it
                }
            ) { }
        }
    }
}
