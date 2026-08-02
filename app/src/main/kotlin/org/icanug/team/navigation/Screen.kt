package org.icanug.team.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home_screen")
    object Login : Screen("login_screen")
    object Register : Screen("register_screen")
    object Reports : Screen("reports_screen")
    
    // Placeholder routes for remaining TopPane features
    object BibleStudy : Screen("bible_study_screen")
    object Fellowships : Screen("fellowships_screen")
}