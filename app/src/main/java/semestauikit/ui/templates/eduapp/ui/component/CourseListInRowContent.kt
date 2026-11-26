package com.semestalabs.semestauikit.ui.templates.eduapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.eduapp.data.Course
import com.semestalabs.semestauikit.ui.templates.eduapp.data.courses

@Composable
fun CourseListInRowContent(
    modifier: Modifier = Modifier,
    courseList: List<Course> = courses,
    onCourseItemClicked: (Int) -> Unit
) {

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = modifier
    ) {

        items(courseList) { item ->

            CourseGridItem(
                course = item,
                onCourseItemClicked = {
                    onCourseItemClicked(item.id)
                }
            )
        }
    }
}