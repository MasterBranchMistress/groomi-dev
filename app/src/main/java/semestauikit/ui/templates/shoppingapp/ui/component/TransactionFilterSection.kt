package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun TransactionFilterSection(
    modifier: Modifier = Modifier,
    onDateFilterClicked: () -> Unit = {},
    onStatusFilterClicked: () -> Unit = {}
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
    ) {
        FilterChip(
            selected = true,
            label = {
                Text(text = "All Dates")
            },
            trailingIcon = {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.arrow_drop_down_24px),
                    contentDescription = "Arrow Down"
                )
            },
            onClick = {
                onDateFilterClicked()
            },
            modifier = Modifier.weight(1f)
        )
        FilterChip(
            selected = true,
            label = {
                Text(text = "All Status")
            },
            trailingIcon = {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.arrow_drop_down_24px),
                    contentDescription = "Arrow Down"
                )
            },
            onClick = {
                onStatusFilterClicked()
            },
            modifier = Modifier.weight(1f)
        )
    }
}

@PreviewLightDark
@Composable
private fun TransactionFilterSectionPreview() {
    SemestaShoppingAppTheme {
        Surface() {
            TransactionFilterSection() {

            }
        }
    }
}
