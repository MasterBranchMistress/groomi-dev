package com.semestalabs.semestauikit.ui.components.dialog.multipleselection

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
fun DialogWithMultipleSelectionView() {

    var isDialogOpen by remember { mutableStateOf(false) }

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        if (isDialogOpen) {
            DialogWithMultipleSelection {
                isDialogOpen = false
            }
        }

        OutlinedButton(
            onClick = {
                isDialogOpen = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Multiple Selection")
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DialogWithMultipleSelection(
    onDialogActionClick: () -> Unit
) {

    val listOptions = listOf(
        "Pickles", "Tomato", "Lettuce", "Cheese"
    )

    var selectedOptions by remember { mutableStateOf<List<String>>(emptyList()) }


    BasicAlertDialog(
        onDismissRequest = { onDialogActionClick() }
    ) {
        Surface(
            modifier = Modifier
                .wrapContentWidth()
                .wrapContentHeight(),
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = AlertDialogDefaults.TonalElevation
        ) {
            Column {

                Text(
                    text = "Additions",
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 24.dp, top = 24.dp, end = 24.dp, bottom = 16.dp)
                )

                HorizontalDivider()

                Column(
                    modifier = Modifier
                        .padding(top = 8.dp, bottom = 8.dp)
                ) {
                    listOptions.forEach { text ->

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(24.dp)
                                .clickable {
                                    val selected = updateCheckedOption(selectedOptions, text)
                                    selectedOptions = selected
                                }
                                .padding(start = 16.dp, end = 16.dp)
                        ) {

                            Checkbox(
                                checked = selectedOptions.contains(text),
                                onCheckedChange = {
                                    val selected = updateCheckedOption(selectedOptions, text)
                                    selectedOptions = selected
                                },
                            )

                            Text(text = text)

                        }
                    }
                }

                HorizontalDivider()

                Row(
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(start = 24.dp, top = 16.dp, end = 24.dp, bottom = 24.dp)

                ) {
                    TextButton(
                        onClick = { onDialogActionClick() }
                    ) {
                        Text(
                            text = "Dismiss",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }

                    TextButton(
                        onClick = { onDialogActionClick() }
                    ) {
                        Text(
                            text = "Accept",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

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
private fun DialogWithMultipleSelectionPreview() {
    SemestaUIKitTheme {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                DialogWithMultipleSelectionView()
            }
        }
    }
}