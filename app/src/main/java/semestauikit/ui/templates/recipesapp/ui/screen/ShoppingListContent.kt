package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.Ingredient
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.recipes
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.ChecklistItem
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.SemestaRecipeAppTheme


@Composable
fun ShoppingListContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {

    val ingredients: List<Ingredient> = recipes[0].ingredients
    var selectedOptions by remember { mutableStateOf<List<Ingredient>>(emptyList()) }


    LazyColumn(modifier = modifier) {

        itemsIndexed(ingredients) { index, ingredient ->

            ChecklistItem(
                ingredient = ingredient,
                isChecked = selectedOptions.contains(ingredient)
            ) {
                val selected = updateCheckedOption(selectedOptions, ingredient)
                selectedOptions = selected
            }

            if (index != ingredients.lastIndex) {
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

private fun updateCheckedOption(
    checkedOptions: List<Ingredient>,
    ingredient: Ingredient
) : List<Ingredient> {
    return if (checkedOptions.contains(ingredient)) {
        checkedOptions.minus(ingredient)
    } else {
        checkedOptions.plus(ingredient)
    }
}



@PreviewLightDark
@Composable
private fun ShoppingListContentPreview() {
    SemestaRecipeAppTheme{
        ShoppingListContent(navHostController = rememberNavController())
    }

}