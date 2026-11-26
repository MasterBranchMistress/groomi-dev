package com.semestalabs.semestauikit.ui.pages.filter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.pages.filter.typeone.FilterTypeOneScreen
import com.semestalabs.semestauikit.ui.pages.filter.typetwo.FilterTypeTwoScreen
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun FilterContent() {

    var isFilterTypeOneOpen by remember { mutableStateOf(false) }
    var isFilterTypeTwoOpen by remember { mutableStateOf(false) }

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(24.dp)
    ) {
        OutlinedButton(
            onClick = {
                isFilterTypeOneOpen = true

            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Type One")
        }

        OutlinedButton(
            onClick = {
                isFilterTypeTwoOpen = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Type Two")
        }

    }

    if (isFilterTypeOneOpen) {
        FilterTypeOneScreen {
            isFilterTypeOneOpen = false
        }
    }

    if (isFilterTypeTwoOpen) {
        FilterTypeTwoScreen {
            isFilterTypeTwoOpen = false
        }
    }

}

@Preview
@Composable
private fun FilterTypeOneScreenPreview() {
    SemestaUIKitTheme {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
        ) {
            FilterContent()
        }
    }
}

