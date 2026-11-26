package com.semestalabs.semestauikit.ui.components.chip.suggestion

import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun SuggestionChipView() {

    SuggestionChip(
        label = {
            Text(text = "What song is this?")
        },
        onClick = {},
    )
}

@Preview
@Composable
private fun SuggestionChipPreview() {
    SemestaUIKitTheme {
        Surface {
            SuggestionChipView()
        }
    }
}