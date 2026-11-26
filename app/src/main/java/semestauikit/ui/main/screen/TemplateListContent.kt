package com.semestalabs.semestauikit.ui.main.screen

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import semestauikit.data.templates
import semestauikit.ui.templates.eduapp.EduActivity
import com.semestalabs.semestauikit.ui.templates.messagingapp.MessagingActivity
import com.semestalabs.semestauikit.ui.templates.newsapp.NewsActivity
import com.semestalabs.semestauikit.ui.templates.recipesapp.RecipesActivity
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ShoppingActivity
import com.semestalabs.semestauikit.ui.templates.travelapp.TravelActivity
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


@Composable
fun TemplateListContent(navHostController: NavHostController) {

    val context = LocalContext.current


    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 120.dp),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        itemsIndexed(templates) { index, template ->

            OutlinedCard(
                onClick = {
                    navigateToPage(context, template.id)
                }
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(24.dp)

                ) {


                    Icon(
                        imageVector = ImageVector.vectorResource(template.icon),
                        contentDescription = null,
                        modifier = Modifier.size(40.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = template.name,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1
                        )

                        val label = if (index == templates.lastIndex) {
                            "Coming Soon"
                        } else {
                            "${template.total} pages"
                        }

                        Text(
                            text = label,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1

                        )

                    }

                }
            }

        }
    }
}

fun navigateToPage(context: Context, id: Int) {

    val act = when(id) {
        templates[0].id -> NewsActivity::class.java
        templates[1].id -> RecipesActivity::class.java
        templates[2].id -> EduActivity::class.java
        templates[3].id -> ShoppingActivity::class.java
        templates[4].id -> MessagingActivity::class.java
        templates[5].id -> TravelActivity::class.java
        else -> NewsActivity::class.java
    }

    context.startActivity(
        Intent(context, act)
    )
}


@Preview
@Composable
fun TemplateListContentPreview() {
    SemestaUIKitTheme {
        TemplateListContent(rememberNavController())
    }
}
