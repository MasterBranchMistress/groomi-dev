package com.semestalabs.semestauikit.ui.templates.eduapp.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.eduapp.data.Course
import com.semestalabs.semestauikit.ui.templates.eduapp.data.courses
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme

@Composable
fun ProgressLearningItem(
    modifier: Modifier = Modifier,
    course: Course,
    headerTitle: String = "",
    onCourseClicked: (Int) -> Unit = {}
) {


    val progressToPercentage = (course.finishedLessons.toFloat() / course.totalLessons.toFloat()) * 100

    Card(
        onClick = {
            onCourseClicked(course.id)
        },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (headerTitle.isEmpty()) {
                MaterialTheme.colorScheme.surface
            } else {
                MaterialTheme.colorScheme.primaryContainer
            }
        ),
        modifier = modifier
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(course.image),
                contentDescription = "Course Image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(104.dp)
                    .clip(RoundedCornerShape(12.dp))
            )

            Column {
                Text(
                    text = if (headerTitle.isNotEmpty()) {
                        headerTitle.uppercase()
                    } else {
                        course.authorName.uppercase()
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = course.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                LinearProgressIndicator(
                    progress = { progressToPercentage / 100 },
                    strokeCap = StrokeCap.Round,
                    color = MaterialTheme.colorScheme.tertiary,
                    trackColor = if (headerTitle.isNotEmpty()) {
                        MaterialTheme.colorScheme.surfaceContainerLowest
                    } else {
                        MaterialTheme.colorScheme.surfaceContainerHighest
                    },
                    modifier = Modifier
                        .padding(top = 10.dp)
                        .fillMaxWidth()
                        .height(6.dp)
                )

                Row(modifier = Modifier.padding(top = 4.dp)) {
                    Text(
                        text = "${"%.0f".format(progressToPercentage)}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "${course.finishedLessons}/${course.totalLessons} Lessons",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }


            }
        }
    }
}



@PreviewLightDark
@Composable
private fun ContinueLearningItemPreview() {
    SemestaEduAppTheme {
        ProgressLearningItem(
            course = courses[3],
            headerTitle = "Continue Learning",
        )
    }
}