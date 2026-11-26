package com.semestalabs.semestauikit.ui.components.button.filledtonal

import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun FilledTonalButtonView() {

    FilledTonalButton(
        onClick = {  }
    ) {
        Text(
            text = "Visit site",
            style = MaterialTheme.typography.labelLarge
        )
    }
}



@Preview
@Composable
private fun FilledTonalButtonPreview() {
    SemestaUIKitTheme {
        Surface {
            FilledTonalButtonView()
        }
    }
}