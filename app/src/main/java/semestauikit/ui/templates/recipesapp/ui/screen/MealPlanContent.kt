package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEachIndexed
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.dateItems
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.listOfMealByTime
import com.semestalabs.semestauikit.ui.templates.recipesapp.navigation.RecipeDetailScreenNav
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.RecipeListItem
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.SemestaRecipeAppTheme


@Composable
fun MealPlanContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {

    var selectedTabIndex by remember { mutableIntStateOf(0) }

    Column(modifier = modifier) {

        TabRow(
            selectedTabIndex = selectedTabIndex,
            indicator = { tabPositions ->
                if (selectedTabIndex < tabPositions.size) {
                    TabRowDefaults.PrimaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex])
                    )
                }
            }
        ) {
            dateItems.fastForEachIndexed { index, tabItem ->
                Tab(
                    text = {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                text = tabItem.day.substring(0, 3),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Normal,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = tabItem.date,
                                style = MaterialTheme.typography.titleMedium,
                                textAlign = TextAlign.Center
                            )
                        }
                           },
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index },
                )
            }
        }

        Box(modifier = Modifier.background(color = MaterialTheme.colorScheme.surface)) {
            LazyColumn(
                contentPadding = PaddingValues(top = 16.dp)
            ) {

                listOfMealByTime.forEach { eatingTime ->

                    item {
                        Text(
                            text = eatingTime.time,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .padding(horizontal = 16.dp)
                                .fillMaxWidth()
                                .background(color = MaterialTheme.colorScheme.surface),
                        )
                    }

                    itemsIndexed(eatingTime.recipes) { index, recipe ->
                        RecipeListItem(
                            recipe = recipe,
                        ) { id ->
                            navHostController.navigate(RecipeDetailScreenNav(recipeId = id))
                        }

                        if (index != eatingTime.recipes.lastIndex) {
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
        }
    }
}



@PreviewLightDark
@Composable
private fun MealPlanScreenPreview() {
    SemestaRecipeAppTheme{
        MealPlanContent(navHostController = rememberNavController())
    }
}