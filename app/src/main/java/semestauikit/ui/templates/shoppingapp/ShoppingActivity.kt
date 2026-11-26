package com.semestalabs.semestauikit.ui.templates.shoppingapp

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.shoppingapp.navigation.ShoppingNavigation
import com.semestalabs.semestauikit.ui.templates.shoppingapp.ui.theme.SemestaShoppingAppTheme



class ShoppingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {


            val navHostController = rememberNavController()
            SemestaShoppingAppTheme {
                ShoppingNavigation(navHostController)
            }
        }
    }
}