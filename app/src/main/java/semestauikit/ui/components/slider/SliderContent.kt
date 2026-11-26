package com.semestalabs.semestauikit.ui.components.slider

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.slider.continuous.ContinuousSliderView
import com.semestalabs.semestauikit.ui.components.slider.discrete.DiscreteSliderView
import com.semestalabs.semestauikit.ui.components.slider.range.RangeSliderView


@Composable
fun SliderContent() {


    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        // Continuous Slider
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Continuous Slider")
            ContinuousSliderView()
        }

        // Discrete Slider
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Discrete Slider")
            DiscreteSliderView()
        }

        // Range Slider
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Range Slider")
            RangeSliderView()
        }

    }
}
