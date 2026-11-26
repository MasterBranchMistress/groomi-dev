package com.semestalabs.semestauikit.ui.templates.eduapp.ui.screen

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.eduapp.data.authors
import com.semestalabs.semestauikit.ui.templates.eduapp.data.courses
import com.semestalabs.semestauikit.ui.templates.eduapp.navigation.DetailCourseScreenNav
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.CategoryList
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.CourseListItem
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.TopAuthorsContent
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme

@Composable
fun ExploreContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController) {

    val categories = listOf(
        "All",
        "Programming",
        "Data Science",
        "Design",
        "Photography",
        "Marketing",
        "Business",
        "Health & Fitness",
        "Personal Development",
        "Music",
        "Finance & Accounting",
        "Teaching & Academics",
        "Lifestyle",
    )

    var selectedCategory by remember { mutableStateOf(categories[0]) }

    LazyColumn(modifier = modifier) {

        item {
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 8.dp),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedTrailingIconColor = MaterialTheme.colorScheme.outlineVariant,
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedTrailingIconColor = MaterialTheme.colorScheme.outlineVariant,
                    unfocusedBorderColor = Color.Transparent,
                    focusedBorderColor = Color.Transparent,
                ),
                readOnly = true,
                value = "",
                onValueChange = { },
                placeholder = {
                    Text(text = "Find Courses")
                },
                trailingIcon = {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.search_24px),
                        contentDescription = "Search"
                    )
                }
            )
        }

        item {
            TitleSection(
                title = "Top Authors",
                actionLabel = "See More",
                modifier = Modifier
                    .padding(start = 16.dp, end = 16.dp)

            )
            TopAuthorsContent(
                authorList = authors.take(6)
            ) {

            }
        }

        item {
            TitleSection(
                title = "Categories",
                actionLabel = "See More",
                modifier = Modifier
                    .padding(start = 16.dp, end = 16.dp)

            )

            CategoryList(
                categories = categories,
                selectedCategory = selectedCategory
            ) {
                selectedCategory = it
            }
        }

        itemsIndexed(courses) { index, course ->

            CourseListItem(
                course = course,
                modifier = Modifier.padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = 8.dp,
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
private fun ExploreContentPreview() {
    SemestaEduAppTheme {
        Surface(color = MaterialTheme.colorScheme.surfaceContainer) {
            ExploreContent(navHostController = rememberNavController())
        }
    }
}