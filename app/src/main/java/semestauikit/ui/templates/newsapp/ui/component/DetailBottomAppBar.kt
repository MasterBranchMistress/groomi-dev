package com.semestalabs.semestauikit.ui.templates.newsapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme
import com.semestalabs.semestauikit.utils.convertNumberToReadableFormat


@Composable
fun DetailBottomAppBar(
    modifier: Modifier = Modifier,
    totalComment: Int = 1500,
    totalShare: Int = 2300,
    totalBookmark: Int = 1700
) {

    BottomAppBar(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        actions = {

            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    space = 8.dp,
                    alignment = Alignment.CenterHorizontally),
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                FilledTonalButton(
                    shape = RoundedCornerShape(8.dp),
                    onClick = { }
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.chat_bubble_24px),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )

                        Text(
                            text = convertNumberToReadableFormat(totalComment),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                FilledTonalButton(
                    shape = RoundedCornerShape(8.dp),
                    onClick = { }
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.favorite_24px),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )

                        Text(
                            text = convertNumberToReadableFormat(totalShare),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                FilledTonalButton(
                    shape = RoundedCornerShape(8.dp),
                    onClick = { }
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.bookmark_24px),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )

                        Text(
                            text = convertNumberToReadableFormat(totalBookmark),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }



        }
    )
}




@PreviewLightDark
@Composable
private fun DetailBottomAppBarPreview() {
    SemestaNewsAppTheme {
        DetailBottomAppBar()
    }

}
