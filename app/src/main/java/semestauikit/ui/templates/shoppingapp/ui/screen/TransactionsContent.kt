package com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.screen

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.shoppingapp.data.transactionHistory
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.TransactionFilterSection
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.component.TransactionListItem
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme


@Composable
fun TransactionsContent(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        modifier = modifier
    ) {
        item {
            TransactionFilterSection()
        }
        items(transactionHistory) { transaction ->
            TransactionListItem(transaction = transaction) {

            }

        }
    }
}

@PreviewLightDark
@Composable
private fun TransactionsContentPreview() {
    SemestaShoppingAppTheme {
        Surface() {
            TransactionsContent(navHostController = rememberNavController())
        }
    }
}