package com.semestalabs.semestauikit.ui.templates.eduapp.ui.screen

import androidx.compose.foundation.layout.PaddingValues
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
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.ProgressLearningItem
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme

@Composable
fun MyCoursesContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController) {

    LazyColumn(
        contentPadding = PaddingValues(top = 16.dp),
        modifier = modifier
    ) {
        itemsIndexed(courses.take(4)) { index, course ->
            ProgressLearningItem(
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
private fun MyCoursesContentPreview() {
    SemestaEduAppTheme {
        Surface(color = MaterialTheme.colorScheme.surfaceContainer) {
            MyCoursesContent(navHostController = rememberNavController())
        }
    }
}