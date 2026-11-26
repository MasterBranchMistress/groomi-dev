package com.semestalabs.semestauikit.ui.templates.newsapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.newsapp.data.generalMenu
import com.semestalabs.semestauikit.ui.templates.newsapp.data.supportMenu
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.AccountHeader
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.AccountMenuItem
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme


@Composable
fun AccountContent(modifier: Modifier = Modifier) {

    LazyColumn(
        state = rememberLazyListState(),
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.surface)
    ) {
        item {
            AccountHeader()
        }

        item { 
            TitleSection(
                title = "General",
                actionLabel = "",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
        itemsIndexed(generalMenu) { index, menu ->
            AccountMenuItem(menu = menu)

            if (index != generalMenu.lastIndex) {
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }


        item {
            TitleSection(
                title = "Supports",
                actionLabel = "",
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp)
            )
        }
        itemsIndexed(supportMenu) { index, menu ->
            AccountMenuItem(menu = menu)

            if (index != generalMenu.lastIndex) {
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}



@PreviewLightDark
@Composable
private fun AccountContentPreview() {
    SemestaNewsAppTheme {
        AccountContent()
    }
}