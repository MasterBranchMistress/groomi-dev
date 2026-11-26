package com.semestalabs.semestauikit.ui.templates.eduapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.eduapp.data.Author
import com.semestalabs.semestauikit.ui.templates.eduapp.data.authors


@Composable
fun TopAuthorsContent(
    modifier: Modifier = Modifier,
    authorList: List<Author> = authors,
    onAuthorClicked: (Int) -> Unit
) {

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = modifier
    ) {
        items(authorList) { author ->
            AuthorItem(author = author) {
                onAuthorClicked(author.id)
            }
        }
    }
}
