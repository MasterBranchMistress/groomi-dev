package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun SearchBox(
    modifier: Modifier = Modifier,
    placeholder: String = "Search product",
    onSearchClicked: () -> Unit = {}
) {
    OutlinedTextField(
        modifier = modifier
            .clickable { onSearchClicked() }
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, bottom = 24.dp, top = 8.dp),
        shape = RoundedCornerShape(32.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedTrailingIconColor = MaterialTheme.colorScheme.outline,
            focusedTrailingIconColor = MaterialTheme.colorScheme.outline,
            unfocusedBorderColor = Color.Transparent,
            focusedBorderColor = Color.Transparent,
            unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
        ),
        readOnly = true,
        value = "",
        onValueChange = { },
        placeholder = {
            Text(
                text = placeholder,
                fontWeight = FontWeight.Light
            )
        },
        trailingIcon = {
            IconButton(
                onClick = { }
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.search_24px),
                    contentDescription = "Search"
                )
            }
        }
    )
}


@PreviewLightDark
@Composable
private fun SearchBoxPreview() {
    SemestaShoppingAppTheme {
        Surface(
            color = MaterialTheme.colorScheme.primary
        ) {
            SearchBox()
        }
    }
}