package com.semestalabs.semestauikit.ui.components.tooltip

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.tooltip.plaintooltip.PlainTooltipView
import com.semestalabs.semestauikit.ui.components.tooltip.richtooltip.RichTooltipView


@Composable
fun TooltipContent() {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        // Plain Tooltip
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Plain Tooltip")
            PlainTooltipView()
        }

        // Rich Tooltip
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Rich Tooltip")
            RichTooltipView()
        }

    }
}

