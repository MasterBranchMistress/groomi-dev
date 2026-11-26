package com.semestalabs.semestauikit.ui.components.checkbox

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.checkbox.checkboxonly.CheckboxView
import com.semestalabs.semestauikit.ui.components.checkbox.checkboxwithtext.CheckboxWithTextView
import com.semestalabs.semestauikit.ui.components.checkbox.multiplecheckbox.MultipleCheckboxView
import com.semestalabs.semestauikit.ui.components.checkbox.treecheckbox.TreeCheckboxView


@Composable
fun CheckboxContent() {

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(24.dp)) {

        // Checkbox Only
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Checkbox Only")
            CheckboxView()
        }

        // Checkbox With Text
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Checkbox with Text")
            CheckboxWithTextView()
        }

        // Multiple Checkbox
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Multiple Checkbox")
            MultipleCheckboxView()
        }


        // Tree Checkbox
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Tree Checkbox")
            TreeCheckboxView()
        }

    }
}