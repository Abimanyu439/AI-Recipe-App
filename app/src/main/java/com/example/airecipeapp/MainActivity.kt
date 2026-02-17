package com.example.airecipeapp

import androidx.compose.foundation.clickable
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column // <--- Fixed missing import
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp // <--- Fixed missing import
import androidx.navigation.compose.*
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.airecipeapp.navigation.Screen
import com.example.airecipeapp.ui.components.BottomNavBar
import com.example.airecipeapp.ui.screens.*
import com.example.airecipeapp.ui.theme.AIRecipeAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AIRecipeAppTheme {
                MainApp()
            }
        }
    }
}

@Composable
fun MainApp() {
    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    // Show BottomBar only on specific screens
    val showBottomBar = currentRoute in listOf(
        Screen.Home.route,
        Screen.Scan.route,
        Screen.Favorites.route,
        Screen.Profile.route
    )

    Scaffold(
        bottomBar = { if (showBottomBar) BottomNavBar(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Splash.route) { SplashScreen(navController) }

            // Placeholder for Login (Basic UI)
            composable(Screen.Login.route) {
                LoginScreen(navController)
            }

            // Home (Placeholder)
            composable(Screen.Home.route) {
                HomeScreen(navController)
            }

            composable(Screen.Scan.route) { ScanScreen(navController) }

            composable(Screen.RecipeList.route) { RecipeListScreen(navController) }

            composable(
                route = Screen.RecipeDetail.route,
                arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("recipeId") ?: 0
                RecipeDetailScreen(navController, id)
            }

            composable(Screen.Favorites.route) {
                FavoritesScreen(navController)
            }
            composable(Screen.Profile.route) {
                ProfileScreen() // No nav needed for profile for now
            }

        }
    }
}