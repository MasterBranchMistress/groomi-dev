package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.categories

@Composable
fun CategoryList(modifier: Modifier = Modifier) {
    LazyHorizontalGrid(
        rows = GridCells.Adaptive(minSize = 88.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        modifier = modifier
            .height(88.dp)
    ) {
        items(categories) { category ->
            CategoryItem(
                category = category
            ) {
                // On Category Item Clicked
            }
        }
    }
}