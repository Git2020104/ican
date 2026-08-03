package org.icanug.team.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.icanug.team.screens.HomeScreen
import org.icanug.team.screens.LoginScreen
import org.icanug.team.screens.RegisterScreen
import org.icanug.team.screens.ReportsScreen
import org.icanug.team.screens.WelfareSchemeScreen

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
                },
                onNavigateToWelfareScheme = {
                    navController.navigate(Screen.Enterprise.route)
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

        // 3. Register Wizard Screen Destination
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

        // 4. Financial Reports Destination
        composable(Screen.Reports.route) {
            ReportsScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onExportPdfClick = {
                    // Trigger PDF export
                }
            )
        }

        // 5. Enterprise & Welfare Scheme Destination (Fixed Reference)
        composable(Screen.Enterprise.route) {
            WelfareSchemeScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // 6. Interactive Handbook Destination (Placeholder)
        composable(Screen.Handbook.route) {
            /* HandbookScreen(
                onBackClick = { navController.popBackStack() }
            ) */
        }

        // 7. Fellowships Destination (Placeholder)
        composable(Screen.Fellowships.route) {
            /* FellowshipsScreen(
                onBackClick = { navController.popBackStack() }
            ) */
        }

        // 8. Bible Study Destination (Placeholder)
        composable(Screen.BibleStudy.route) {
            /* BibleStudyScreen(
                onBackClick = { navController.popBackStack() }
            ) */
        }
    }
}