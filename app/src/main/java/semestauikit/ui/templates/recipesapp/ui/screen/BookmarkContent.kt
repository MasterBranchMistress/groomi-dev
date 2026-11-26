package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.recipes
import com.semestalabs.semestauikit.ui.templates.recipesapp.navigation.RecipeDetailScreenNav
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.RecipeListItem
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.SemestaRecipeAppTheme

@Composable
fun BookmarkContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {

    LazyColumn(modifier = modifier) {
            itemsIndexed(recipes.take(7)) { index, recipe ->
                RecipeListItem(
                    recipe = recipe
                ) { id ->
                    navHostController.navigate(RecipeDetailScreenNav(recipeId = id))
                }

                if (index != recipes.lastIndex) {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
                        modifier = Modifier
                            .background(color = MaterialTheme.colorScheme.surface)
                            .padding(horizontal = 16.dp)
                    )

                }
            }
        }
}



@PreviewLightDark
@Composable
private fun BookmarkContentPreview() {
    SemestaRecipeAppTheme{
        BookmarkContent(navHostController = rememberNavController())
    }
}