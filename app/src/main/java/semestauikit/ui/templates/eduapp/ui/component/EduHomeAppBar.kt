package com.semestalabs.semestauikit.ui.templates.eduapp.ui.component

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EduHomeAppBar(
    modifier: Modifier = Modifier,
    title: String = "Academy",
    actions: @Composable RowScope.() -> Unit = {},) {
    TopAppBar(
        title = {
            Text(
                text = title,
            )
        },
        navigationIcon = {
            if (title == "Academy") {
                IconButton(
                    onClick = { }
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.school_24px),
                        contentDescription = "App Logo"
                    )
                }
            }
        },
        actions = actions,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = contentColorFor(MaterialTheme.colorScheme.primary),
            navigationIconContentColor = contentColorFor(MaterialTheme.colorScheme.primary),
            actionIconContentColor = contentColorFor(MaterialTheme.colorScheme.primary)
        ),
        scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(),
        modifier = modifier
    )
}



@PreviewLightDark
@Composable
private fun EduHomeAppBarPreview() {
    SemestaEduAppTheme {
        EduHomeAppBar()
    }
}
