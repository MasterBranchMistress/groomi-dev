package com.semestalabs.semestauikit.ui.components.button.text

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun TextButtonView() {

    TextButton(
        onClick = { }
    ) {
        Text(
            text = "Maybe",
            style = MaterialTheme.typography.labelLarge
        )
    }
}


@Preview
@Composable
private fun TextButtonPreview() {
    SemestaUIKitTheme {
        Surface {
            TextButtonView()
        }
    }
}