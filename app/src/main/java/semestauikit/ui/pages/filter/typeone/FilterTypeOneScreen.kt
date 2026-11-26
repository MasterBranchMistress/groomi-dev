package com.semestalabs.semestauikit.ui.pages.filter.typeone

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.unit.dp
import com.dev.groomi.R


@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FilterTypeOneScreen(onDismissRequest: () -> Unit) {

    val cuisineTypes = listOf("Italian", "Chinese", "Indian", "Mexican", "Japanese", "Thai", "Korean")
    var selectedCuisineTypes by remember { mutableStateOf<List<String>>(emptyList()) }

    var priceRangeStart by remember { mutableFloatStateOf(0f) }
    var priceRangeEnd by remember { mutableFloatStateOf(1000f) }

    var priceRange = priceRangeStart..priceRangeEnd

    var distance by remember { mutableIntStateOf(1) }

    val ratings = listOf(1, 2, 3, 4, 5)
    var selectedRatings by remember{ mutableStateOf<List<Int>>(emptyList()) }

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
                        .padding(top = 8.dp, bottom = 16.dp)
                ) {

                    TitleSection(
                        title = "Cuisine Type",
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 4.dp)
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        cuisineTypes.forEach { type ->
                            FilterChip(
                                selected = selectedCuisineTypes.contains(type),
                                label = {
                                    Text(text = type)
                                },
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selectedCuisineTypes.contains(type),
                                    borderColor = MaterialTheme.colorScheme.outlineVariant
                                ),
                                onClick = {
                                    val selected = if (selectedCuisineTypes.contains(type)) {
                                        selectedCuisineTypes.minus(type)
                                    } else {
                                        selectedCuisineTypes.plus(type)
                                    }
                                    selectedCuisineTypes = selected
                                },
                                leadingIcon = if (selectedCuisineTypes.contains(type)) {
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

                    HorizontalDivider(modifier = Modifier.padding(16.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                    ) {
                        TitleSection(
                            title = "Price Range",
                            modifier = Modifier
                                .padding(bottom = 4.dp)
                                .weight(1f)
                        )

                        val newPriceStart = priceRangeStart - (priceRangeStart % 100)
                        val newPriceEnd = priceRangeEnd - (priceRangeEnd % 100)

                        Text(
                            text = "$${newPriceStart.toInt()} - $${newPriceEnd.toInt()}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )

                    }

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
                            .padding(horizontal = 16.dp)
                    )

                    HorizontalDivider(
                        modifier = Modifier
                            .padding(
                                start = 16.dp,
                                top = 24.dp,
                                end = 16.dp,
                                bottom = 24.dp
                            )
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                    ) {
                        TitleSection(
                            title = "Distance from My Location",
                            modifier = Modifier.weight(1f)
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            IconButton(
                                onClick = {
                                    if (distance > 1) {
                                        distance--
                                    }
                                },
                                modifier = Modifier
                                    .background(
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = RoundedCornerShape(6.dp)
                                    )
                                    .border(
                                        width = 1.dp,
                                        color = MaterialTheme.colorScheme.outlineVariant,
                                        shape = RoundedCornerShape(6.dp)
                                    )
                                    .padding(6.dp)
                                    .size(18.dp)
                            ) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(R.drawable.remove_24px),
                                    contentDescription = "Min",
                                )
                            }

                            Text(
                                text = "$distance Km",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                            )

                            IconButton(
                                onClick = {

                                    if (distance < 10) {
                                        distance++
                                    }
                                },
                                modifier = Modifier
                                    .background(
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = RoundedCornerShape(6.dp)
                                    )
                                    .border(
                                        width = 1.dp,
                                        color = MaterialTheme.colorScheme.outlineVariant,
                                        shape = RoundedCornerShape(6.dp)
                                    )
                                    .padding(6.dp)
                                    .size(18.dp)
                            ) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(R.drawable.add_24px),
                                    contentDescription = "Plus"
                                )
                            }
                        }
                    }

                    HorizontalDivider(
                        modifier = Modifier
                            .padding(
                                start = 16.dp,
                                top = 24.dp,
                                end = 16.dp,
                                bottom = 16.dp
                            )
                    )

                    TitleSection(
                        title = "Ratings",
                        modifier = Modifier.padding(
                            start = 16.dp,
                            end = 16.dp,
                            bottom = 4.dp
                        )
                    )

                    Column {
                        ratings.forEach { rating ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier
                                    .clickable {
                                        val selected = if (selectedRatings.contains(rating)) {
                                            selectedRatings.minus(rating)
                                        } else {
                                            selectedRatings.plus(rating)
                                        }
                                        selectedRatings = selected
                                    }
                                    .padding(start = 16.dp, end = 4.dp)
                            ) {
                                Row(modifier = Modifier.weight(1f)) {
                                    repeat(rating) {
                                        Icon(
                                            imageVector = ImageVector.vectorResource(R.drawable.star_24px),
                                            contentDescription = "Star",
                                            tint = Color(0XFFFF9C33)
                                        )
                                    }
                                    repeat(ratings.size - rating) {
                                        Icon(
                                            imageVector = ImageVector.vectorResource(R.drawable.star_24px),
                                            contentDescription = "Star",
                                            tint = MaterialTheme.colorScheme.outlineVariant
                                        )
                                    }
                                }

                                Checkbox(
                                    checked = selectedRatings.contains(rating),
                                    onCheckedChange = {
                                        val selected = if (selectedRatings.contains(rating)) {
                                            selectedRatings.minus(rating)
                                        } else {
                                            selectedRatings.plus(rating)
                                        }
                                        selectedRatings = selected
                                    }
                                )
                            }
                        }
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
    title: String
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = modifier
    )
}
