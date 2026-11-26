package com.semestalabs.semestauikit.ui.components.radiobutton.multipleradiobutton

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.RadioButton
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
fun MultipleRadioButtonView() {

    val options = listOf(
        "Relevance", "Lowest price", "Highest rating"
    )

    var selectedOption by remember { mutableStateOf(options[0]) }

    Column {
        options.forEach { text ->

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(24.dp)
                    .clickable {
                    selectedOption = text
                }
            ) {

                RadioButton(
                    selected = selectedOption == text,
                    onClick = { selectedOption = text }
                )

                Text(text = text)

            }
        }
    }
}


@Preview
@Composable
private fun MultipleRadioButtonPreview() {
    SemestaUIKitTheme {
        Surface {
            MultipleRadioButtonView()
        }
    }
}