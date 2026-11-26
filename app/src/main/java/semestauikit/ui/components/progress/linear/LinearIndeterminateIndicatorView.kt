package com.semestalabs.semestauikit.ui.components.progress.linear

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun LinearIndeterminateIndicatorView() {

    LinearProgressIndicator(
        modifier = Modifier.fillMaxWidth()
    )

}



@Preview
@Composable
private fun LinearIndeterminateIndicatorPreview() {
    SemestaUIKitTheme {
        Surface {
            LinearIndeterminateIndicatorView()
        }
    }
}