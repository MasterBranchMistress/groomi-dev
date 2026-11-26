package com.semestalabs.semestauikit.ui.templates.eduapp.ui.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.eduapp.data.courses
import com.semestalabs.semestauikit.ui.templates.eduapp.navigation.DetailCourseScreenNav
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.CourseListInRowContent
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.CourseListItem
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.ProgressLearningItem
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme

@Composable
fun HomeContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {

    LazyColumn(modifier = modifier) {

        item {
            ProgressLearningItem(
                course = courses[1],
                headerTitle = "Continue Learning",
                modifier = Modifier
                    .padding(start = 16.dp, end = 16.dp, top = 16.dp)
            )
        }

        item {
            TitleSection(
                title = "Courses For You",
                actionLabel = "See More",
                modifier = Modifier
                    .padding(start = 16.dp, end = 16.dp, top = 12.dp)

            )

            CourseListInRowContent(
                courseList = courses.take(5),
            ) {
                navHostController.navigate(DetailCourseScreenNav(courseId = it))
            }
        }


        item {
            TitleSection(
                title = "Popular Courses",
                actionLabel = "See More",
                modifier = Modifier
                    .padding(start = 16.dp, end = 16.dp, top = 12.dp)

            )
            CourseListInRowContent(
                courseList = courses.takeLast(5)
            ) {
                navHostController.navigate(DetailCourseScreenNav(courseId = it))
            }
        }

        item {

            TitleSection(
                title = "New Courses",
                actionLabel = "See More",
                modifier = Modifier
                    .padding(start = 16.dp, end = 16.dp, top = 12.dp)

            )
        }

        itemsIndexed(courses) { index, course ->

            CourseListItem(
                course = course,
                modifier = Modifier.padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = if (index == 0) 0.dp else 8.dp,
                    bottom = if (index == courses.lastIndex) 16.dp else 8.dp
                )
            ) {
                navHostController.navigate(DetailCourseScreenNav(courseId = it))
            }
        }
    }

}


@PreviewLightDark
@Composable
private fun HomeContentPreview() {
    SemestaEduAppTheme {
        Surface(color = MaterialTheme.colorScheme.surfaceContainer) {
            HomeContent(navHostController = rememberNavController())
        }
    }
}