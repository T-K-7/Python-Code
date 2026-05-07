package com.masterytutor.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.masterytutor.app.ui.navigation.AppNavigation
import com.masterytutor.app.ui.theme.MasteryTutorTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MasteryTutorTheme {
                val navController = rememberNavController()
                AppNavigation(navController = navController)
            }
        }
    }
}
