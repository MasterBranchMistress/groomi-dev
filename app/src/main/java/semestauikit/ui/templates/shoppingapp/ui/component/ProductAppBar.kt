package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component

import androidx.compose.material3.Badge
import androidx.compose.material3.BadgeDefaults
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun ProductAppBar(
    modifier: Modifier = Modifier,
    navHostController: NavHostController,
    title: String = "Detail",
    onActionClicked: () -> Unit
) {
    TopAppBar(
        title = {
            Text(
                text = title,
                fontWeight = FontWeight.Medium,
                fontFamily = FontFamily.Serif
            )
        },
        navigationIcon = {
            IconButton(
                onClick = {
                    navHostController.popBackStack()
                }
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.arrow_back_24px),
                    contentDescription = "Cart"
                )
            }
        },
        actions = {
            IconButton(
                onClick = {
                    onActionClicked()
                }
            ) {

                BadgedBox(
                    badge = {
                        Badge(
                            containerColor = BadgeDefaults.containerColor,
                            contentColor = contentColorFor(BadgeDefaults.containerColor)
                        ) {
                            Text(
                                text = "5",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.shopping_bag_24px),
                        contentDescription = "Notification",
                    )
                }
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = contentColorFor(MaterialTheme.colorScheme.primary),
            navigationIconContentColor = contentColorFor(MaterialTheme.colorScheme.primary),
            actionIconContentColor = contentColorFor(MaterialTheme.colorScheme.primary),
        ),
        modifier = modifier
    )
}

@PreviewLightDark
@Composable
private fun ProductAppBarPreview() {
    SemestaShoppingAppTheme {
        ProductAppBar(navHostController = rememberNavController()) { }
    }
}