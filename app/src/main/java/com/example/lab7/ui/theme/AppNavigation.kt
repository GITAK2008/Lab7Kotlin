package com.example.lab7.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lab7.R

object AppRoutes {
    const val MENU = "menu"
    const val ROBOT_CLEANER = "robot_cleaner"
    const val CLEANING_DETAILS = "cleaning_details"
    const val SETTINGS = "settings"
}

@Composable
fun Lab7App(
    navController: NavHostController = rememberNavController()
) {
    val pages = remember {
        listOf(
            PageModel(
                name = "Robot Cleaner",
                description = "Main control and device status",
                image = R.drawable.ic_robot_vacuum,
                route = AppRoutes.ROBOT_CLEANER
            ),
            PageModel(
                name = "Cleaning Details",
                description = "Cleaning map, time and area",
                image = R.drawable.ic_floor_map,
                route = AppRoutes.CLEANING_DETAILS
            ),
            PageModel(
                name = "Settings",
                description = "Schedule and cleaning options",
                image = R.drawable.ic_settings,
                route = AppRoutes.SETTINGS
            )
        )
    }

    NavHost(
        navController = navController,
        startDestination = AppRoutes.MENU
    ) {
        composable(AppRoutes.MENU) {
            NavigationMenuScreen(
                pages = pages,
                onPageClick = { page ->
                    navController.navigate(page.route) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(AppRoutes.ROBOT_CLEANER) {
            RobotCleanerScreen(
                onMenuClick = { navController.navigateToMenu() },
                onDetailsClick = { navController.navigateTo(AppRoutes.CLEANING_DETAILS) },
                onSettingsClick = { navController.navigateTo(AppRoutes.SETTINGS) }
            )
        }

        composable(AppRoutes.CLEANING_DETAILS) {
            CleaningDetailsScreen(
                onMenuClick = { navController.navigateToMenu() },
                onSettingsClick = { navController.navigateTo(AppRoutes.SETTINGS) }
            )
        }

        composable(AppRoutes.SETTINGS) {
            SettingsScreen(
                onBackClick = { navController.navigateUpOrToMenu() }
            )
        }
    }
}

private fun NavHostController.navigateTo(route: String) {
    navigate(route) {
        launchSingleTop = true
    }
}

private fun NavHostController.navigateToMenu() {
    navigate(AppRoutes.MENU) {
        popUpTo(AppRoutes.MENU) { inclusive = false }
        launchSingleTop = true
    }
}

private fun NavHostController.navigateUpOrToMenu() {
    if (!popBackStack()) {
        navigateToMenu()
    }
}
