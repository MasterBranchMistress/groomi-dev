package com.semestalabs.semestauikit.ui.components.switch.switchonly

import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun SwitchView() {

    var isChecked by remember { mutableStateOf(false) }

    Switch(
        checked = isChecked,
        onCheckedChange = {
            isChecked = it
        }
    )
}



@Preview
@Composable
private fun SwitchPreview() {
    SemestaUIKitTheme {
        Surface {
            SwitchView()
        }
    }
}