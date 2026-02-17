package com.example.airecipeapp.data

import androidx.compose.runtime.mutableStateListOf

// 1. The Data Structure
data class Recipe(
    val id: Int,
    val title: String,
    val imageUrl: String,
    val time: String,
    val difficulty: String,
    val ingredients: List<String>,
    val instructions: String,
    val tags: List<String>, // <--- ADD THIS
    val videoUrl: String = ""
)

// 2. The Shared Favorite Logic
object FavoriteManager {
    val favoriteRecipes = mutableStateListOf<Recipe>()

    fun toggleFavorite(recipe: Recipe) {
        if (favoriteRecipes.any { it.id == recipe.id }) {
            favoriteRecipes.removeAll { it.id == recipe.id }
        } else {
            favoriteRecipes.add(recipe)
        }
    }

    fun isFavorite(recipeId: Int): Boolean {
        return favoriteRecipes.any { it.id == recipeId }
    }
}

// 3. The Dummy Data for testing
object DummyData {
    val recipes = listOf(
        Recipe(
            1, "Garden Veggie Stir Fry",
            "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?q=80&w=1000",
            "20 min", "Easy",
            listOf("Carrot", "Broccoli", "Soy Sauce", "Onion"),
            "1. Chop your broccoli and carrots.\n2. Sauté onions.\n3. Mix all together.",
            listOf("Carrot", "Broccoli", "Onion") // Tags
        ),
        Recipe(
            2, "Roasted Tomato & Carrot Soup",
            "https://images.unsplash.com/photo-1547592166-23ac45744acd?q=80&w=1000",
            "30 min", "Medium",
            listOf("Tomato", "Carrot", "Garlic"),
            "1. Roast tomatoes and carrots.\n2. Blend with garlic and broth.",
            listOf("Tomato", "Carrot") // Tags
        ),
        Recipe(
            3, "Broccoli & Onion Pasta",
            "https://images.unsplash.com/photo-1473093226795-af9932fe5856?q=80&w=1000",
            "25 min", "Easy",
            listOf("Pasta", "Broccoli", "Onion", "Cheese"),
            "1. Boil pasta.\n2. Steam broccoli and sauté onions.\n3. Mix with cheese.",
            listOf("Broccoli", "Onion") // Tags
        )
    )
}