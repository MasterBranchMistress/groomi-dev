package com.semestalabs.semestauikit.ui.components.progress

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.progress.circular.CircularDeterminateIndicatorView
import com.semestalabs.semestauikit.ui.components.progress.circular.CircularIndeterminateIndicatorView
import com.semestalabs.semestauikit.ui.components.progress.linear.LinearDeterminateIndicatorView
import com.semestalabs.semestauikit.ui.components.progress.linear.LinearIndeterminateIndicatorView

@Composable
fun ProgressIndicatorContent() {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)
    ) {

        // Linear Indeterminate Indicator
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Linear Indeterminate")
            LinearIndeterminateIndicatorView()

        }


        // Linear Determinate Indicator
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Linear Determinate")
            LinearDeterminateIndicatorView()

        }


        // Circular Indeterminate Indicator
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Circular Indeterminate")
            CircularIndeterminateIndicatorView()

        }

        // Circular Determinate Indicator
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Circular Determinate")
            CircularDeterminateIndicatorView()

        }
    }
}
