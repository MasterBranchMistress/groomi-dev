package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.Recipe


@Composable
fun RecipeVideoInRowContent(
    modifier: Modifier = Modifier,
    recipes: List<Recipe>,
    onRecipeVideoItemClicked: (Int) -> Unit = {}
) {
    LazyRow (
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.surface)
    ) {

        items(recipes) { recipe ->
            RecipeVideoItem(recipe = recipe) {
                onRecipeVideoItemClicked(recipe.id)
            }
        }
    }
}