package com.semestalabs.semestauikit.ui.components.button.elevated

import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun ElevatedButtonView() {

    ElevatedButton(
        onClick = {}
    ) {
        Text(
            text = "View all",
            style = MaterialTheme.typography.labelLarge
        )
    }

}


@Preview
@Composable
private fun ElevatedButtonPreview() {
    SemestaUIKitTheme {
        Surface {
            ElevatedButtonView()
        }
    }
}