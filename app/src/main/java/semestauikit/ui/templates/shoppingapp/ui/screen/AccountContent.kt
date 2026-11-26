package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.dev.groomi.R
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.accountSettingsMenu
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.logoutMenu
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.supportsMenu
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.AccountHeader
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.SettingMenuListItem
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.TitleSection
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun AccountContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
    ) {

        item {
            AccountHeader(
                name = "Laura Bennett",
                email = "laura.bennet@website.com",
                profilePicture = R.drawable.sample_user_profile_08
            ) {

            }
        }

        item {
            TitleSection(
                title = "Account Settings",
                modifier = Modifier.padding(bottom = 8.dp)
            )
            OutlinedCard(
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
            ) {

                for ((index, item) in accountSettingsMenu.withIndex()) {
                    Column {
                        SettingMenuListItem(item = item) {

                        }

                        if (index != accountSettingsMenu.lastIndex) {
                            HorizontalDivider()
                        }
                    }
                }
            }
        }


        item {
            TitleSection(
                title = "Supports",
                modifier = Modifier.padding(bottom = 8.dp)
            )

            OutlinedCard(
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
            ) {

                for ((index, item) in supportsMenu.withIndex()) {
                    Column {
                        SettingMenuListItem(item = item) {

                        }

                        if (index != supportsMenu.lastIndex) {
                            HorizontalDivider()
                        }
                    }
                }
            }
        }

        item {

            OutlinedCard(
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                SettingMenuListItem(item = logoutMenu)
            }
        }
    }
}



@PreviewLightDark
@Composable
private fun AccountContentPreview() {
    SemestaShoppingAppTheme {
        Surface {
            AccountContent(navHostController = rememberNavController())
        }
    }
}
