package com.semestalabs.semestauikit.ui.templates.eduapp.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.eduapp.data.comments
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.CommentItem
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme

@Composable
fun DiscussionContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {
    LazyColumn(modifier = modifier) {
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                ) {
                    Text(
                        text = "Questions & Answers",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "56 topics discussion",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Normal,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }

                OutlinedButton(
                    onClick = { }
                ) {
                    Text(text = "Ask a Question")
                }
            }
        }

        items(comments) { comment ->

            CommentItem(
                comment = comment,
                modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp))
        }
    }
}


@PreviewLightDark
@Composable
private fun DiscussionContentPreview() {
    SemestaEduAppTheme {
        Surface() {
            DiscussionContent(
                navHostController = rememberNavController(),
            )
        }
    }

}
