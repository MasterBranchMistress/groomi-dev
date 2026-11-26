package com.semestalabs.semestauikit.ui.components.fab.extendedfab

import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.dev.groomi.R

@Composable
fun ExtendedFabView() {

    ExtendedFloatingActionButton(
        onClick = { },
        icon = {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.edit_24px),
                contentDescription = "Edit"
            )
        },
        text = {
            Text(
                text = "New task",
                style = MaterialTheme.typography.labelLarge
            )
        }
    )
}