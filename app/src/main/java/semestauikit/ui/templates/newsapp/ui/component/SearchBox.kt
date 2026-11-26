package com.semestalabs.semestauikit.ui.templates.newsapp.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme


@Composable
fun SearchBox(
    modifier: Modifier = Modifier,
    placeholder: String = "Search",
    value: String = "",
    onValueChange: (String) -> Unit = {}
) {
    OutlinedTextField(
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedTrailingIconColor = MaterialTheme.colorScheme.outline,
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedTrailingIconColor = MaterialTheme.colorScheme.outline,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
            focusedBorderColor = MaterialTheme.colorScheme.outline,
        ),
        value = value,
        onValueChange = {
            onValueChange(value)
        },
        placeholder = {
            Text(text = placeholder)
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
    SemestaNewsAppTheme {
        SearchBox(
            placeholder = "Search News"
        ) {

        }
    }
}
