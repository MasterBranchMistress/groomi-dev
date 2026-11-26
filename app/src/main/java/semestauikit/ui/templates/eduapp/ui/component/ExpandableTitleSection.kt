package com.semestalabs.semestauikit.ui.templates.eduapp.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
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
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme


@Composable
fun ExpandableTitleSection(
    modifier: Modifier = Modifier,
    title: String,
    isExpanded: Boolean
) {

    val icon = if (isExpanded) {
        R.drawable.arrow_drop_up_24px
    } else {
        R.drawable.arrow_drop_down_24px

    }
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.surface)
            .height(56.dp)
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Normal,
            maxLines = 1,
            color = contentColorFor(MaterialTheme.colorScheme.surface),
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )

        Icon(
            imageVector = ImageVector.vectorResource(icon),
            contentDescription = "Drop Down",
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}


@PreviewLightDark
@Composable
private fun ExpandableTitleSectionPreview() {
    SemestaEduAppTheme {
        ExpandableTitleSection(
            title = "Title Here",
            isExpanded = false
        )
    }
}
