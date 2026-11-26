package com.semestalabs.semestauikit.ui.components.progress.circular

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun CircularIndeterminateIndicatorView() {

    CircularProgressIndicator()

}


@Preview
@Composable
private fun CircularIndeterminateIndicatorPreview() {
    SemestaUIKitTheme {
        Surface {
            CircularIndeterminateIndicatorView()
        }
    }
}