package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.SettingsMenuItem
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.accountSettingsMenu
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun SettingMenuListItem(
    modifier: Modifier = Modifier,
    item: SettingsMenuItem,
    onMenuItemClick: (Int) -> Unit = {}
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .background(MaterialTheme.colorScheme.surface)
            .clickable {
                onMenuItemClick(item.id)
            }
            .padding(16.dp)
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(item.icon),
            contentDescription = item.title,
            tint = MaterialTheme.colorScheme.outline
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = item.subtitle,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Light,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.chevron_right_24px),
            contentDescription = "Arrow Right",
            tint = MaterialTheme.colorScheme.outline
        )
    }
}


@PreviewLightDark
@Composable
private fun SettingMenuListItemPreview() {
    SemestaShoppingAppTheme {
        Surface(
            color = MaterialTheme.colorScheme.primary
        ) {
            SettingMenuListItem(
                item = accountSettingsMenu[0]
            ) {

            }
        }
    }
}
