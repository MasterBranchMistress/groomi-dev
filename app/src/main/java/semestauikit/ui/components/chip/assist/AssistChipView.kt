package com.semestalabs.semestauikit.ui.components.chip.assist

import androidx.compose.foundation.layout.size
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun AssistChipView() {

    AssistChip(
        onClick = {  },
        label = {
            Text(text = "Event location")
        },
        leadingIcon = {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.location_on_24px),
                contentDescription = "Location",
                modifier = Modifier.size(AssistChipDefaults.IconSize)
            )
        },
        trailingIcon = {

        }
    )
}


@Preview
@Composable
private fun AssistChipPreview() {
    SemestaUIKitTheme {
        Surface {
            AssistChipView()
        }
    }
}