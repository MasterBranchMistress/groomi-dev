package com.semestalabs.semestauikit.ui.templates.newsapp.ui.screen

import androidx.compose.foundation.background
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.newsapp.data.categories
import com.semestalabs.semestauikit.ui.templates.newsapp.data.newsList
import com.semestalabs.semestauikit.ui.templates.newsapp.navigation.NewsDetailScreenNav
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.NewsCategoryContent
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.NewsListItem
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.NewsVideosContent
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.SearchBox
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme

@Composable
fun DiscoverContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {

    var searchValue by remember { mutableStateOf("") }
    val videoNews by remember { mutableStateOf(newsList.take(5)) }
    val newsForYou by remember { mutableStateOf(newsList.takeLast(5)) }

    LazyColumn(
        state = rememberLazyListState(),
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.surface)
    ) {

        item {
            SearchBox(
                value = searchValue,
                modifier = Modifier.padding(16.dp)
            ) {
                searchValue = it
            }
        }

        item {
            NewsVideosContent(
                news = videoNews,
                modifier = Modifier.padding(bottom = 16.dp)
            ) {

            }
        }


        item {

            TitleSection(
                title = "Categories",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            NewsCategoryContent(
                modifier = Modifier.padding(bottom = 16.dp),
                categoryList = categories
            ) {

            }
        }

        item {
            TitleSection(
                title = "News For You",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        itemsIndexed(newsForYou) { index, item ->
            NewsListItem(
                news = item,
                onNewsClicked = { id ->
                    navHostController.navigate(
                        NewsDetailScreenNav(newsId = id)
                    )
                })

            if (index != newsForYou.lastIndex) {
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
private fun ExploreContentPreview() {
    SemestaNewsAppTheme {
        DiscoverContent(navHostController = rememberNavController())
    }
}