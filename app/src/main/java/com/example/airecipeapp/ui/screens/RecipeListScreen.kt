package com.example.airecipeapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.airecipeapp.data.DummyData
import com.example.airecipeapp.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeListScreen(navController: NavController) {
    // 1. Simulate the identified vegetables
    val detectedVegetables = listOf("Tomato", "Carrot", "Broccoli", "Onion")

    // 2. Filter recipes based on these 4 vegetables
    val filteredRecipes = DummyData.recipes.filter { recipe ->
        recipe.tags.any { tag -> detectedVegetables.contains(tag) }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("AI Detection Results") }) }
    ) { padding ->
        LazyColumn(contentPadding = padding, modifier = Modifier.padding(16.dp)) {
            item {
                Text("AI Identified Components:", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))

                // 3. Display the 4 identified vegetables as Chips
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    detectedVegetables.forEach { veg ->
                        Surface(
                            color = Color(0xFFE8F5E9), // Light Green
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text(
                                text = "✅ $veg",
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                color = Color(0xFF2E7D32),
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
                Text("Suggested Recipes for you:", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))
            }

            // 4. Show only recipes that match detected items
            items(filteredRecipes) { recipe ->
                RecipeCard(recipe) {
                    navController.navigate(Screen.RecipeDetail.createRoute(recipe.id))
                }
            }
        }
    }
}


@Composable
fun RecipeCard(recipe: com.example.airecipeapp.data.Recipe, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column {
            coil.compose.AsyncImage(
                model = recipe.imageUrl,
                contentDescription = recipe.title,
                modifier = Modifier
                    .height(180.dp)
                    .fillMaxWidth(),
                contentScale = androidx.compose.ui.layout.ContentScale.Crop
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(recipe.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("⏱ ${recipe.time}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                    Text("🔥 ${recipe.difficulty}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}