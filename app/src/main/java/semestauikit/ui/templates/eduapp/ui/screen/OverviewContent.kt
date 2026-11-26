package com.semestalabs.semestauikit.ui.templates.eduapp.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.eduapp.data.Course
import com.semestalabs.semestauikit.ui.templates.eduapp.data.courses
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.CourseInfoSection
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme
import com.semestalabs.semestauikit.utils.formatDateFromString


@Composable
fun OverviewContent(
    modifier: Modifier = Modifier,
    course: Course
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.verticalScroll(rememberScrollState())
    ) {

        Text(
            text = course.description,
            style = MaterialTheme.typography.bodyMedium,
            lineHeight = 1.5.em,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp)
        )

        TitleSection(
            title = "About This Course",
            modifier = Modifier.padding(start = 16.dp, end = 16.dp)
        )

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainer
            ),
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
        ) {

            CourseInfoSection(
                label = "Author",
                value = course.authorName,
                icon = R.drawable.person_24px
            )

            CourseInfoSection(
                label = "Published at",
                value = formatDateFromString(
                    dateString = course.publishedAt,
                    inputPattern = "yyyy-MM-dd"
                ),
                icon = R.drawable.calendar_today_24px
            )

            CourseInfoSection(
                label = "Total Students",
                value = "5,456",
                icon = R.drawable.group_24px
            )

            CourseInfoSection(
                label = "Language",
                value = "English",
                icon = R.drawable.translate_24px
            )
            CourseInfoSection(
                label = "Duration",
                value = "7.5 hours",
                icon = R.drawable.schedule_24px
            )
            CourseInfoSection(
                label = "Total Lessons",
                value = "34 lessons",
                icon = R.drawable.play_circle_24px
            )
        }


    }
}




@PreviewLightDark
@Composable
private fun OverviewContentPreview() {
    SemestaEduAppTheme {
        Surface {
            OverviewContent(course = courses[0])
        }
    }
}