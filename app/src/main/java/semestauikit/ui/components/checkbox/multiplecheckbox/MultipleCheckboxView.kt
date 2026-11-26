package com.semestalabs.semestauikit.ui.components.checkbox.multiplecheckbox

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
fun MultipleCheckboxView() {

    val options: List<String> = listOf(
        "Rock", "Pop", "Jazz"
    )

    var checkedOptions by remember { mutableStateOf<List<String>>(emptyList()) }


    Column {
        options.forEach { text ->

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .clickable {
                        val selected = updateCheckedOption(checkedOptions, text)
                        checkedOptions = selected
                    }
            ) {

                Checkbox(
                    checked = checkedOptions.contains(text),
                    onCheckedChange = {
                        val selected = updateCheckedOption(checkedOptions, text)
                        checkedOptions = selected
                    },
                )

                Text(text = text)

            }
        }
    }
}

private fun updateCheckedOption(
    checkedOptions: List<String>,
    text: String
) : List<String> {
    return if (checkedOptions.contains(text)) {
        checkedOptions.minus(text)
    } else {
        checkedOptions.plus(text)
    }
}



@Preview
@Composable
private fun MultipleCheckboxPreview() {
    SemestaUIKitTheme {
        Surface {
            MultipleCheckboxView()
        }
    }
}