package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun ProductImageSlider(
    modifier: Modifier = Modifier,
    @DrawableRes imageList: List<Int>,
    pagerState: PagerState = rememberPagerState(pageCount = { imageList.size })
) {
    Box {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 16.dp),
            modifier = modifier
                .height(400.dp)
        ) { index ->
            Card(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .padding(horizontal = 8.dp)
            ) {
                Box(
                    contentAlignment = Alignment.CenterStart
                ) {
                    Image(
                        painter = painterResource(imageList[index]),
                        contentDescription = "Slider Image",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                    )
                }
            }
        }
        Row(
            modifier = Modifier
                    .wrapContentHeight()
                    .wrapContentWidth()
                    .align(Alignment.BottomEnd)
                    .padding(bottom = 16.dp, end = 32.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(pagerState.pageCount) { iteration ->
                var color = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f)

                if (pagerState.currentPage == iteration) {
                    color = MaterialTheme.colorScheme.surface
                }

                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .clip(CircleShape)
                        .background(color)
                        .size(8.dp)
                )
            }
        }
    }

}


@PreviewLightDark
@Composable
private fun ProductImageSliderPreview() {
    SemestaShoppingAppTheme {
        ProductImageSlider(
            imageList = listOf(
                R.drawable.sample_image_bag_fashion,
                R.drawable.sample_image_bag_fashion,
                R.drawable.sample_image_bag_fashion,
            ),
        )
    }
}