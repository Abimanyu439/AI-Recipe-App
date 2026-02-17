package com.example.airecipeapp.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Home : Screen("home")
    object Scan : Screen("scan")
    object RecipeList : Screen("recipe_list") // Result after scan
    object RecipeDetail : Screen("recipe_detail/{recipeId}") {
        fun createRoute(recipeId: Int) = "recipe_detail/$recipeId"
    }
    object Favorites : Screen("favorites")
    object Profile : Screen("profile")
}