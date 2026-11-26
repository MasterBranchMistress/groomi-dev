package com.semestalabs.semestauikit.ui.components.fab.fabicon

import androidx.compose.material3.Icon
import androidx.compose.material3.LargeFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun LargeFabView() {

    LargeFloatingActionButton(
        onClick = {  },
        containerColor = MaterialTheme.colorScheme.primaryContainer
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.edit_24px),
            contentDescription = "Edit"
        )
    }
}


@Preview
@Composable
private fun LargeFabPreview() {
    SemestaUIKitTheme {
        Surface {
            LargeFabView()
        }
    }
}