package com.semestalabs.semestauikit.ui.components.button.outlined

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun OutlinedButtonView() {

    OutlinedButton(
        onClick = { }
    ) {
        Text(
            text = "Back to home",
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Preview
@Composable
private fun OutlinedButtonPreview() {
    SemestaUIKitTheme {
        Surface {
            OutlinedButtonView()
        }
    }
}