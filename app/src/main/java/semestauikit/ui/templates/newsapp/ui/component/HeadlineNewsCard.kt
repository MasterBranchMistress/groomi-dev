package com.semestalabs.semestauikit.ui.templates.newsapp.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.newsapp.data.News
import com.semestalabs.semestauikit.ui.templates.newsapp.data.newsList
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import com.semestalabs.semestauikit.utils.formatDateFromString

@Composable
fun HeadlineNewsCard(
    modifier: Modifier = Modifier,
    news: News,
    onHeadlineNewsClicked: (Int) -> Unit = {}
) {

    Card(
        shape = RoundedCornerShape(24.dp),
        onClick = {
            onHeadlineNewsClicked(news.id)
        },
        modifier = modifier
    ) {
        Box {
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
                modifier = Modifier
                    .background(brush = Brush.verticalGradient(
                        listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f))))
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {

                Text(
                    text = news.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Normal,
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(bottom = 4.dp)
                )

                Text(
                    text = "${news.category}  •  ${
                        formatDateFromString(
                            dateString = news.publishedAt,
                            inputPattern = "yyyy-MM-dd"
                        )
                    }",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Light,
                    color = Color.White
                )
            }
        }
    }
}


@PreviewLightDark
@Composable
private fun HeadlineNewsCardPreview() {
    SemestaNewsAppTheme {
        HeadlineNewsCard(
            news = newsList[1]
        )
    }

}