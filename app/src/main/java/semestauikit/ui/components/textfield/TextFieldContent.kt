package com.semestalabs.semestauikit.ui.components.textfield

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.components.TitleView
import com.semestalabs.semestauikit.ui.components.textfield.filledtextfield.FilledTextFieldWithIconView
import com.semestalabs.semestauikit.ui.components.textfield.filledtextfield.FilledTextFieldWithPrefixView
import com.semestalabs.semestauikit.ui.components.textfield.filledtextfield.FilledTextFieldWithSuffixView
import com.semestalabs.semestauikit.ui.components.textfield.filledtextfield.SimpleFilledTextFieldView
import com.semestalabs.semestauikit.ui.components.textfield.outlinedtextfield.OutlinedTextFieldWithIconView
import com.semestalabs.semestauikit.ui.components.textfield.outlinedtextfield.OutlinedTextFieldWithPrefixView
import com.semestalabs.semestauikit.ui.components.textfield.outlinedtextfield.OutlinedTextFieldWithSuffixView
import com.semestalabs.semestauikit.ui.components.textfield.outlinedtextfield.SimpleOutlinedTextFieldView

@Composable
fun TextFieldContent() {

    val scrollState = rememberScrollState()

    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier
                    .verticalScroll(scrollState)
                    .padding(24.dp)
    ) {

        // Filled Text Field
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Filled Text Field")

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                SimpleFilledTextFieldView()
                FilledTextFieldWithIconView()
                FilledTextFieldWithPrefixView()
                FilledTextFieldWithSuffixView()
            }

        }

        // Outlined Text Field
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            TitleView("Outlined Text Field")

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                SimpleOutlinedTextFieldView()
                OutlinedTextFieldWithIconView()
                OutlinedTextFieldWithPrefixView()
                OutlinedTextFieldWithSuffixView()

            }
        }

    }
}

