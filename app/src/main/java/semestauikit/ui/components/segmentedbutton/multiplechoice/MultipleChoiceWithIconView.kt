package com.semestalabs.semestauikit.ui.components.segmentedbutton.multiplechoice

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MultiChoiceSegmentedButtonRow
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.dev.groomi.R
import semestauikit.data.Option
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun MultipleChoiceWithIconView() {

    val options: List<Option> = listOf(
        Option(text = "Bed", icon = R.drawable.bed_24px),
        Option(text = "Bathtub", icon = R.drawable.bathtub_24px),
        Option(text = "TV", icon = R.drawable.tv_24px)
    )

    var selectedOptions by remember { mutableStateOf<List<Option>>(emptyList()) }

    MultiChoiceSegmentedButtonRow(
        modifier = Modifier.fillMaxWidth()
    ) {
        options.forEachIndexed { index, option ->
            SegmentedButton(
                shape = SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = options.size
                ),
                onCheckedChange = {
                    val selected = if (selectedOptions.contains(option)) {
                        selectedOptions.minus(option)
                    } else {
                        selectedOptions.plus(option)
                    }
                    selectedOptions = selected
                },
                icon = {
                    if (selectedOptions.contains(option)) {
                        SegmentedButtonDefaults.Icon(true)
                    } else {
                        if (option.icon != null) {
                            Icon(
                                imageVector = ImageVector.vectorResource(option.icon),
                                contentDescription = null,
                                modifier = Modifier.size(SegmentedButtonDefaults.IconSize)
                            )
                        }
                    }
                },
                checked = selectedOptions.contains(option),
                label = { Text(text = option.text) }
            )
        }
    }
}


@Preview
@Composable
private fun MultipleChoiceWithIconPreview() {
    SemestaUIKitTheme {
        Surface {
            MultipleChoiceWithIconView()
        }
    }
}
