package com.semestalabs.semestauikit.ui.components.bottomsheet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.bottomsheet.basic.BasicBottomSheetView
import com.semestalabs.semestauikit.ui.components.bottomsheet.partial.PartialBottomSheetView

@Composable
fun BottomSheetContent() {

    Column(
        modifier = Modifier.padding(24.dp)) {

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            BasicBottomSheetView()
            PartialBottomSheetView()

        }


    }
}