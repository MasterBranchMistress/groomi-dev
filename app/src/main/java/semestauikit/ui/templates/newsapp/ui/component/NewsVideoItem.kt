package com.semestalabs.semestauikit.ui.templates.newsapp.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.newsapp.data.News
import com.semestalabs.semestauikit.ui.templates.newsapp.data.newsList
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import com.semestalabs.semestauikit.utils.formatDateFromString

@Composable
fun NewsVideoItem(
    modifier: Modifier = Modifier,
    news: News,
    onNewsVideoItemClicked: () -> Unit,
) {

    Card(
        shape = RoundedCornerShape(24.dp),
        modifier = modifier
            .height(272.dp)
            .width(176.dp),
        onClick = {
            onNewsVideoItemClicked()
        }
    ) {
        Box(
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(news.image),
                contentDescription = "Headline",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(272.dp)
                    .clip(shape = RoundedCornerShape(18.dp))
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(18.dp))
                    .size(100.dp)
                    .matchParentSize()
                    .height(200.dp)
                    .background(color = Color.Black.copy(alpha = 0.5f))
            )

            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.play_circle_filled_24px),
                contentDescription = "Play",
                modifier = Modifier.size(64.dp),
                tint = Color.White
            )


            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                    .background(brush = Brush.verticalGradient(
                        listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f))))
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(start = 16.dp, top = 8.dp, end = 16.dp, bottom = 16.dp)
            ) {
                Text(
                    text = news.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Normal,
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = "${news.category}  •  ${
                        formatDateFromString(
                            dateString = news.publishedAt,
                            inputPattern = "yyyy-MM-dd"
                        )
                    }",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Light,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = Color.White
                )
            }

        }

    }
}



@PreviewLightDark
@Composable
private fun NewsVideoItemPreview() {
    SemestaNewsAppTheme {
        NewsVideoItem(news = newsList[0]) {

        }
    }
}