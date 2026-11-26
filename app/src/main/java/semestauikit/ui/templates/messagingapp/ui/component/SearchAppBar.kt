package com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarColors
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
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
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.screen.SearchResultScreen


@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun SearchAppBar(
    modifier: Modifier = Modifier,
    onSearchExpandedChange: (Boolean) -> Unit = {}
) {

    var keyword by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    val categories = listOf("All", "People", "Messages", "Photos", "Files")
    var selectedCategory by remember { mutableStateOf("All") }

    Box(modifier = modifier
        .padding(
            horizontal = if (expanded) 0.dp else 16.dp,
            vertical = if (expanded) 0.dp else 8.dp
        )
    ) {
        SearchBar(
            modifier = Modifier
                .fillMaxWidth(),
            inputField = {
                SearchBarDefaults.InputField(
                    query = keyword,
                    onQueryChange = { keyword = it },
                    onSearch = {  },
                    expanded = expanded,
                    onExpandedChange = {
                        expanded = it
                        onSearchExpandedChange(expanded)
                   },
                    placeholder = {
                        Text(text = "Search in messages")
                    },
                    leadingIcon = {
                        if (expanded) {
                            IconButton(onClick = {
                                expanded = false
                                onSearchExpandedChange(expanded)
                            }) {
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
            colors = SearchBarColors(
                containerColor = if (expanded) { MaterialTheme.colorScheme.surface } else { MaterialTheme.colorScheme.primary.copy(alpha = 0.1f) },
                dividerColor = Color.Transparent

            ),
            expanded = expanded,
            onExpandedChange = {
                expanded = it
                onSearchExpandedChange(expanded)
            }
        ) {
            AnimatedVisibility(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.surface)
                    .fillMaxWidth(),
                visible = expanded
            ) {
                SearchResultScreen(
                    categories = categories,
                    selectedCategory = selectedCategory,
                    onCategorySelected = {
                        selectedCategory = it
                    },
                    onItemSelected = { }
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun SearchAppBarPreview() {
    SearchAppBar()
}