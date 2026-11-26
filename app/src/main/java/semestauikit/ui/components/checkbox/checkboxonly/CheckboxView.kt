package com.semestalabs.semestauikit.ui.components.checkbox.checkboxonly

import androidx.compose.material3.Checkbox
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun CheckboxView() {

    var isChecked by remember { mutableStateOf(false) }

    Checkbox(
        checked = isChecked,
        onCheckedChange = { checked ->
            isChecked = checked
        }
    )
}


@Preview
@Composable
private fun CheckboxPreview() {
    SemestaUIKitTheme {
        Surface {
            CheckboxView()
        }
    }
}