package com.semestalabs.semestauikit.ui.components.button.icon

import androidx.compose.foundation.layout.size
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun FilledTonalIconButtonView() {


    FilledTonalIconButton(
        onClick = {  }
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.call_24px),
            contentDescription = "Call",
            modifier = Modifier.size(20.dp)
        )
    }

}


@Preview
@Composable
private fun FilledTonalIconButtonPreview() {
    SemestaUIKitTheme {
        Surface {
            FilledTonalIconButtonView()
        }
    }
}