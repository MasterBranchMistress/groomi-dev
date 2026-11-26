package com.semestalabs.semestauikit.ui.components.fab

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.fab.extendedfab.ExtendedFabView
import com.semestalabs.semestauikit.ui.components.fab.fabicon.BasicFabView
import com.semestalabs.semestauikit.ui.components.fab.fabicon.LargeFabView
import com.semestalabs.semestauikit.ui.components.fab.fabicon.SmallFabView

@Composable
fun FabsContent() {


    Column(
        modifier = Modifier.padding(24.dp)) {

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 128.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.heightIn(min = 128.dp)
                ) {

                    TitleView("Basic")
                    BasicFabView()
                }
            }
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.heightIn(min = 128.dp)
                ) {

                    TitleView("Small")
                    SmallFabView()
                }
            }
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.heightIn(min = 128.dp)
                ) {

                    TitleView("Large")
                    LargeFabView()
                }
            }
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.heightIn(min = 128.dp)
                ) {

                    TitleView("Extended Fab")
                    ExtendedFabView()
                }
            }
        }


    }
}