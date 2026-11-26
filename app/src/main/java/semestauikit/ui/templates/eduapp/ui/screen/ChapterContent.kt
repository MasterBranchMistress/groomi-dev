package com.semestalabs.semestauikit.ui.templates.eduapp.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.semestalabs.semestauikit.ui.templates.eduapp.data.Chapter
import com.semestalabs.semestauikit.ui.templates.eduapp.data.courses
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.ExpandableTitleSection
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.LessonListItem
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme


@Composable
fun ChapterContent(
    modifier: Modifier = Modifier,
    chapterList: List<Chapter>
) {

    LazyColumn(
        modifier = modifier
    ) {
        itemsIndexed(chapterList) { index, chapter ->

            var isExpanded by remember { mutableStateOf(false) }

            Column{

                ExpandableTitleSection(
                    title = "${index+1}. ${chapter.title}",
                    isExpanded = isExpanded,
                    modifier = Modifier
                        .clickable {
                            isExpanded = !isExpanded
                        }
                )

                AnimatedVisibility(
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.secondaryContainer)
                        .fillMaxWidth(),
                    visible = isExpanded
                ) {
                    Column {
                        for (lesson in chapter.lessons) {
                            LessonListItem(
                                lesson = lesson
                            ) {

                            }
                        }
                    }
                }

            }

        }
    }
}



@PreviewLightDark
@Composable
private fun ChapterContentPreview() {
    SemestaEduAppTheme {
        ChapterContent(chapterList = courses[0].chapters)
    }
}