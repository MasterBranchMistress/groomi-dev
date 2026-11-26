package com.semestalabs.semestauikit.ui.templates.newsapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.newsapp.data.NewsCategory

@Composable
fun NewsCategoryContent(
    modifier: Modifier = Modifier,
    categoryList: List<NewsCategory>,
    onCategoryClicked: (String) -> Unit = {}
) {

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = modifier
    ) {

        items(categoryList) {category ->
            NewsCategoryItem(category = category) {
                onCategoryClicked(it.name)
            }
        }
    }

}