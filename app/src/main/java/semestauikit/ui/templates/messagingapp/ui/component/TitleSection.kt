package com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.SemestaMessagingAppTheme


@Composable
fun TitleSection(
    modifier: Modifier = Modifier,
    title: String,
    @DrawableRes icon: Int? = null
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ) {
        icon?.let {
            Icon(
                imageVector = ImageVector.vectorResource(it),
                contentDescription = "Icon",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant

        )
    }
}

@PreviewLightDark
@Composable
private fun TitleSectionPreview() {
    SemestaMessagingAppTheme {
        TitleSection(
            title = "Pinned Messages (2)",
            icon = R.drawable.keep_24px,
        )
    }
}