package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.SemestaRecipeAppTheme

@Composable
fun TitleSection(
    modifier: Modifier = Modifier,
    title: String,
    actionLabel: String = "See More",
    onActionClicked: () -> Unit = {}) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = contentColorFor(MaterialTheme.colorScheme.surface),
            modifier = Modifier.weight(1f)

        )

        if (actionLabel.isNotEmpty()) {
            TextButton(
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                onClick = {
                    onActionClicked()
                }
            ) {
                Text(
                    text = actionLabel,
                    style = MaterialTheme.typography.labelSmall,
                )
            }
        }
    }

}


@PreviewLightDark
@Composable
private fun TitleSectionPreview() {
    SemestaRecipeAppTheme {
        TitleSection(title = "Popular Recipes") {

        }
    }
}
