package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun ProductBottomAppBar(
    modifier: Modifier = Modifier,
    primaryActionLabel: String,
    secondaryActionLabel: String,
    onPrimaryActionClicked: () -> Unit = {},
    onSecondaryActionClicked: () -> Unit = {},
) {
    BottomAppBar(
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(
                onClick = {
                    onPrimaryActionClicked()
                },
                modifier = modifier.weight(1f)
            ) {
                Text(
                    text = primaryActionLabel.uppercase(),
                )
            }
            Button(
                onClick = {
                    onSecondaryActionClicked()
                },
                modifier = modifier.weight(1f)
            ) {
                Text(
                    text = secondaryActionLabel.uppercase(),
                )
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun ProductBottomAppBarPreview() {
    SemestaShoppingAppTheme {
        ProductBottomAppBar(
            primaryActionLabel = "Add to Cart",
            secondaryActionLabel = "Buy Now"
        ) { }
    }
}