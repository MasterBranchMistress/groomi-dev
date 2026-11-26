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
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.HeadlineNewsCard
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.NewsCategoryFilterContent
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.NewsListItem
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.TrendingNewsContent
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme

@Composable
fun HomeContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {

    val headlineNews = newsList[1]

    val categoryList = listOf("All").plus(categories.map { it.name })

    var selectedCategory by remember { mutableStateOf("All") }

    val latestNews by remember { mutableStateOf(newsList.takeLast(5)) }
    val trendingNews by remember { mutableStateOf(newsList.take(5)) }

    LazyColumn(
        modifier = modifier.background(color = MaterialTheme.colorScheme.surface),
        state = rememberLazyListState()) {

        item {
            HeadlineNewsCard(
                news = headlineNews,
                modifier = Modifier.padding(16.dp),
            ) { id ->
                navHostController.navigate(NewsDetailScreenNav(newsId = id))
            }
        }

        item {
            TitleSection(
                title = "Trending News",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            TrendingNewsContent(
                modifier = Modifier.padding(bottom = 16.dp),
                trendingNews = trendingNews,
                onTrendingNewsClicked = { id ->
                    navHostController.navigate(
                        NewsDetailScreenNav(newsId = id)
                    )
                })
        }

        item {
            NewsCategoryFilterContent(
                categoryList = categoryList,
                selectedCategory = selectedCategory
            ) { selected ->
                selectedCategory = selected
            }
        }

        itemsIndexed(latestNews) { index, item ->
            NewsListItem(
                news = item,
                onNewsClicked = { id ->
                    navHostController.navigate(
                        NewsDetailScreenNav(newsId = id)
                    )
                })

            if (index != latestNews.lastIndex) {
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
private fun HomeContentPreview() {
    SemestaNewsAppTheme {
        HomeContent(navHostController = rememberNavController())
    }
    
}