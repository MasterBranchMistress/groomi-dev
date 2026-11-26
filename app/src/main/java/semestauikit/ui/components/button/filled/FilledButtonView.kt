package com.semestalabs.semestauikit.ui.components.button.filled

import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun FilledButtonView() {

    Button(
        onClick = {},
    ) {
        Text(
            text = "Save",
            style = MaterialTheme.typography.labelLarge
        )
    }

}


@Preview
@Composable
private fun FilledButtonPreview() {
    SemestaUIKitTheme {
        Surface {
            FilledButtonView()
        }
    }
}