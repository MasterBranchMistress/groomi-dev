package com.semestalabs.semestauikit.ui.components.fab.fabicon

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun SmallFabView() {

    SmallFloatingActionButton(
        onClick = {  },
        containerColor = MaterialTheme.colorScheme.primaryContainer
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.palette_24px),
            contentDescription = "Color"
        )
    }
}


@Preview
@Composable
private fun SmallFabPreview() {
    SemestaUIKitTheme {
        Surface {
            SmallFabView()
        }
    }
}