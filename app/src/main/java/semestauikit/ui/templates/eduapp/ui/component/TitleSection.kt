package com.semestalabs.semestauikit.ui.templates.eduapp.ui.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme

@Composable
fun TitleSection(
    modifier: Modifier = Modifier,
    title: String,
    actionLabel: String = "",
    onActionClicked: () -> Unit = {}) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = contentColorFor(MaterialTheme.colorScheme.surfaceContainer),
            modifier = Modifier.weight(1f)

        )

        if (actionLabel.isNotEmpty()) {
            TextButton(
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                onClick = {
                    onActionClicked()
                }
            ) {
                Text(
                    text = actionLabel,
                    style = MaterialTheme.typography.labelMedium,
                )
            }
        }
    }

}


@PreviewLightDark
@Composable
private fun TitleSectionPreview() {
    SemestaEduAppTheme {
        TitleSection(
            title = "Continue Learning",
            actionLabel = "See All"
        )
    }
}