package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults.filterChipColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun ProductVariantSection(
    modifier: Modifier = Modifier,
    colors: List<String>,
    selectedColor: String,
    sizes: List<String>,
    selectedSize: String,
    onColorSelected: (String) -> Unit = {},
    onSizeSelected: (String) -> Unit = {}
) {

    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = "Colors:",
                style = MaterialTheme.typography.titleMedium
            )
            Row(modifier = Modifier.padding(top = 4.dp)) {
                colors.forEach { color ->
                    FilterChip(
                        selected = color == selectedColor,
                        label = {
                            Text(text = "")
                        },
                        onClick = {
                            onColorSelected(color)
                        },
                        colors = filterChipColors(
                            containerColor = Color(android.graphics.Color.parseColor(color)), // Background color
                            selectedContainerColor = Color(android.graphics.Color.parseColor(color)), // Background color
                        ),
                        border = BorderStroke(
                            width = if (color == selectedColor) 2.dp else 1.dp,
                            color = if (color == selectedColor) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outlineVariant
                            }
                        ),
                        shape = CircleShape,
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .size(40.dp)
                    )
                }
            }
        }

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = "Size:",
                style = MaterialTheme.typography.titleMedium
            )
            Row(modifier = Modifier.padding(top = 4.dp)) {
                sizes.forEach { size ->
                    FilterChip(
                        selected = size == selectedSize,
                        label = {
                            Text(
                                text = size,
                                style = MaterialTheme.typography.labelSmall,
                                textAlign = TextAlign.Center
                            )
                        },
                        onClick = {
                            onSizeSelected(size)
                        },
                        colors = filterChipColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        ),
                        border = BorderStroke(
                            width = if (size == selectedSize) 2.dp else 1.dp,
                            color = if (size == selectedSize) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outlineVariant
                            }
                        ),
                        shape = CircleShape,
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .size(40.dp)
                    )
                }
            }
        }
    }
}


@PreviewLightDark
@Composable
private fun ProductVariantSectionPreview() {

    val colors = listOf("#DDEBB8", "#C3C9D3", "#E6C5DD")
    var selectedColor by remember { mutableStateOf(colors[0]) }

    val sizes = listOf("S", "M", "L")
    var selectedSize by remember { mutableStateOf(sizes[0]) }


    SemestaShoppingAppTheme {
        Surface() {
            ProductVariantSection(
                sizes = sizes,
                selectedSize = selectedSize,
                colors = colors,
                selectedColor = selectedColor
            )
        }
    }
}

