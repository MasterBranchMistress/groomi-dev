package com.semestalabs.semestauikit.ui.components.switch

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.switch.switchonly.SwitchView
import com.semestalabs.semestauikit.ui.components.switch.switchwithicon.SwitchWithIconView
import com.semestalabs.semestauikit.ui.components.switch.switchwithoneline.SwitchWithOneLineView
import com.semestalabs.semestauikit.ui.components.switch.switchwithtwoline.SwitchWithTwoLineView

@Composable
fun SwitchContent() {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        // Switch
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Default Switch")
            SwitchView()
        }

        // Switch with Icon
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Switch with Icon")
            SwitchWithIconView()
        }


        // Switch with One Line
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Switch with One Line")
            SwitchWithOneLineView()
        }

        // Switch with Two Line
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Switch with Two Line")
            SwitchWithTwoLineView()
        }




    }
}
