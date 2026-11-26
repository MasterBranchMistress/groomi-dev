package semestauikit.ui.templates.eduapp

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.compose.rememberNavController
import com.semestalabs.semestauikit.ui.templates.eduapp.navigation.EduNavigation
import com.semestalabs.semestauikit.ui.templates.eduapp.ui.theme.SemestaEduAppTheme


class EduActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val navHostController = rememberNavController()
            SemestaEduAppTheme {
                EduNavigation(navHostController)

            }
        }
    }
}