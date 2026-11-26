package com.semestalabs.semestauikit.ui.components.segmentedbutton

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.segmentedbutton.multiplechoice.BasicMultipleChoiceView
import com.semestalabs.semestauikit.ui.components.segmentedbutton.multiplechoice.MultipleChoiceWithIconView
import com.semestalabs.semestauikit.ui.components.segmentedbutton.singlechoice.BasicSingleChoiceView
import com.semestalabs.semestauikit.ui.components.segmentedbutton.singlechoice.SingleChoiceWithIconView


@Composable
fun SegmentedButtonContent() {


    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        // Single Choice Segmented Button
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TitleView("Single Choice Segmented Button")
            
            BasicSingleChoiceView()

            SingleChoiceWithIconView()

        }

        // Multiple Choice Segmented Button
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Multiple Choice Segmented Button")

            BasicMultipleChoiceView()

            MultipleChoiceWithIconView()
        }


    }
}

