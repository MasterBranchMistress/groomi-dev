package com.semestalabs.semestauikit.ui.components.bottomsheet.basic

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.components.list.oneline.OneLineIconItem
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun BasicBottomSheetView() {

    var isBottomSheetOpen by remember { mutableStateOf(false) }

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        if (isBottomSheetOpen) {
            BasicBottomSheet {
                isBottomSheetOpen = false
            }
        }

        OutlinedButton(
            onClick = {
                isBottomSheetOpen = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Actions Bottom Sheet")
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BasicBottomSheet(onDismissRequest: () -> Unit) {

    val menuList = listOf(
        OneLineIconItem(
            title = "Share", icon = R.drawable.share_24px,
        ),
        OneLineIconItem(
            title = "Get Link", icon = R.drawable.link_24px,
        ),
        OneLineIconItem(
            title = "Delete", icon = R.drawable.delete_24px,
        ),

    )

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    ModalBottomSheet(
        onDismissRequest = { onDismissRequest() },
        sheetState = sheetState
    ) {

        LazyColumn {
            items(menuList) { item ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .heightIn(min = 56.dp)
                        .clickable { }
                        .padding(horizontal = 16.dp, vertical = 8.dp)

                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(item.icon),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )

                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 16.dp)
                    )

                }

            }
        }
    }
}


@Preview
@Composable
private fun BasicBottomSheetPreview() {
    SemestaUIKitTheme {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                BasicBottomSheetView()
            }
        }
    }
}