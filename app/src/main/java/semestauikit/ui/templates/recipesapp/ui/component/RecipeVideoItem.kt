package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.Recipe
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.recipes
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.SemestaRecipeAppTheme


@Composable
fun RecipeVideoItem(
    modifier: Modifier = Modifier,
    recipe: Recipe,
    onRecipeVideoItemClicked: (Int) -> Unit = {}
) {

    Card(
        shape = RoundedCornerShape(24.dp),
        modifier = modifier
            .height(224.dp)
            .width(168.dp),
        onClick = {
            onRecipeVideoItemClicked(recipe.id)
        }
    ) {
        Box(
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(recipe.image),
                contentDescription = "Headline",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(224.dp)
                    .clip(shape = RoundedCornerShape(18.dp))
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(18.dp))
                    .size(100.dp)
                    .matchParentSize()
                    .height(224.dp)
                    .background(color = Color.Black.copy(alpha = 0.2f))
            )

            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.play_circle_filled_24px),
                contentDescription = "Play",
                modifier = Modifier.size(56.dp),
                tint = Color.White
            )

            Text(
                text = recipe.category,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Light,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.tertiaryContainer)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                    .background(
                        brush = Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f))
                        )
                    )
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(start = 16.dp, top = 8.dp, end = 16.dp, bottom = 16.dp)
            ) {

                Text(
                    text = recipe.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Normal,
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.timer_24px),
                            contentDescription = "Time",
                            tint = Color.LightGray,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = recipe.timeToCook,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Light,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = Color.LightGray
                        )
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.skillet_24px),
                            contentDescription = "Time",
                            tint = Color.LightGray,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = recipe.cookingLevel,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Light,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = Color.LightGray
                        )
                    }
                }

            }

        }

    }
}



@PreviewLightDark
@Composable
private fun RecipeVideoItemPreview() {
    SemestaRecipeAppTheme{
        RecipeVideoItem(recipe = recipes[0]) {

        }
    }
}