package com.semestalabs.semestauikit.ui.components.checkbox.checkboxwithtext

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun CheckboxWithTextView() {

    var isChecked by remember { mutableStateOf(false) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .clickable {
                isChecked = !isChecked
        }
    ) {

        Checkbox(
            checked = isChecked,
            onCheckedChange = { checked ->
                isChecked = checked
            },
        )

        Text(text = "Microphone Access")

    }
}



@Preview
@Composable
private fun CheckboxWithTextPreview() {
    SemestaUIKitTheme {
        Surface {
            CheckboxWithTextView()
        }
    }
}