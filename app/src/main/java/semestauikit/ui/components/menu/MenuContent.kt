package com.semestalabs.semestauikit.ui.components.menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.menu.basic.BasicMenuInIconButtonView
import com.semestalabs.semestauikit.ui.components.menu.exposed.ExposedMenuInTextFieldView


@Composable
fun MenuContent() {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.padding(24.dp)) {

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TitleView(text = "Menu in TextField")
            ExposedMenuInTextFieldView()

        }

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TitleView(text = "Menu in Icon Button")
            BasicMenuInIconButtonView()

        }


    }
}
