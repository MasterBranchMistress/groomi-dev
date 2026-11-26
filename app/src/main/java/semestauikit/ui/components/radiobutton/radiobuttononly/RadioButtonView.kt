package com.semestalabs.semestauikit.ui.components.radiobutton.radiobuttononly

import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun RadioButtonView() {

    var isChecked by remember { mutableStateOf(false) }

    RadioButton(
        selected = isChecked,
        onClick = {
            isChecked = !isChecked
        }
    )
}


@Preview
@Composable
private fun RadioButtonPreview() {
    SemestaUIKitTheme {
        Surface {
            RadioButtonView()
        }
    }
}