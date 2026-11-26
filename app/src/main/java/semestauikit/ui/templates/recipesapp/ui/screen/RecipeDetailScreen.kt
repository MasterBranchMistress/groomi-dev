package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideIn
import androidx.compose.animation.slideOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FabPosition
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.recipes
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.IngredientsContent
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.InstructionItem
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.RecipeDetailAppBar
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.SemestaRecipeAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreen(
    navHostController: NavHostController,
    recipeId: Int) {

    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(rememberTopAppBarState())
    val isCollapsed by remember { derivedStateOf { scrollBehavior.state.collapsedFraction >= 0.5f } }

    val recipe by remember { mutableStateOf(recipes.find { it.id == recipeId } ?: recipes[0]) }

    Scaffold(
        topBar = {
            RecipeDetailAppBar(
                isCollapsed = isCollapsed,
                scrollBehavior = scrollBehavior,
                recipe = recipe
            ) {
                navHostController.popBackStack()
            }
        },
        floatingActionButton = {

            AnimatedVisibility(
                visible = !isCollapsed,
                enter = slideIn(tween(100, easing = LinearOutSlowInEasing)) { fullSize ->
                    IntOffset(0, 100)
                },
                exit = slideOut(tween(100, easing = FastOutSlowInEasing)) {
                    IntOffset(-0, 50)
                }
            ) {
                ExtendedFloatingActionButton(
                    onClick = { },
                    icon = {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.mode_comment_24px),
                            contentDescription = "Edit"
                        )
                    },
                    text = {
                        Text(
                            text = "Comments",
                            style = MaterialTheme.typography.labelLarge
                        )
                    },
                    containerColor = MaterialTheme.colorScheme.tertiary,
                )
            }
        },
        floatingActionButtonPosition = FabPosition.End,
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection)
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
        ) {

            item {

                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                ) {
                    Image(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .clip(RoundedCornerShape(16.dp)),
                        painter = painterResource(recipe.image),
                        contentDescription = "Image",
                        contentScale = ContentScale.Crop,
                    )

                    Text(
                        text = recipe.description,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Normal,
                        maxLines = 4,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                TitleSection(
                    title = "Ingredients",
                    actionLabel = "",
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp)
                )
                IngredientsContent(recipe = recipe)
            }



            item {
                TitleSection(
                    title = "Instructions",
                    actionLabel = "",
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp)
                )
            }


            itemsIndexed(recipe.instructions){ index, instruction ->

                InstructionItem(instruction = instruction)

                if (index != recipes.lastIndex) {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                }
            }
        }
    }
}




@PreviewLightDark
@Composable
private fun RecipeDetailScreenPreview() {
    SemestaRecipeAppTheme{
        RecipeDetailScreen(
            navHostController = rememberNavController(),
            recipeId = recipes[0].id
        )
    }
}