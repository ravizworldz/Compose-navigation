package com.example.mytestapp

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            ItemListScreen(navController)
        }
        composable("details/{name}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name")
            ItemDetailScreen(name = name)
        }
    }
}