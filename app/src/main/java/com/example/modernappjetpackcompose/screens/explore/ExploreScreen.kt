// screens/explore/ExploreScreen.kt
package com.example.modernappjetpackcompose.screens.explore

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.modernappjetpackcompose.data.local.FavoriteEntity
import com.example.modernappjetpackcompose.screens.home.MealCard
import com.example.modernappjetpackcompose.ui.theme.ModernAppJetpackComposeTheme
import com.example.modernappjetpackcompose.viewmodel.ExploreViewModel
import com.example.modernappjetpackcompose.viewmodel.FavoriteViewModel

@Composable
fun ExploreScreen(
    onMealClick: (String) -> Unit = {},
    viewModel: ExploreViewModel = viewModel()
) {
    val categories       by viewModel.categories.collectAsState()
    val meals            by viewModel.meals.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val searchQuery      by viewModel.searchQuery.collectAsState()  // ✅ add
    val isLoading        by viewModel.isLoading.collectAsState()
    val error            by viewModel.error.collectAsState()

    val favoriteViewModel: FavoriteViewModel = viewModel()
    val favorites by favoriteViewModel.favorites.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 80.dp)
    ) {

        // ── Title ──────────────────────────────────────
        item {
            Text(
                text       = "Explore",
                style      = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier   = Modifier.padding(
                    start  = 16.dp, end = 16.dp,
                    top    = 16.dp, bottom = 8.dp
                )
            )
        }

        // ── Search Box ─────────────────────────────────
        item {
            OutlinedTextField(
                value         = searchQuery,
                onValueChange = { viewModel.onSearchQuery(it) },  // ✅ filters as you type
                placeholder   = { Text("Search meals...") },
                leadingIcon   = {
                    Icon(
                        imageVector        = Icons.Outlined.Search,
                        contentDescription = "Search"
                    )
                },
                trailingIcon  = {
                    // ✅ Clear button when text is not empty
                    if (searchQuery.isNotEmpty()) {
                        TextButton(onClick = { viewModel.onSearchQuery("") }) {
                            Text("Clear")
                        }
                    }
                },
                singleLine    = true,
                shape         = RoundedCornerShape(16.dp),
                modifier      = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }

        // ── Category Filter Chips ──────────────────────
        item {
            LazyRow(
                contentPadding        = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedCategory == "All",
                        onClick  = { viewModel.filterByCategory("All") },
                        label    = { Text("All") },
                        colors   = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor     = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
                items(categories) { category ->
                    FilterChip(
                        selected = selectedCategory == category.name,
                        onClick  = { viewModel.filterByCategory(category.name) },
                        label    = { Text(category.name) },
                        colors   = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor     = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }

        // ── Meal count ─────────────────────────────────
        item {
            Text(
                text     = "${meals.size} meals found",
                style    = MaterialTheme.typography.bodySmall,
                color    = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // ── Loading / Error / Empty / Meals ───────────
        when {
            isLoading -> {
                item {
                    Box(
                        modifier          = Modifier
                            .fillMaxWidth()
                            .height(300.dp),
                        contentAlignment  = Alignment.Center
                    ) { CircularProgressIndicator() }
                }
            }
            error != null -> {
                item {
                    Box(
                        modifier         = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text  = "Error: $error",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
            meals.isEmpty() -> {
                item {
                    Box(
                        modifier         = Modifier
                            .fillMaxWidth()
                            .height(300.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text("🔍", style = MaterialTheme.typography.displaySmall)
                            Text(
                                text       = "No meals found",
                                style      = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text  = "Try a different search or category",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }
                    }
                }
            }
            else -> {
                val rows = meals.chunked(2)
                items(rows) { rowMeals ->
                    Row(
                        modifier              = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowMeals.forEach { meal ->
                            val isFav = favorites.any { it.id == meal.id }
                            MealCard(
                                mealName        = meal.name,
                                mealCategory    = meal.category ?: "",
                                imageUrl        = meal.thumbnail,
                                isFavorite      = isFav,
                                onClick         = { onMealClick(meal.id) },
                                onFavoriteClick = {
                                    favoriteViewModel.toggleFavorite(
                                        FavoriteEntity(
                                            id        = meal.id,
                                            name      = meal.name,
                                            thumbnail = meal.thumbnail,
                                            category  = meal.category ?: "",
                                            area      = meal.area ?: ""
                                        )
                                    )
                                },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (rowMeals.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewExploreScreen() {
    ModernAppJetpackComposeTheme {
        ExploreScreen()
    }
}