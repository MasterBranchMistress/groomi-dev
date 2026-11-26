package com.semestalabs.semestauikit.ui.templates.eduapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastForEachIndexed
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.eduapp.data.courses
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.CourseDetailAppBar
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.CourseTitleSection
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.ProductBottomAppBar
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme

@Composable
fun DetailCourseScreen(
    navHostController: NavHostController,
    courseId: Int
) {

    val course = courses.find { course -> course.id == courseId } ?: courses[0]

    var selectedTabIndex by remember { mutableIntStateOf(0) }

    val tabItems = listOf("Overview", "Chapters", "Discussion")


    Scaffold(
        topBar = {
            CourseDetailAppBar(
                navHostController = navHostController
            )
        },
        bottomBar = {
            ProductBottomAppBar(price = course.price) { }
        }
            ) { innerPadding ->

                Column(modifier = Modifier.padding(innerPadding)) {

                    Image(
                        painter = painterResource(course.image),
                        contentDescription = "Course Image",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(216.dp)
                            .padding(16.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )

                    Column(
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 8.dp)
                    ) {

                        CourseTitleSection(
                            title = course.title,
                            category = course.category,
                            rating = course.rating,
                            totalRating = course.totalRating
                        )

                    }

                    TabRow(
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        selectedTabIndex = selectedTabIndex,
                        indicator = { tabPositions ->
                            if (selectedTabIndex < tabPositions.size) {
                                TabRowDefaults.SecondaryIndicator(
                                    color = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex])
                                )
                            }
                        }
                    ) {
                        tabItems.fastForEachIndexed { index, tabItem ->
                            Tab(
                                text = { Text(
                                    text = tabItem,
                                    style = MaterialTheme.typography.titleSmall
                                ) },
                                selected = selectedTabIndex == index,
                                onClick = { selectedTabIndex = index },
                                selectedContentColor = MaterialTheme.colorScheme.onSurface,
                                unselectedContentColor = MaterialTheme.colorScheme.outline
                            )
                        }
                    }
                    when (selectedTabIndex) {
                        0 -> OverviewContent(course = course)
                        1 -> ChapterContent(chapterList = course.chapters)
                        2 -> DiscussionContent(navHostController = navHostController)
                    }

                }

        }
}



@PreviewLightDark
@Composable
private fun DetailCourseScreenPreview() {
    SemestaEduAppTheme {
        DetailCourseScreen(
            navHostController = rememberNavController(),
            courseId = courses[0].id
        )
    }

}