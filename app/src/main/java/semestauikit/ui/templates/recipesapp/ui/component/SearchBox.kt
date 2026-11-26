package com.semestalabs.semestauikit.ui.templates.recipesapp.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.recipesapp.ui.theme.SemestaRecipeAppTheme
import com.semestalabs.semestauikit.ui.templates.recipesapp.utils.isElementVisible


@Composable
fun SearchBox(
    modifier: Modifier = Modifier,
    input: String,
    onValueChange: (String) -> Unit = {},
    onVisibilityChange: (Boolean) -> Unit = {}
) {

    OutlinedTextField(
        modifier = modifier
            .isElementVisible {
                onVisibilityChange(it)
            }
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, bottom = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedTrailingIconColor = MaterialTheme.colorScheme.outlineVariant,
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedTrailingIconColor = MaterialTheme.colorScheme.outlineVariant,
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = Color.Transparent,
        ),
        readOnly = true,
        value = input,
        onValueChange = {
            onValueChange(it)
        },
        placeholder = {
            Text(text = "Find recipes")
        },
        trailingIcon = {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.search_24px),
                contentDescription = "Search"
            )
        }
    )
}

@PreviewLightDark
@Composable
private fun SearchBoxPreview() {
    var input by remember { mutableStateOf("") }
    SemestaRecipeAppTheme{
        SearchBox(
            input = input,
            onValueChange = { input = it },
            onVisibilityChange = {

            }
        )
    }
}