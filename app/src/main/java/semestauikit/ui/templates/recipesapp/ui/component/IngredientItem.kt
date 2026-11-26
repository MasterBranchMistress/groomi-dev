package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.Ingredient
import com.semestalabs.semestauikit.ui.templates.recipesapp.data.recipes
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.SemestaRecipeAppTheme


@Composable
fun IngredientItem(
    modifier: Modifier = Modifier,
    ingredient: Ingredient) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .width(200.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
            .padding(8.dp)
    ) {

        Image(
            painter = painterResource(ingredient.image),
            contentDescription = "Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(40.dp)
                .clip(shape = RoundedCornerShape(8.dp))
        )

        Column {
            Text(
                text = ingredient.name,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = ingredient.quantity,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}


@PreviewLightDark
@Composable
private fun IngredientItemPreview() {
    SemestaRecipeAppTheme{
        IngredientItem(ingredient = recipes[0].ingredients[0])
    }

}