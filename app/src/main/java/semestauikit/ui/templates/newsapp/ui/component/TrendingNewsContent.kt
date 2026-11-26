package com.semestalabs.semestauikit.ui.templates.newsapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.newsapp.data.News
import com.semestalabs.semestauikit.ui.templates.newsapp.data.newsList


@Composable
fun TrendingNewsContent(
    modifier: Modifier = Modifier,
    trendingNews: List<News> = newsList,
    onTrendingNewsClicked: (Int) -> Unit
) {

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = modifier
    ) {

        itemsIndexed(trendingNews) { index, news ->
            NewsGridItem(
                trendingNumber = index + 1,
                news = news,
                onNewsItemClicked = {
                    onTrendingNewsClicked(news.id)
                }
            )
        }
    }

}