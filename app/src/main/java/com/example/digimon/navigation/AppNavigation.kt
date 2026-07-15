package com.example.digimon.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.digimon.DigimonDetailsScreen
import com.example.digimon.DigimonListScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Route.List
    ) {
        composable<Route.List> {
            DigimonListScreen(navController = navController)
        }

        composable<Route.Details> { backStackEntry ->
            val args = backStackEntry.toRoute<Route.Details>()
            DigimonDetailsScreen(
                navController = navController,
                digimonName = args.name
            )
        }
    }
}