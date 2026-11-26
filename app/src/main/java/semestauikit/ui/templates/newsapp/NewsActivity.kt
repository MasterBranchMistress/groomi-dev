package com.semestalabs.semestauikit.ui.templates.newsapp

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.newsapp.navigation.NewsNavigation
import com.semestalabs.semestauikit.ui.templates.newsapp.ui.theme.SemestaNewsAppTheme

class NewsActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val navHostController = rememberNavController()
            SemestaNewsAppTheme {
                
                NewsNavigation(navHostController)
            }
        }
    }
}