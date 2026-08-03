package org.icanug.team.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.icanug.team.screens.HomeScreen
import org.icanug.team.screens.LoginScreen
import org.icanug.team.screens.RegisterScreen
import org.icanug.team.screens.ReportsScreen

// Import your Fellowships and Bible Study screens here once created:
// import org.icanug.team.screens.FellowshipsScreen
// import org.icanug.team.screens.BibleStudyScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // 1. Home Screen Destination
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route)
                },
                onNavigateToReports = {
                    navController.navigate(Screen.Reports.route)
                },
                onNavigateToBibleStudy = {
                    navController.navigate(Screen.BibleStudy.route)
                },
                onNavigateToFellowships = {
                    navController.navigate(Screen.Fellowships.route)
                }
            )
        }

        // 2. Login Screen Destination
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginClick = { _, _, _, _ ->
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        // 3. Register Screen Destination
        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        // 4. Financial Reports Screen Destination
        composable(Screen.Reports.route) {
            ReportsScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onExportPdfClick = {
                    // Trigger PDF generation or download
                }
            )
        }

        // 5. Fellowships Screen Destination
        composable(Screen.Fellowships.route) {
            // Replace with your FellowshipsScreen composable
            /* FellowshipsScreen(
                onBackClick = { navController.popBackStack() }
            ) */
        }

        // 6. Bible Study Screen Destination
        composable(Screen.BibleStudy.route) {
            // Replace with your BibleStudyScreen composable
            /* BibleStudyScreen(
                onBackClick = { navController.popBackStack() }
            ) */
        }
        
        
        // 7. Handbook Screen Destination
        composable(Screen.Handbook.route) {
            // Replace with your BibleStudyScreen composable
            /* BibleStudyScreen(
                onBackClick = { navController.popBackStack() }
            ) */
        }
    }
}