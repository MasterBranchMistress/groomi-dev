package com.semestalabs.semestauikit.ui.components.textfield.outlinedtextfield

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun OutlinedTextFieldWithSuffixView() {

    var input by remember { mutableStateOf("100") }

    OutlinedTextField(
        modifier = Modifier.fillMaxWidth(),
        value = input,
        onValueChange = {
            input = it
        },
        label = {
            Text(text = "Body Weight")
        },
        suffix = {
            Text(text = "Kg")
        },

    )
}


@Preview
@Composable
private fun OutlinedTextFieldWithSuffixPreview() {
    SemestaUIKitTheme {
        Surface {
            OutlinedTextFieldWithSuffixView()
        }
    }
}