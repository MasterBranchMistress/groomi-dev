package com.semestalabs.semestauikit.ui.templates.newsapp.ui.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.EmojiSupportMatch
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.semestalabs.semestauikit.ui.templates.newsapp.data.NewsCategory
import com.semestalabs.semestauikit.ui.templates.newsapp.data.categories
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme

@Composable
fun NewsCategoryItem(
    modifier: Modifier  = Modifier,
    category: NewsCategory,
    onCategoryClicked: (NewsCategory) -> Unit = {}
) {

    OutlinedCard(
        onClick = {
            onCategoryClicked(category)
        },
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.surfaceContainerHigh
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Text(
            text = "${category.emoji} ${category.name}",
            style = TextStyle(
                platformStyle = PlatformTextStyle(
                    emojiSupportMatch = EmojiSupportMatch.None
                )
            ),
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = modifier
                .wrapContentHeight()
                .padding(horizontal = 20.dp, vertical = 12.dp)
        )
    }
}



@PreviewLightDark
@Composable
private fun CategoryItemPreview() {
    SemestaNewsAppTheme {
        NewsCategoryItem(category = categories[0])
    }
}