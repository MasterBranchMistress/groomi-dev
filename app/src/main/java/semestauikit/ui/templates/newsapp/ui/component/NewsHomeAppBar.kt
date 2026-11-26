package com.semestalabs.semestauikit.ui.templates.newsapp.ui.component

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsHomeAppBar(
    modifier: Modifier = Modifier,
    title: String = "News App",
    actions: @Composable() (RowScope.() -> Unit) = {} ) {
    TopAppBar(
        title = {
            Text(text = title)
        },
        actions = actions,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = contentColorFor(MaterialTheme.colorScheme.surface),
            navigationIconContentColor = contentColorFor(MaterialTheme.colorScheme.surface),
            actionIconContentColor = contentColorFor(MaterialTheme.colorScheme.surface)
        ),
        scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(),
        modifier = modifier
    )
}



@PreviewLightDark
@Composable
private fun NewsHomeAppBarPreview() {
    SemestaNewsAppTheme {
        NewsHomeAppBar()
    }
}