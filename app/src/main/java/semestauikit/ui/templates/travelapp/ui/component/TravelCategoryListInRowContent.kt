package com.semestalabs.semestauikit.ui.templates.travelapp.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.travelapp.data.TravelCategory


@Composable
fun TravelCategoryListInRowContent(
    modifier: Modifier = Modifier,
    categoryList: List<TravelCategory>,
    onCategoryClicked: (Int) -> Unit = {}
) {
    LazyRow (
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.surface),
    ) {

        items(categoryList) { category ->
            TravelCategoryItem(
                category = category,
            ) {
                onCategoryClicked(category.id)
            }
        }
    }
}
