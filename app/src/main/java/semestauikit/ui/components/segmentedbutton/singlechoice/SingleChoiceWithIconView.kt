package com.semestalabs.semestauikit.ui.components.segmentedbutton.singlechoice

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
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
fun SingleChoiceWithIconView() {

    val options: List<Option> = listOf(
        Option(icon = R.drawable.directions_walk_24px, text = "Walking"),
        Option(icon = R.drawable.train_24px, text = "Transit"),
        Option(icon = R.drawable.directions_car_24px, text = "Driving")
    )

    var selected by remember { mutableStateOf(options[0]) }

    SingleChoiceSegmentedButtonRow(
        modifier = Modifier.fillMaxWidth()
    ) {
        options.forEachIndexed { index, option ->
            SegmentedButton(
                shape = SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = options.size
                ),
                onClick = { selected = option },
                icon = {
                    if (option == selected) {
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
                label = { Text(text = option.text) },
                selected = option == selected
            )
        }
    }
}


@Preview
@Composable
private fun SingleChoiceWithIconPreview() {
    SemestaUIKitTheme {
        Surface {
            SingleChoiceWithIconView()
        }
    }
}