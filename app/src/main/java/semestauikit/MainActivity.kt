package com.semestalabs.semestauikit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import semestauikit.ui.navigation.Navigation
import com.semestalabs.semestauikit.ui.theme.SemestaUIKitTheme


class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val navHostController = rememberNavController()

            SemestaUIKitTheme {
                Navigation(navHostController)
            }
        }
    }
}