package com.semestalabs.semestauikit.ui.templates.eduapp.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import com.semestalabs.semestauikit.ui.templates.eduapp.data.Lesson
import com.semestalabs.semestauikit.ui.templates.eduapp.data.courses
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme


@Composable
fun LessonListItem(
    modifier: Modifier = Modifier,
    lesson: Lesson,
    onLessonClicked: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .clickable {
                onLessonClicked()
            }
            .background(color = MaterialTheme.colorScheme.surfaceContainerLow)
            .padding(12.dp)
    ) {

        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.play_circle_filled_24px),
            contentDescription = "Play",
            tint = MaterialTheme.colorScheme.outline
        )

        Column(
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .weight(1f)
        ) {

            Text(
                text = lesson.title,
                style = MaterialTheme.typography.titleSmall,
                color = contentColorFor(MaterialTheme.colorScheme.surfaceContainerLow),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Text(
                text = lesson.time + " Mins",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.secondary
            )
        }

        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.check_circle_24px),
            contentDescription = "Check",
            tint = MaterialTheme.colorScheme.outlineVariant
        )
    }
}


@PreviewLightDark
@Composable
private fun LessonListItemPreview() {
    SemestaEduAppTheme {
        LessonListItem(
            lesson = courses[0].chapters[0].lessons[0],
        ) {

        }
    }
}
