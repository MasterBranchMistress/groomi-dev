package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.recipes
import com.semestalabs.semestauikit.ui.templates.recipesapp.navigation.RecipeDetailScreenNav
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.PopularRecipeInRowContent
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.RecipeCategoryInRowContent
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.RecipeListItem
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.RecipeOfTheWeekCard
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.RecipeVideoInRowContent
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.SearchBox
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.SemestaRecipeAppTheme

@Composable
fun HomeContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController,
    onSearchBoxVisibleChange: (Boolean) -> Unit = {}) {

    var input by remember { mutableStateOf("") }

    val recommendedRecipes by remember { mutableStateOf(recipes.subList(0, 4)) }
    val popularRecipes by remember { mutableStateOf(recipes.subList(3, 7)) }
    val latestRecipes by remember { mutableStateOf(recipes.subList(5, 10)) }
    val recipeOfTheWeek by remember { mutableStateOf(recipes[9]) }

    LazyColumn(
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.surface)
    ) {

        item {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(
                            bottomStart = 24.dp,
                            bottomEnd = 24.dp
                        )
                    )
                    .padding(bottom = 12.dp)
            ) {

                SearchBox(
                    input = input,
                    onValueChange = { input = it },
                    onVisibilityChange = {
                        onSearchBoxVisibleChange(it)
                    }
                )
            }
        }

        item {
            TitleSection(
                title = "Recommended Recipes",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            RecipeVideoInRowContent(
                recipes = recommendedRecipes,
                onRecipeVideoItemClicked = { id ->
                    navHostController.navigate(RecipeDetailScreenNav(recipeId = id))
                }
            )
        }

        item {
            TitleSection(
                title = "Categories",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            RecipeCategoryInRowContent()
        }

        item {
            RecipeOfTheWeekCard(
                recipe = recipeOfTheWeek,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 8.dp)
            ) { id ->
                navHostController.navigate(RecipeDetailScreenNav(recipeId = id))
            }
        }

        item {
            TitleSection(
                title = "Popular Recipes",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            PopularRecipeInRowContent(
                popularRecipes = popularRecipes,
                onPopularRecipeItemClicked = { id ->
                    navHostController.navigate(RecipeDetailScreenNav(recipeId = id))
                }
            )
        }

        item {
            TitleSection(
                title = "New Recipes",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        itemsIndexed(latestRecipes) { index, recipe ->
            RecipeListItem(
                recipe = recipe,
                onRecipeItemClicked = { id ->
                    navHostController.navigate(RecipeDetailScreenNav(recipeId = id))
                })

            if (index != recipes.lastIndex) {
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

            }

        }


    }
}



@PreviewLightDark
@Composable
private fun HomeContentPreview() {
    SemestaRecipeAppTheme{
        HomeContent(navHostController = rememberNavController())
    }
}