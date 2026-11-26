package com.semestalabs.semestauikit.ui.pages.onboarding.typethree

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme

import kotlinx.coroutines.launch

data class Welcome(
    val image: Int,
    val title: String,
    val subtitle: String,
)

val welcomeList = listOf(
    Welcome(
        title = "Discover New Destinations",
        subtitle = "Explore top-rated places and hidden gems around the world, tailored just for you.",
        image = R.drawable.sample_image_walkthrought_1
    ),
    Welcome(
        title = "Book Trips Seamlessly",
        subtitle = "Find the best deals on flights, hotels, and activities in one convenient place.",
        image = R.drawable.sample_image_walkthrought_2
    ),
    Welcome(
        title = "Share Your Adventures",
        subtitle = "Create memories and share your travel stories with a community of travelers.",
        image = R.drawable.sample_image_walkthrought_3
    ),

)

@Composable
fun WelcomeTypeThreeScreen() {

    val pagerState: PagerState = rememberPagerState(pageCount = { welcomeList.size })

    val coroutineScope = rememberCoroutineScope()
    var key by remember { mutableStateOf(false) }
    var currentIndex = 0

    SemestaUIKitTheme {
        Scaffold { innerPadding ->

            Box(contentAlignment = Alignment.BottomCenter) {

                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                            .padding(innerPadding)
                ) { index ->
                    currentIndex = index

                    Image(
                        painter = painterResource(id = welcomeList[index].image),
                        contentDescription = "Image",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight()
                            .background(MaterialTheme.colorScheme.primary)
                    )
                }

                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .padding(16.dp)
                        .background(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(16.dp)
                        )
                        .padding(start = 16.dp, end = 16.dp, top = 32.dp, bottom = 16.dp)
                        .align(Alignment.BottomCenter)
                ) {
                    Text(
                        text = welcomeList[currentIndex].title,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = welcomeList[currentIndex].subtitle,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(bottom = 32.dp)
                    )

                    if (pagerState.currentPage == pagerState.pageCount - 1) {
                        Button(
                            onClick = {
                                // Go to Login page
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            Text(text = "Get Started")
                        }
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            val alpha = if (pagerState.currentPage > 0) {
                                1f
                            } else {
                                1f
                            }

                            OutlinedButton(
                                onClick = { },
                                modifier = Modifier.alpha(alpha)
                            ) {
                                Text(text = "Skip")
                            }

                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .wrapContentHeight(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                repeat(pagerState.pageCount) { iteration ->
                                    var color = MaterialTheme.colorScheme.secondaryContainer
                                    var shape = CircleShape
                                    var widthSize = 8.dp
                                    val heightSize = 8.dp

                                    if (pagerState.currentPage == iteration) {
                                        color = MaterialTheme.colorScheme.primary
                                        shape = RoundedCornerShape(8.dp)
                                        widthSize = 20.dp
                                    }

                                    Box(
                                        modifier = Modifier
                                            .padding(horizontal = 4.dp)
                                            .clip(shape)
                                            .background(color)
                                            .width(widthSize)
                                            .height(heightSize)
                                    )
                                }
                            }

                            Button(
                                onClick = {
                                    if (pagerState.currentPage == pagerState.pageCount - 1) {
                                        // Go to Login Screen
                                    } else {
                                        coroutineScope.launch {
                                            with(pagerState) {
                                                val target =
                                                    if (currentPage < pageCount - 1) currentPage + 1 else 0

                                                animateScrollToPage(
                                                    page = target,
                                                    animationSpec = tween(
                                                        durationMillis = 500,
                                                        easing = FastOutSlowInEasing
                                                    )
                                                )
                                                key = !key
                                            }
                                        }
                                    }
                                }
                            ) {
                                Text(text = "Next")
                            }
                        }
                    }
                }
            }
        }

    }
}

@Preview
@Composable
private fun WelcomeTypeThreeScreenPreview() {
    SemestaUIKitTheme {
        WelcomeTypeThreeScreen()
    }
}