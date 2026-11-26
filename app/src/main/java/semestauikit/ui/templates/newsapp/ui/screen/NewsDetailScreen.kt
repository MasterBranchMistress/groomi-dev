package com.semestalabs.semestauikit.ui.templates.newsapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.newsapp.data.newsList
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.AuthorSection
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.DetailAppBar
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.DetailBottomAppBar
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import com.semestalabs.semestauikit.utils.formatDateFromString

@Composable
fun NewsDetailScreen(
    navHostController: NavHostController,
    newsId: Int
) {

    val news by remember { mutableStateOf(newsList.find { it.id == newsId } ?: newsList[0]) }

    Scaffold(
        topBar = {
            DetailAppBar {
                navHostController.popBackStack()
            }
        },
        bottomBar = { DetailBottomAppBar() },
        containerColor = MaterialTheme.colorScheme.surface
    ) { innerPadding ->

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            AuthorSection(news = news)

            Image(
                painter = painterResource(news.image),
                contentDescription = "Headline",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(shape = RoundedCornerShape(16.dp))
            )


            Column(
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {

                Text(
                    text = news.title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = "${news.category}  •  ${
                        formatDateFromString(
                            dateString = news.publishedAt,
                            inputPattern = "yyyy-MM-dd"
                        )
                    }  •  2.4K Readers",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Light,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )


            }


            Text(
                text = news.description,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

        }

    }
}




@PreviewLightDark
@Composable
private fun NewsDetailScreenPreview() {
    SemestaNewsAppTheme {
        NewsDetailScreen(rememberNavController(), newsList[0].id)
    }
}