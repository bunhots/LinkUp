package com.example.linkup.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.linkup.ui.screens.*

@Composable
fun LinkUpNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(onContinue = { navController.navigate("login") })
        }
        composable("login") {
            LoginScreen(onNavigate = { route -> navController.navigate(route) })
        }
        composable("register") {
            RegistrationScreen(onNavigate = { route -> navController.navigate(route) })
        }
        composable("broadcast") {
            BroadcastScreen(onNavigate = { route -> navController.navigate(route) })
        }
        composable("discover") {
            DiscoverScreen(onNavigate = { route -> navController.navigate(route) })
        }
    }
}