package com.semestalabs.semestauikit.ui.components.radiobutton

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.radiobutton.multipleradiobutton.MultipleRadioButtonView
import com.semestalabs.semestauikit.ui.components.radiobutton.radiobuttononly.RadioButtonView
import com.semestalabs.semestauikit.ui.components.radiobutton.radiobuttonwithtext.RadioButtonWithTextView


@Composable
fun RadioButtonContent() {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        // Radio Button Only
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Radio Button Only")
            RadioButtonView()
        }


        // Radio Button with Text
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Radio Button with Text")
            RadioButtonWithTextView()
        }


        // Multiple Radio Button
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Multiple Radio Button")
            MultipleRadioButtonView()
        }


    }
}

