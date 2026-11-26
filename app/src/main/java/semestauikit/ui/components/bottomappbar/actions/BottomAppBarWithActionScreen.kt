package com.semestalabs.semestauikit.ui.components.bottomappbar.actions

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.components.topappbar.small.SmallAppBarView
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun BottomAppBarWithActionScreen() {

    SemestaUIKitTheme  {
        Scaffold(
            topBar = { SmallAppBarView("Actions") },
            bottomBar = { BottomAppBarView() },
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ) { innerPadding ->

            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth()
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.potted_plant_24px),
                    contentDescription = "Plant",
                    tint = MaterialTheme.colorScheme.outlineVariant,
                    modifier = Modifier.size(160.dp)
                )

            }
        }
    }


}

@Composable
fun BottomAppBarView() {

    BottomAppBar(
        actions = {

            IconButton(onClick = { }) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.search_24px),
                    contentDescription = "Search",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = { }) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.label_24px),
                    contentDescription = "Label",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = { }) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.sort_24px),
                    contentDescription = "Sort",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }


        }
    )
}


@Preview
@Composable
private fun BottomAppBarPreview() {
    SemestaUIKitTheme {
        BottomAppBarView()
    }
}