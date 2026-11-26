package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun ShoppingAppBar(
    modifier: Modifier = Modifier,
    title: String = "Shopping",
    actions: @Composable() (RowScope.() -> Unit) = {}
) {
    TopAppBar(
        modifier = modifier,
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Medium,
                fontFamily = FontFamily.Serif
            )
        },
        navigationIcon = {
            if (title == "Shopping") {
                IconButton(
                    onClick = { }
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.apparel_24px),
                        contentDescription = "App Logo"
                    )
                }
            }
        },
        actions = actions,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = contentColorFor(MaterialTheme.colorScheme.primary),
            actionIconContentColor = contentColorFor(MaterialTheme.colorScheme.primary),
            navigationIconContentColor = contentColorFor(MaterialTheme.colorScheme.primary)
        )
    )
}


@PreviewLightDark
@Composable
private fun ShoppingAppBarPreview() {
    SemestaShoppingAppTheme {
        ShoppingAppBar()
    }
}