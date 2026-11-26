package com.semestalabs.semestauikit.ui.templates.travelapp.ui.screen

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.eduapp.data.courses
import com.semestalabs.semestauikit.ui.templates.travelapp.data.bookingList
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.component.TravelBookingItem
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.theme.SemestaTravelAppTheme

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun BookingContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {
    LazyColumn(
        modifier = modifier.background(
            color = MaterialTheme.colorScheme.surface
        )
    ) {
        stickyHeader {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.background(
                    color = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                TextButton(
                    onClick = { },
                    modifier = Modifier.weight(1f)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.sort_24px),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )

                        Text(
                            text = "Sort",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
                VerticalDivider(
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant,
                    modifier = Modifier.size(1.dp, 24.dp)
                )
                TextButton(
                    onClick = { },
                    modifier = Modifier.weight(1f)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.filter_list_24px),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )

                        Text(
                            text = "Filter",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }

        itemsIndexed(bookingList) { index, bookingItem ->
            TravelBookingItem(
                modifier = Modifier.padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = if (index == 0) 16.dp else 8.dp,
                    bottom = if (index == courses.lastIndex) 16.dp else 16.dp
                ),
                bookingItem = bookingItem
            ) {

            }
        }
    }

}


@PreviewLightDark
@Composable
private fun BookingContentPreview() {
    SemestaTravelAppTheme {
        Surface {
            BookingContent(navHostController = NavHostController(LocalContext.current))
        }
    }
}