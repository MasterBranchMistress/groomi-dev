package com.semestalabs.semestauikit.ui.templates.eduapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.eduapp.data.AccountMenu
import com.semestalabs.semestauikit.ui.templates.eduapp.data.generalMenu
import com.semestalabs.semestauikit.ui.templates.eduapp.data.supportMenu
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.AccountHeader
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.AccountMenuItem
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.component.UserInfoSection
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme

@Composable
fun AccountContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {

    LazyColumn(
        state = rememberLazyListState(),
        contentPadding = PaddingValues(16.dp),
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        item {
            AccountHeader()
        }

        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                UserInfoSection(
                    title = "56",
                    subtitle = "Courses",
                    modifier = Modifier.weight(1f)
                )


                UserInfoSection(
                    title = "32",
                    subtitle = "Completed",
                    modifier = Modifier.weight(1f)
                )

                UserInfoSection(
                    title = "29",
                    subtitle = "Certificates",
                    modifier = Modifier.weight(1f)
                )


            }

        }

        item {
            TitleSection(
                title = "Account Settings",
                modifier = Modifier
                    .padding(top = 16.dp, bottom = 8.dp)
            )
        }

        itemsIndexed(generalMenu) { index, menu ->

            val itemModifier = when (index) {
                0 -> {
                    Modifier.clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                }
                generalMenu.lastIndex -> {
                    Modifier.clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
                }
                else -> {
                    Modifier
                }
            }


            AccountMenuItem(
                modifier = itemModifier,
                menu = menu
            )

        }


        item {
            TitleSection(
                title = "Supports",
                modifier = Modifier
                    .padding(top = 16.dp, bottom = 4.dp)
            )
        }

        itemsIndexed(supportMenu) { index, menu ->

            val modifier = when (index) {
                0 -> {
                    Modifier.clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                }
                supportMenu.lastIndex -> {
                    Modifier.clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
                }
                else -> {
                    Modifier
                }
            }


            AccountMenuItem(
                modifier = modifier,
                menu = menu
            )

        }

        item {
            AccountMenuItem(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .clip(RoundedCornerShape(16.dp)),
                menu = AccountMenu(
                    title = "Logout",
                    icon = R.drawable.logout_24px
                )
            )
        }

    }
}



@PreviewLightDark
@Composable
private fun AccountContentPreview() {
    SemestaEduAppTheme {
        Surface(color = MaterialTheme.colorScheme.surfaceContainer) {
            AccountContent(navHostController = rememberNavController())
        }
    }
}