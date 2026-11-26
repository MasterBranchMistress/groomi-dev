package com.semestalabs.semestauikit.ui.components.button

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.button.elevated.ElevatedButtonView
import com.semestalabs.semestauikit.ui.components.button.elevated.ElevatedButtonWithIconView
import com.semestalabs.semestauikit.ui.components.button.filled.FilledButtonView
import com.semestalabs.semestauikit.ui.components.button.filled.FilledButtonWithIconView
import com.semestalabs.semestauikit.ui.components.button.filledtonal.FilledTonalButtonView
import com.semestalabs.semestauikit.ui.components.button.filledtonal.FilledTonalButtonWithIconView
import com.semestalabs.semestauikit.ui.components.button.icon.FilledIconButtonView
import com.semestalabs.semestauikit.ui.components.button.icon.FilledTonalIconButtonView
import com.semestalabs.semestauikit.ui.components.button.icon.OutlinedIconButtonView
import com.semestalabs.semestauikit.ui.components.button.icon.StandardIconButtonView
import com.semestalabs.semestauikit.ui.components.button.outlined.OutlinedButtonView
import com.semestalabs.semestauikit.ui.components.button.outlined.OutlinedButtonWithIconView
import com.semestalabs.semestauikit.ui.components.button.text.TextButtonView
import com.semestalabs.semestauikit.ui.components.button.text.TextButtonWithIconView


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ButtonsContent() {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        // Elevated Button
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Elevated Button")
            FlowRow(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ElevatedButtonView()
                ElevatedButtonWithIconView()
            }
        }

        // Filled Button
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Filled Button")
            FlowRow(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                FilledButtonView()
                FilledButtonWithIconView()
            }
        }

        // Filled Tonal Button
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Filled Tonal Button")
            FlowRow(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                FilledTonalButtonView()
                FilledTonalButtonWithIconView()
            }
        }

        // Outline Button
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Outline Button")
            FlowRow(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedButtonView()
                OutlinedButtonWithIconView()
            }
        }

        // Text Button
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Text Button")
            FlowRow(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                TextButtonView()
                TextButtonWithIconView()
            }
        }

        // Icon Button
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Icon Button")
            FlowRow(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StandardIconButtonView()
                FilledIconButtonView()
                FilledTonalIconButtonView()
                OutlinedIconButtonView()
            }
        }

    }
}

