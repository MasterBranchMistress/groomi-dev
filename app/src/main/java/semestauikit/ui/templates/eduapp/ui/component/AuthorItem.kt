package com.semestalabs.semestauikit.ui.templates.eduapp.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.eduapp.data.Author
import com.semestalabs.semestauikit.ui.templates.eduapp.data.authors
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme


@Composable
fun AuthorItem(
    modifier: Modifier = Modifier,
    author: Author,
    onAuthorClicked: (Int) -> Unit,
) {
    Card(
        onClick = {
            onAuthorClicked(author.id)
        },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        modifier = modifier
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = CenterHorizontally,
            modifier = Modifier.padding(12.dp)
        ) {
            Image(
                painter = painterResource(author.image),
                contentDescription = "Author",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .size(64.dp)
                    .clip(CircleShape)
            )
            Text(
                text = author.name,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Normal,
            )
            Text(
                text = author.role,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Light,
            )
        }
    }
}



@PreviewLightDark
@Composable
private fun AuthorItemPreview() {
    SemestaEduAppTheme {
        Surface {
            AuthorItem(
                author = authors[0]
            ) {

            }
        }
    }
}