package com.semestalabs.semestauikit.ui.templates.travelapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.carousel.CarouselDefaults
import androidx.compose.material3.carousel.HorizontalUncontainedCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import semestauikit.data.CarouselItem
import com.semestalabs.semestauikit.ui.templates.travelapp.data.reviewList
import com.semestalabs.semestauikit.ui.templates.travelapp.data.tourPackages
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.component.PricingBottomAppBar
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.component.SubtitleWithIcon
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.component.TourInfoSection
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.component.TravelDetailAppBar
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.component.UserReviewSection
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.theme.SemestaTravelAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TravelDetailScreen(
    navHostController: NavHostController,
    travelId: Int
) {

    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

    val items =
        listOf(
            CarouselItem(0, R.drawable.sample_image_cliff, "Image 1"),
            CarouselItem(1, R.drawable.sample_image_ocean, "Image 2"),
            CarouselItem(2, R.drawable.sample_image_winter, "Image 3"),
            CarouselItem(3, R.drawable.sample_image_grassland, "Image 4"),
            CarouselItem(4, R.drawable.sample_image_canyon, "Image 5"),
        )

    val state = rememberCarouselState { items.count() }

    val tourPackage = tourPackages.find { it.id == travelId } ?: tourPackages[0]

    Scaffold(
        topBar = {
            TravelDetailAppBar(
                title = "Detail",
                scrollBehavior = scrollBehavior,
                onNavigationIconClicked = {
                    navHostController.popBackStack()
                },
                onActionIconClicked = { }
            )
        },
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection)
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding))

        Box(
            contentAlignment = Alignment.BottomCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .padding(bottom = 80.dp)
            ) {

                item {
                    Box(
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        Image(
                            painter = painterResource(tourPackage.image),
                            contentDescription = "Image",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(360.dp)
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .background(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(
                                        topStart = 24.dp,
                                        topEnd = 24.dp
                                    )
                                )
                                .padding(start = 16.dp, top = 16.dp, end = 16.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = tourPackage.title,
                                    style = MaterialTheme.typography.headlineSmall,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )

                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    SubtitleWithIcon(
                                        icon = R.drawable.location_on_24px,
                                        label = tourPackage.location,
                                        modifier = Modifier.padding(end = 8.dp)
                                    )
                                    SubtitleWithIcon(
                                        icon = R.drawable.star_24px,
                                        label = "${tourPackage.rating} (${tourPackage.ratingCount} reviews)"
                                    )
                                }

                            }

                            IconButton(
                                onClick = { }
                            ) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(R.drawable.favorite_24px),
                                    contentDescription = "Favorite",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                    }
                }

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.padding(
                            top = 16.dp, bottom = 24.dp, start = 16.dp, end = 16.dp
                        )
                    ) {
                        TourInfoSection(
                            icon = R.drawable.schedule_24px,
                            label = "Duration",
                            value = "2 Days",
                            modifier = Modifier.weight(1f)
                        )
                        TourInfoSection(
                            icon = R.drawable.group_24px,
                            label = "Minimum",
                            value = "10 Pax",
                            modifier = Modifier.weight(1f)
                        )
                        TourInfoSection(
                            icon = R.drawable.map_24px,
                            label = "Place",
                            value = "5 Spots",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                item {
                    Text(
                        text = "Overview",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(bottom = 6.dp, start = 16.dp, end = 16.dp)
                    )

                    Text(
                        text = "Experience the magic of Nusa Penida! Visit Kelingking Beach, Broken Beach, Angel's Billabong, and Crystal Bay. Includes round-trip boat transfers, delicious lunch, and a knowledgeable local guide. Book now for an unforgettable day trip!",
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 4,
                        overflow = TextOverflow.Ellipsis,
                        lineHeight = 1.7.em,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    TextButton(
                        onClick = { },
                        modifier = Modifier.padding(horizontal = 8.dp)
                    ) {
                        Text(
                            text = "Read More",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }

                item {
                    HorizontalUncontainedCarousel(
                        state = state,
                        itemWidth = 96.dp,
                        itemSpacing = 16.dp,
                        flingBehavior = CarouselDefaults.singleAdvanceFlingBehavior(state = state),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        modifier = Modifier.padding(vertical = 8.dp)
                    ) { index ->
                        val item = items[index]

                        Image(
                            modifier = Modifier
                                .height(120.dp)
                                .maskClip(MaterialTheme.shapes.large),
                            painter = painterResource(id = item.image),
                            contentDescription = item.contentDescription,
                            contentScale = ContentScale.Crop
                        )
                    }
                }

                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .padding(
                                start = 16.dp,
                                end = 16.dp,
                                top = 8.dp
                            )
                    ) {
                        Text(
                            text = "User Reviews",
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier
                                .weight(1f)
                        )

                        TextButton(
                            onClick = { }
                        ) {
                            Text(
                                text = "See More"
                            )
                        }
                    }
                }

                itemsIndexed(reviewList) { index, userReview ->
                    UserReviewSection(
                        userReview = userReview,
                        modifier = Modifier.padding(
                            start = 16.dp,
                            end = 16.dp,
                            top = if (index == 0) 0.dp else 16.dp,
                            bottom = if (index == reviewList.lastIndex) 16.dp else 8.dp
                        )
                    )
                }
            }

            PricingBottomAppBar(
                price = tourPackage.pricePerPerson,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}



@PreviewLightDark
@Composable
private fun TravelDetailScreenPreview() {
    SemestaTravelAppTheme {
        TravelDetailScreen(
            navHostController = rememberNavController(),
            travelId = tourPackages[2].id
        )
    }
}