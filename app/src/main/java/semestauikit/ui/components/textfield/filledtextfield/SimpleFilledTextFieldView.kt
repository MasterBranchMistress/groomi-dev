package com.semestalabs.semestauikit.ui.components.textfield.filledtextfield

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun SimpleFilledTextFieldView() {

    var input by remember { mutableStateOf("") }

    TextField(
        modifier = Modifier.fillMaxWidth(),
        value = input,
        onValueChange = {
            input = it
        },
        label = {
            Text(text = "Username")
        },
        supportingText = {
            Text(text = "Minimum length is 6 characters")
        }

    )
}



@Preview
@Composable
private fun SimpleFilledTextFieldPreview() {
    SemestaUIKitTheme {
        Surface {
            SimpleFilledTextFieldView()
        }
    }
}