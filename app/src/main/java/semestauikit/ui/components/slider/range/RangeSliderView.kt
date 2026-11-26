package com.semestalabs.semestauikit.ui.components.slider.range

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun RangeSliderView() {

    var rangeStart by remember { mutableFloatStateOf(0f) }
    var rangeEnd by remember { mutableFloatStateOf(50f) }

    var myRange = rangeStart..rangeEnd

    RangeSlider(
        value = myRange,
        onValueChange = {
            rangeStart = it.start
            rangeEnd = it.endInclusive
            myRange = rangeStart..rangeEnd
        },
        steps = 5,
        valueRange = 0f..50f,
        modifier = Modifier.fillMaxWidth()
    )

}


@Preview
@Composable
private fun RangeSliderPreview() {
    SemestaUIKitTheme {
        Surface {
            RangeSliderView()
        }
    }
}