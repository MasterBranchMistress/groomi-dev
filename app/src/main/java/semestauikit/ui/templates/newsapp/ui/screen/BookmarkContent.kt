package com.semestalabs.semestauikit.ui.templates.newsapp.ui.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.newsapp.data.newsList
import com.semestalabs.semestauikit.ui.templates.newsapp.navigation.NewsDetailScreenNav
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.NewsListItem
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme

@Composable
fun BookmarkContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {

    val bookmarkNews by remember { mutableStateOf(newsList.takeLast(7)) }

    LazyColumn(
        state = rememberLazyListState(),
        modifier = modifier
    ) {

        itemsIndexed(bookmarkNews) { index, item ->
            NewsListItem(
                news = item,
                onNewsClicked = { id ->
                    navHostController.navigate(
                        NewsDetailScreenNav(newsId = id)
                    )
                })


            if (index != newsList.lastIndex) {
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.padding(start = 112.dp)
                )

            }
        }

    }
}


@PreviewLightDark
@Composable
private fun BookmarkContentPreview() {
    SemestaNewsAppTheme {
        HomeContent(navHostController = rememberNavController())
    }

}