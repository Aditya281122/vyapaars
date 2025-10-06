package eu.tutorials.ledgio.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import eu.tutorials.ledgio.R
import eu.tutorials.ledgio.screens.CartReviewScreen
import eu.tutorials.ledgio.screens.InventoryScreen
import eu.tutorials.ledgio.screens.LandingScreen
import eu.tutorials.ledgio.screens.LoginScreen
import eu.tutorials.ledgio.screens.ScanCartScreen
import eu.tutorials.ledgio.screens.ScanInventoryScreen

@Composable
fun AppNav(navController: NavHostController) {
    NavHost(navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginClick = { navController.navigate("landing") },
                onCreateClick = { /* TODO */ },
                onForgotPasswordClick = { /* TODO */ }
            )
        }
        composable("landing") {
            LandingScreen(
                username = "Aditya Singh",
                profilePicRes = R.drawable.profile_pic,
                navController = navController
            )
        }
        composable("inventory") {
            InventoryScreen(
                onBack = { navController.popBackStack() },
                onNavigateToScan = { navController.navigate("scan_inventory") }
            )
        }
        composable("scan_inventory") {
            ScanInventoryScreen(
                navController = navController
            )
        }
        composable("scan_cart") {
            ScanCartScreen(navController = navController)
        }
        composable("cart_review") {
            CartReviewScreen(navController)
        }

    }
}
