package com.semestalabs.semestauikit.ui.pages.onboarding.typeone

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import semestauikit.data.ContentData
import semestauikit.repository.DarkModePreference
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme

import kotlinx.coroutines.launch

@Composable
fun WelcomeTypeOneScreen() {

    val darkModePreference = DarkModePreference(LocalContext.current)
    val isDarkMode = darkModePreference.isDarkMode


    val contentDataLists = listOf(
        ContentData(
            image = if (isDarkMode) R.drawable.sales_night else R.drawable.sales,
            title = "Shop What You Love",
            subtitle = "Explore thousands of products across categories, all in one place.",
        ),
        ContentData(
            image = if (isDarkMode) R.drawable.discount_tag_night else R.drawable.discount_tag,
            title = "Save Big Every Day",
            subtitle = "Enjoy exclusive discounts, flash sales, and seasonal offers just for you.",
        ),
        ContentData(
            image = if (isDarkMode) R.drawable.woman_tourist_night else R.drawable.woman_tourist,
            title = "Shop with Confidence",
            subtitle = "Secure payments, quick deliveries, and easy returns—shopping made hassle-free.",
        ),
        ContentData(
            image = if (isDarkMode) R.drawable.online_shopping_night else R.drawable.online_shopping,
            title = "Tailored Recommendations",
            subtitle = "Get product suggestions based on your interests and browsing history.",
        )
    )

    val pagerState: PagerState = rememberPagerState(pageCount = { contentDataLists.size })

    val coroutineScope = rememberCoroutineScope()
    var key by remember { mutableStateOf(false) }


    SemestaUIKitTheme {
        Scaffold { innerPadding ->
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .padding(innerPadding)
            ) {

                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.weight(1f)
                ) { index ->
                    Column(
                        verticalArrangement = Arrangement.spacedBy(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(24.dp)

                    ) {
                        Text(
                            text = contentDataLists[index].title,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.SemiBold
                        )

                        Image(
                            imageVector = ImageVector.vectorResource(id = contentDataLists[index].image),
                            contentDescription = "Image",
                            modifier = Modifier.size(300.dp)
                        )
                        Text(
                            text = contentDataLists[index].subtitle,
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .wrapContentHeight()
                        .fillMaxWidth(),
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
                                    val target = if (currentPage < pageCount - 1) currentPage + 1 else 0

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
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, top = 24.dp)
                ) {

                    val label = if (pagerState.currentPage == pagerState.pageCount - 1) {
                        "Get Started"
                    } else {
                        "Next"
                    }

                    Text(text = label)
                }

                if (pagerState.currentPage == pagerState.pageCount - 1) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, bottom = 24.dp)
                    ) {
                        Text(
                            text = "Already have an account?"
                        )
                        TextButton(
                            onClick = { }
                        ) {
                            Text(
                                text = "Sign In"
                            )
                        }
                    }
                } else {
                    OutlinedButton(
                        onClick = {
                            coroutineScope.launch {
                                with(pagerState) {
                                    val target = pageCount - 1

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
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, bottom = 24.dp)
                    ) {
                        Text(text = "Skip")
                    }
                }
            }
        }

    }
}

@Preview
@Composable
private fun WelcomeTypeOneScreenPreview() {
    SemestaUIKitTheme {
        WelcomeTypeOneScreen()
    }
}