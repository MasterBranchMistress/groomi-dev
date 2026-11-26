package com.semestalabs.semestauikit.ui.components.search

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun SearchScreen() {

    SemestaUIKitTheme {
        Scaffold(
            topBar = { SearchBarView() },
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ) { innerPadding ->

            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth()
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {

                Text(text = "Search Bar")
            }
        }
    }


}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBarView() {

    var keyword by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    val historyKeywords = listOf("Mountain View", "Desert Adventure", "Forest Escape", "Oceans Bliss")

    Box(modifier = Modifier.padding(
        horizontal = if (expanded) 0.dp else 24.dp,
        vertical = if (expanded) 0.dp else 8.dp)
    ) {
        SearchBar(
            modifier = Modifier.fillMaxWidth(),
            inputField = {
                SearchBarDefaults.InputField(
                    query = keyword,
                    onQueryChange = { keyword = it },
                    onSearch = { expanded = false },
                    expanded = expanded,
                    onExpandedChange = { expanded = it },
                    placeholder = {
                        Text(text = "Search in messages")
                    },
                    leadingIcon = {
                        if (expanded) {
                            IconButton(onClick = { expanded = false }) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(R.drawable.arrow_back_24px),
                                    contentDescription = "Mic"
                                )
                            }
                        } else {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.search_24px),
                                contentDescription = "Search"
                            )
                        }
                    },
                    trailingIcon = {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(end = 12.dp)
                        ) {
                            if (expanded) {
                                IconButton(onClick = { keyword = "" }) {
                                    Icon(
                                        imageVector = ImageVector.vectorResource(R.drawable.close_24px),
                                        contentDescription = "Mic"
                                    )
                                }
                            } else {
                            IconButton(onClick = { }) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(R.drawable.mic_24px),
                                    contentDescription = "Mic"
                                )
                            }

                            Image(
                                painter = painterResource(R.drawable.sample_user_profile_02),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(CircleShape),
                            )
                                }

                        }
                    }
                )
            },
            expanded = expanded,
            onExpandedChange = { expanded = it }
        ) {

            if (expanded) {
                LazyColumn {
                    items(historyKeywords) { item ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                                .heightIn(min = 56.dp)
                                .clickable { }
                                .padding(horizontal = 16.dp, vertical = 8.dp)

                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.history_24px),
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                            )

                            Text(
                                text = item,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                overflow = TextOverflow.Ellipsis,
                                maxLines = 1,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 16.dp)
                            )

                        }

                    }
                }
            }
        }
    }
}


@Preview
@Composable
private fun SearchScreenPreview() {
    SemestaUIKitTheme {
        Surface {
            SearchScreen()
        }
    }
}