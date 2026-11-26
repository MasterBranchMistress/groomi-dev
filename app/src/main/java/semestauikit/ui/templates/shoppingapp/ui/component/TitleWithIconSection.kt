package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun TitleWithIconSection(
    modifier: Modifier = Modifier,
    title: String,
    @DrawableRes actionIcon: Int,
    onActionClicked: () -> Unit = {}) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.weight(1f)

        )

        IconButton(
            onClick = {
                onActionClicked()
            }
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(actionIcon),
                contentDescription = "Action Icon",
            )
        }
    }

}

@PreviewLightDark
@Composable
private fun TitleWithIconSectionPreview() {
    SemestaShoppingAppTheme {
        Surface() {
            TitleWithIconSection(
                title = "Popular Products",
                actionIcon = R.drawable.grid_view_24px
            ) {

            }
        }
    }
}