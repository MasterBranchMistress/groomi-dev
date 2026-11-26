package com.semestalabs.semestauikit.ui.templates.travelapp

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.travelapp.navigation.TravelNavigation
import com.semestalabs.semestauikit.ui.templates.travelapp.ui.theme.SemestaTravelAppTheme


class TravelActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val navHostController = rememberNavController()
            SemestaTravelAppTheme {

                TravelNavigation(navHostController)
            }
        }
    }
}