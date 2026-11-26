package com.semestalabs.semestauikit.ui.templates.travelapp.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.semestalabs.semestauikit.ui.templates.travelapp.data.Booking
import com.semestalabs.semestauikit.ui.templates.travelapp.data.bookingList
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.theme.SemestaTravelAppTheme


@Composable
fun TravelBookingItem(
    modifier: Modifier,
    bookingItem: Booking,
    onBookingItemClicked: (Int) -> Unit = {}
) {
    Card(
        onClick = {
            onBookingItemClicked(bookingItem.id)
        },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(16.dp),
        border = CardDefaults.outlinedCardBorder(),
        modifier = modifier.fillMaxWidth()
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 12.dp)
            ) {

                Row {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .padding(top = 6.dp)
                            .clip(shape = RoundedCornerShape(16.dp))
                            .background(color = MaterialTheme.colorScheme.primaryContainer)
                            .size(48.dp)
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(bookingItem.category),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 12.dp)
                    ) {
                        Text(
                            text = bookingItem.bookingDate,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Light,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = bookingItem.tourName,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = bookingItem.destination,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .padding(top = 12.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                            ) {
                                Text(
                                    text = "Booking ID:",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = bookingItem.bookingId,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Light,
                                    color = MaterialTheme.colorScheme.onSurface

                                )
                            }
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = "Tour Date:",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = bookingItem.tourDate,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Light,
                                    color = MaterialTheme.colorScheme.onSurface

                                )
                            }

                        }
                    }
                }

                HorizontalDivider(
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant,
                    modifier = Modifier.padding(top = 16.dp, bottom = 12.dp)
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Total Paid:",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = bookingItem.totalPaid,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Light,
                            color = MaterialTheme.colorScheme.onSurface

                        )
                    }

                    val statusBackgroundColor = when (bookingItem.status) {
                        "Confirmed" -> Color(0XFFE2FAE8)
                        "Pending" -> Color(0XFFF7E9FD)
                        "Cancelled" -> Color(0XFFF9E3E3)
                        else -> Color(0XFFF9E3E3)
                    }

                    val statusLabelColor = when (bookingItem.status) {
                        "Confirmed" -> Color(0XFF31623D)
                        "Pending" -> Color(0XFF924B9A)
                        "Cancelled" -> Color(0XFF882423)
                        else -> Color(0XFFF9E3E3)
                    }

                    Text(
                        text = bookingItem.status,
                        style = MaterialTheme.typography.labelMedium,
                        color = statusLabelColor,
                        modifier = Modifier
                            .background(
                                color = statusBackgroundColor,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun TravelBookingItemPreview() {
    SemestaTravelAppTheme {
        Surface {
            TravelBookingItem(
                modifier = Modifier,
                bookingItem = bookingList[0]
            ) {

            }
        }
    }
}