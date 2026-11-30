package ir.arminniromandi.mybuilding.presentation.Activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import ir.arminniromandi.mybuilding.presentation.Activity.ui.theme.AppTheme
import ir.arminniromandi.mybuilding.presentation.ui.IntroScreen

/*
* Intro Activity
* first activity when the user install app
*
*  this activitu for :
*   --getting user and Building data and save in database
*
* */

@AndroidEntryPoint
class IntroActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme(dynamicColor = false) {
                IntroScreen()
            }
        }
    }
}
