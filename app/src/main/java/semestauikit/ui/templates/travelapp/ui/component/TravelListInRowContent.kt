package com.semestalabs.semestauikit.ui.templates.travelapp.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.travelapp.data.TourPackage


@Composable
fun TravelListInRowContent(
    modifier: Modifier = Modifier,
    tourPackages: List<TourPackage>,
    onItemClick: (Int) -> Unit = {}
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = modifier
    ) {
        items(tourPackages) { tourPackage ->
            TravelGridItem(
                tourPackage = tourPackage,
            ) {
                onItemClick(tourPackage.id)
            }
        }
    }
}