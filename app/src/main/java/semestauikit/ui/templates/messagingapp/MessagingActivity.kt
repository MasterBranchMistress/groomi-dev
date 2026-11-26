package com.semestalabs.semestauikit.ui.templates.messagingapp

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.messagingapp.navigation.MessagingNavigation
import com.semestalabs.semestauikit.ui.templates.messagingapp.ui.theme.SemestaMessagingAppTheme

class MessagingActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val navHostController = rememberNavController()
            SemestaMessagingAppTheme {
                
                MessagingNavigation(navHostController)
            }
        }
    }
}