package com.semestalabs.semestauikit.ui.templates.newsapp.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.newsapp.data.News
import com.semestalabs.semestauikit.ui.templates.newsapp.data.newsList
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import com.semestalabs.semestauikit.utils.convertNumberToReadableFormat


@Composable
fun AuthorSection(
    modifier: Modifier = Modifier,
    news: News,
    totalFollowers: Int = 20500,
    onFollowClicked: () -> Unit = {}
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Image(
            painter = painterResource(news.authorImage),
            contentDescription = "Writer",
            modifier = Modifier
                .clip(CircleShape)
                .size(40.dp)
        )
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = news.authorName,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "${convertNumberToReadableFormat(totalFollowers)} Followers",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Light,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        OutlinedButton(
            onClick = { onFollowClicked() }
        ) {
            Text(text = "Follow")
        }
    }
}


@PreviewLightDark
@Composable
private fun AuthorSectionPreview() {
    SemestaNewsAppTheme {
        AuthorSection(
            news = newsList[0],
            totalFollowers = 20500
        )
    }

}