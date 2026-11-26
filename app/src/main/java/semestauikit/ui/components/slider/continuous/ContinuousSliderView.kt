package com.semestalabs.semestauikit.ui.components.slider.continuous

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Slider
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
fun ContinuousSliderView() {

    var sliderPosition by remember { mutableFloatStateOf(0f) }

    Slider(
        value = sliderPosition,
        onValueChange = { sliderPosition = it },
        valueRange = 0f..50f,
        modifier = Modifier.fillMaxWidth()
    )

}



@Preview
@Composable
private fun ContinuousSliderPreview() {
    SemestaUIKitTheme {
        Surface {
            ContinuousSliderView()
        }
    }
}