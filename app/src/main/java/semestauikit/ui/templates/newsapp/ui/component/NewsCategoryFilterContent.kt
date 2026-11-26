package com.semestalabs.semestauikit.ui.templates.newsapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun NewsCategoryFilterContent(
    modifier: Modifier = Modifier,
    categoryList: List<String>,
    selectedCategory: String,
    onCategoryClicked: (String) -> Unit = {}
) {

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ) {
        items(categoryList) {category ->
            FilterChip(
                selected = category == selectedCategory,
                label = {
                    Text(text = category)
                },
                onClick = {
                    onCategoryClicked(category)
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
