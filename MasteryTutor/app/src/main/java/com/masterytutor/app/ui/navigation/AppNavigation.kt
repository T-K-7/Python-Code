package com.masterytutor.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.masterytutor.app.ui.screens.home.HomeScreen
import com.masterytutor.app.ui.screens.tutor.TutorScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Tutor : Screen("tutor/{topicId}") {
        fun createRoute(topicId: String) = "tutor/$topicId"
    }
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onTopicClick = { topicId ->
                    navController.navigate(Screen.Tutor.createRoute(topicId))
                }
            )
        }
        composable(
            route = Screen.Tutor.route,
            arguments = listOf(navArgument("topicId") { type = NavType.StringType })
        ) { backStackEntry ->
            val topicId = backStackEntry.arguments?.getString("topicId") ?: return@composable
            TutorScreen(
                topicId = topicId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
