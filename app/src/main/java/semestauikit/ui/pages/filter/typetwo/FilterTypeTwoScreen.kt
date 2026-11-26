package com.semestalabs.semestauikit.ui.pages.filter.typetwo

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


data class FilterColor (
    val hex: String,
    val name: String
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FilterTypeTwoScreen(onDismissRequest: () -> Unit) {

    var isSortByExpanded by remember { mutableStateOf(true) }
    val sortByOptions = listOf("Relevance", "Most Recent", "Price: Low to High", "Price: High to Low")
    var selectedSort by remember { mutableStateOf(sortByOptions[0]) }

    var priceRangeStart by remember { mutableFloatStateOf(0f) }
    var priceRangeEnd by remember { mutableFloatStateOf(1000f) }
    var priceRange = priceRangeStart..priceRangeEnd
    var isPriceRangeExpanded by remember { mutableStateOf(false) }

    var isCategoryExpanded by remember { mutableStateOf(false) }
    val categories = listOf("Tops", "Dresses", "Pants", "Skirts", "Jackets & Coats", "Sandals", "Shoes", "Bags", "Accessories", "Watches")
    var selectedCategories by remember { mutableStateOf<List<String>>(emptyList()) }

    var isSizeExpanded by remember { mutableStateOf(false) }
    val sizes = listOf("XXS", "XS", "S", "M", "L", "XL", "XXL", "XXXL")
    var selectedSizes by remember { mutableStateOf<List<String>>(emptyList()) }


    var isColorExpanded by remember { mutableStateOf(false) }
    val colors = listOf(
        FilterColor(hex = "#F5A9B8", name = "Blush Pink"),
        FilterColor(hex = "#8E44AD", name = "Royal Purple"),
        FilterColor(hex = "#3498DB", name = "Sky Blue"),
        FilterColor(hex = "#16A085", name = "Teal Green"),
        FilterColor(hex = "#F39C12", name = "Amber Yellow"),
        FilterColor(hex = "#D35400", name = "Rust Orange"),
        FilterColor(hex = "#2C3E50", name = "Midnight Blue"),
        FilterColor(hex = "#E74C3C", name = "Crimson Red"),
        FilterColor(hex = "#BDC3C7", name = "Soft Gray"),
        FilterColor(hex = "#1ABC9C", name = "Mint Green")
    )
    var selectedColors by remember { mutableStateOf<List<FilterColor>>(emptyList()) }


    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )


    ModalBottomSheet(
        onDismissRequest = { onDismissRequest() },
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        dragHandle = {
            Box(
                modifier = Modifier
                    .padding(top = 8.dp)
                    .width(32.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(50))
                    .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f))
            )
        }
    ) {
        Surface {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 8.dp)
                ) {
                    IconButton(
                        onClick = {
                            onDismissRequest()
                        }
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.close_24px),
                            contentDescription = "Close"
                        )
                    }
                    Text(
                        text = "Filters",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(
                        onClick = { }
                    ) {
                        Text(
                            text = "Reset"
                        )
                    }
                }


                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .padding(bottom = 16.dp)
                ) {

                    TitleSection(
                        title = "Sort By",
                        isExpanded = isSortByExpanded,
                        subtitle = selectedSort,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    ) { isExpanded ->
                        isSortByExpanded = isExpanded
                    }

                    if (isSortByExpanded) {
                        sortByOptions.forEachIndexed { index, option ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selectedSort = option
                                    }
                                    .padding(
                                        start = 16.dp,
                                        end = 16.dp,
                                        top = 0.dp,
                                        bottom = if (index == sortByOptions.lastIndex) 8.dp else 0.dp
                                    )
                            ) {

                                Text(
                                    text = option,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                    )

                                RadioButton(
                                    selected = option == selectedSort,
                                    onClick = {
                                        selectedSort = option
                                    }
                                )


                            }
                        }
                    }

                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                    )

                    TitleSection(
                        title = "Categories",
                        isExpanded = isCategoryExpanded,
                        subtitle = if (selectedCategories.isEmpty()) "All Categories" else selectedCategories.joinToString { it },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    ) { isExpanded ->
                        isCategoryExpanded = isExpanded
                    }

                    if (isCategoryExpanded) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, bottom = 8.dp)
                        ) {
                            categories.forEachIndexed { index, category ->
                                FilterChip(
                                    selected = selectedCategories.contains(category),
                                    label = {
                                        Text(text = category)
                                    },
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = selectedCategories.contains(category),
                                        borderColor = MaterialTheme.colorScheme.outlineVariant
                                    ),
                                    onClick = {
                                        val selected = if (selectedCategories.contains(category)) {
                                            selectedCategories.minus(category)
                                        } else {
                                            selectedCategories.plus(category)
                                        }
                                        selectedCategories = selected
                                    },
                                    leadingIcon = if (selectedCategories.contains(category)) {
                                        {
                                            Icon(
                                                imageVector = ImageVector.vectorResource(R.drawable.check_24px),
                                                contentDescription = "Check",
                                                modifier = Modifier.size(AssistChipDefaults.IconSize)
                                            )
                                        }
                                    } else {
                                        null
                                    },
                                )
                            }
                        }
                    }


                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                    )

                    TitleSection(
                        title = "Sizes",
                        isExpanded = isSizeExpanded,
                        subtitle = if (selectedSizes.isEmpty()) "All Sizes" else selectedSizes.joinToString { it },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    ) { isExpanded ->
                        isSizeExpanded = isExpanded
                    }

                    if (isSizeExpanded) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, bottom = 8.dp)
                        ) {
                            sizes.forEachIndexed { index, size ->
                                FilterChip(
                                    selected = selectedSizes.contains(size),
                                    label = {
                                        Text(text = size)
                                    },
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = selectedSizes.contains(size),
                                        borderColor = MaterialTheme.colorScheme.outlineVariant
                                    ),
                                    onClick = {
                                        val selected = if (selectedSizes.contains(size)) {
                                            selectedSizes.minus(size)
                                        } else {
                                            selectedSizes.plus(size)
                                        }
                                        selectedSizes = selected
                                    },
                                    leadingIcon = if (selectedSizes.contains(size)) {
                                        {
                                            Icon(
                                                imageVector = ImageVector.vectorResource(R.drawable.check_24px),
                                                contentDescription = "Check",
                                                modifier = Modifier.size(AssistChipDefaults.IconSize)
                                            )
                                        }
                                    } else {
                                        null
                                    },
                                )
                            }
                        }
                    }

                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                    )

                    TitleSection(
                        title = "Colors",
                        isExpanded = isColorExpanded,
                        subtitle = if (selectedColors.isEmpty()) "All Colors" else selectedColors.joinToString { it.name },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    ) { isExpanded ->
                        isColorExpanded = isExpanded
                    }

                    if (isColorExpanded) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, bottom = 8.dp)
                        ) {
                            colors.forEachIndexed { index, color ->
                                FilterChip(
                                    selected = selectedColors.contains(color),
                                    label = {
                                        Text(text = color.name)
                                    },
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = selectedColors.contains(color),
                                        borderColor = MaterialTheme.colorScheme.outlineVariant
                                    ),
                                    onClick = {
                                        val selected = if (selectedColors.contains(color)) {
                                            selectedColors.minus(color)
                                        } else {
                                            selectedColors.plus(color)
                                        }
                                        selectedColors = selected
                                    },
                                    leadingIcon = {
                                        Box(
                                            modifier = Modifier
                                                .size(AssistChipDefaults.IconSize)
                                                .background(
                                                    color = Color(android.graphics.Color.parseColor(color.hex)),
                                                    shape = CircleShape
                                                )
                                        )
                                    }
                                )
                            }
                        }
                    }

                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                    )

                    val newPriceStart = priceRangeStart - (priceRangeStart % 100)
                    val newPriceEnd = priceRangeEnd - (priceRangeEnd % 100)

                    TitleSection(
                        title = "Price Range",
                        isExpanded = isPriceRangeExpanded,
                        subtitle = "$${newPriceStart.toInt()} - $${newPriceEnd.toInt()}",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    ) { isExpanded ->
                        isPriceRangeExpanded = isExpanded
                    }

                    if (isPriceRangeExpanded) {
                        RangeSlider(
                            value = priceRange,
                            onValueChange = {
                                priceRangeStart = it.start
                                priceRangeEnd = it.endInclusive
                                priceRange = priceRangeStart..priceRangeEnd
                            },
                            steps = 5,
                            valueRange = 0f..1000f,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                        )
                    }



                    Button(
                        onClick = {
                            onDismissRequest()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, top = 16.dp, end = 16.dp)
                    ) {
                        Text(
                            text = "Show Results"
                        )
                    }


                }
            }

        }
    }
}

@Composable
private fun TitleSection(
    modifier: Modifier = Modifier,
    title: String,
    subtitle: String,
    isExpanded: Boolean = false,
    onExpandButtonClicked: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        IconButton(
            onClick = {
                onExpandButtonClicked(!isExpanded)
            }
        ) {
            val icon = if (isExpanded) {
                R.drawable.keyboard_arrow_up_24px
            } else {
                R.drawable.keyboard_arrow_down_24px
            }

            Icon(
                imageVector = ImageVector.vectorResource(icon),
                contentDescription = "Arrow",
                tint = MaterialTheme.colorScheme.outline
            )
        }
    }
}

@Preview
@Composable
private fun FilterTypeTwoScreenPreview() {
    SemestaUIKitTheme {
        FilterTypeTwoScreen {

        }
    }
}