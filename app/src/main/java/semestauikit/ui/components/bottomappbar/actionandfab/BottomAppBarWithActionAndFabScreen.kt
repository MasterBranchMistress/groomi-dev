package com.semestalabs.semestauikit.ui.components.bottomappbar.actionandfab

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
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
fun BottomAppBarWithActionAndFabScreen() {

    SemestaUIKitTheme {
        Scaffold(
            topBar = { SmallAppBarView("Actions & Fab") },
            bottomBar = { BottomAppBarWithFabView() },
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
fun BottomAppBarWithFabView() {

    BottomAppBar(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {  },
                elevation = FloatingActionButtonDefaults.elevation(0.dp)
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.add_24px),
                    contentDescription = "Add"
                )
            }
        },
        actions = {

            IconButton(onClick = { }) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.delete_24px),
                    contentDescription = "Delete",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = { }) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.archive_24px),
                    contentDescription = "Archive",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = { }) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.person_add_24px),
                    contentDescription = "Date",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

        }
    )
}


@Preview
@Composable
private fun BottomAppBarWithFabPreview() {
    SemestaUIKitTheme {
        BottomAppBarWithFabView()
    }
}