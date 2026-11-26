package com.semestalabs.semestauikit.ui.templates.messagingapp.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.SemestaMessagingAppTheme

@Composable
fun IconActionButton(
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int,
    title: String,
    onIconClick: () -> Unit = {}
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        onClick = {
            onIconClick()
        },
        modifier = modifier
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(icon),
            contentDescription = "Icon",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(start = 8.dp, top = 8.dp, end = 8.dp)
                .size(24.dp)
                .align(Alignment.CenterHorizontally)
        )

        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(start = 8.dp, top = 6.dp, end = 8.dp, bottom = 8.dp)
                .align(Alignment.CenterHorizontally)
        )
    }
}


@PreviewLightDark
@Composable
private fun IconActionButtonPreview() {
    SemestaMessagingAppTheme {
        IconActionButton(
            icon = R.drawable.call_24px,
            title = "Call",
        )
    }
}