package com.semestalabs.semestauikit.ui.templates.travelapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.travelapp.data.tourPackages
import com.semestalabs.semestauikit.ui.templates.travelapp.data.travelCategories
import com.semestalabs.semestauikit.ui.templates.travelapp.navigation.TravelDetailScreenNav
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.component.TravelCategoryListInRowContent
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.component.TravelListInRowContent
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.theme.SemestaTravelAppTheme

@Composable
fun HomeContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {

    val nearbyPackages by remember { mutableStateOf(tourPackages.subList(0, 4)) }
    val firstTimePackages by remember { mutableStateOf(tourPackages.subList(3, 7)) }
    val hiddenGemPackages by remember { mutableStateOf(tourPackages.subList(5, 10)) }

    LazyColumn (
        modifier = modifier.background(
            color = MaterialTheme.colorScheme.surface
        )
    ) {
        item {
            Text(
                text = "Hey James, let's plan your next trip?",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Normal,
                modifier = Modifier
                    .padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 4.dp)
            )

            OutlinedTextField(
                value = "",
                onValueChange = {

                },
                placeholder = {
                    Text(
                        text = "Search destinations"
                    )
                },
                readOnly = true,
                trailingIcon = {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.search_24px),
                        contentDescription = "Search"
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                    unfocusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                    unfocusedTrailingIconColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                ),
                shape = RoundedCornerShape(32.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }

        item {

            TitleSection(
                modifier = Modifier.padding(horizontal = 16.dp),
                icon = R.drawable.near_me_24px,
                title = "Explore Nearby",
                actionLabel = "See More"
            ) { }

            TravelListInRowContent(
                tourPackages = nearbyPackages
            ) {
                navHostController.navigate(
                    TravelDetailScreenNav(travelId = it)
                )
            }

        }

        item {
            TravelCategoryListInRowContent(
                modifier = Modifier.padding(top = 12.dp),
                categoryList = travelCategories
            ) {
                navHostController.navigate(
                    TravelDetailScreenNav(travelId = it)
                )
            }
        }

        item {

            TitleSection(
                modifier = Modifier.padding(horizontal = 16.dp),
                icon = R.drawable.editor_choice_24px,
                title = "Best for First-Time Travelers",
                actionLabel = "See More"
            ) { }

            TravelListInRowContent(
                tourPackages = firstTimePackages
            ) {
                navHostController.navigate(
                    TravelDetailScreenNav(travelId = it)
                )
            }

        }

        item {

            TitleSection(
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp),
                icon = R.drawable.diamond_24px,
                title = "Hidden Gems",
                actionLabel = "See More"
            ) { }

            TravelListInRowContent(
                modifier = Modifier.padding(bottom = 16.dp),
                tourPackages = hiddenGemPackages
            ) {
                navHostController.navigate(
                    TravelDetailScreenNav(travelId = it)
                )
            }

        }

    }
}

@PreviewLightDark
@Composable
private fun HomeContentPreview() {
    SemestaTravelAppTheme {
        Surface {
            HomeContent(navHostController = rememberNavController())
        }
    }
}