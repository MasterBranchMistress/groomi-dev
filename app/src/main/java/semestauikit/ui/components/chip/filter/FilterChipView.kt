package com.semestalabs.semestauikit.ui.components.chip.filter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun FilterChipView() {

    val tags = listOf("Doc", "Slides", "Sheets", "Images")
    var selectedTag by remember { mutableStateOf(tags[0]) }

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tags.forEachIndexed {index, tag ->
            FilterChip(
                selected = tag == selectedTag,
                label = {
                    Text(text = tag)
                },
                onClick = { selectedTag = tags[index] },
                leadingIcon = if (tag == selectedTag) {
                    {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.check_24px),
                            contentDescription = "Done",
                            modifier = Modifier.size(AssistChipDefaults.IconSize)
                        )
                    }
                } else {
                    null
                }
            )
        }
    }
}

@Preview
@Composable
private fun FilterChipPreview() {
    SemestaUIKitTheme {
        Surface {
            FilterChipView()
        }
    }
}