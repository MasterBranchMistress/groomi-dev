package com.semestalabs.semestauikit.ui.components.checkbox.treecheckbox

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun TreeCheckboxView() {

    val parentOption = "Additions"

    val childOptions: List<String> = listOf(
        "Pickles", "Tomato", "Lettuce", "Cheese"
    )

    var selectedOptions by remember { mutableStateOf<List<String>>(emptyList()) }


    val parentState = when {
        selectedOptions.containsAll(childOptions) -> ToggleableState.On
        selectedOptions.isEmpty() -> ToggleableState.Off
        else -> ToggleableState.Indeterminate
    }

    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 56.dp)
                .clickable {
                    val selected = updateCheckedOptionsViaParent(parentState, childOptions)
                    selectedOptions = selected
                }
        ) {

            TriStateCheckbox(
                state = parentState,
                onClick = {
                    val selected = updateCheckedOptionsViaParent(parentState, childOptions)
                    selectedOptions = selected
                }
            )

            Text(text = parentOption)

        }

        childOptions.forEachIndexed{ _, child ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 24.dp)
                        .heightIn(min = 56.dp)
                        .clickable {
                            val selected = updateCheckedOptionsViaChild(selectedOptions, child)
                            selectedOptions = selected
                        }
            ) {
                Checkbox(
                    checked = selectedOptions.contains(child),
                    onCheckedChange = { _ ->

                        val selected = updateCheckedOptionsViaChild(selectedOptions, child)
                        selectedOptions = selected

                    }
                )

                Text(text = child)
            }
        }


    }
}

private fun updateCheckedOptionsViaParent(
    parentState: ToggleableState,
    childOptions: List<String>
) : List<String> {
    return if (parentState != ToggleableState.On) {
        childOptions
    } else {
        emptyList()
    }
}

private fun updateCheckedOptionsViaChild(
    checkedOptions: List<String>,
    childOption: String
) : List<String> {
    return if (checkedOptions.contains(childOption)) {
        checkedOptions.minus(childOption)
    } else {
        checkedOptions.plus(childOption)
    }
}


@Preview
@Composable
private fun TreeCheckboxPreview() {
    SemestaUIKitTheme {
        Surface {
            TreeCheckboxView()
        }
    }
}