package com.semestalabs.semestauikit.ui.components.chip

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.chip.assist.AssistChipView
import com.semestalabs.semestauikit.ui.components.chip.filter.FilterChipView
import com.semestalabs.semestauikit.ui.components.chip.input.InputChipView
import com.semestalabs.semestauikit.ui.components.chip.suggestion.SuggestionChipView


@Composable
fun ChipsContent() {


    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        // Assist Chip
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Assist Chip")
            AssistChipView()
        }

        // Filter Chip
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Filter Chip")
            FilterChipView()
        }

        // Input Chip
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Input Chip")
            InputChipView()
        }

        // Suggestion Chip
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Suggestion Chip")
            SuggestionChipView()
        }


    }
}