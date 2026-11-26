package com.semestalabs.semestauikit.ui.templates.eduapp.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.eduapp.data.AccountMenu
import com.semestalabs.semestauikit.ui.templates.eduapp.data.generalMenu
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme

@Composable
fun AccountMenuItem(
    modifier: Modifier = Modifier,
    menu: AccountMenu) {

    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .heightIn(min = 56.dp)
            .clickable { }
            .padding(horizontal = 16.dp, vertical = 8.dp)

    ) {
        Icon(
            imageVector = ImageVector.vectorResource(menu.icon),
            contentDescription = null,
            modifier = Modifier
                .size(24.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
        )

        Text(
            text = menu.title,
            style = MaterialTheme.typography.bodyLarge,
            color = contentColorFor(MaterialTheme.colorScheme.surface),
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
            modifier = Modifier
                .weight(1f)
                .padding(end = 16.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = menu.supportingText ?: "",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )

            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.keyboard_arrow_right_24px),
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
            )
        }

    }
}



@PreviewLightDark
@Composable
private fun AccountMenuItemPreview() {
    SemestaEduAppTheme {
        AccountMenuItem(menu = generalMenu[0])
    }
}