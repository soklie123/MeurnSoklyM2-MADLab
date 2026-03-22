// screens/home/AreaRow.kt
package com.example.modernappjetpackcompose.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.modernappjetpackcompose.data.local.FavoriteEntity
import com.example.modernappjetpackcompose.ui.theme.ModernAppJetpackComposeTheme
import com.example.modernappjetpackcompose.viewmodel.FavoriteViewModel
import com.example.modernappjetpackcompose.viewmodel.HomeViewModel

val sampleAreas = listOf(
    "Italian", "Japanese", "Mexican",
    "Indian", "Chinese", "French",
    "Thai", "American"
)

@Composable
fun AreaRow(
    areas: List<String> = sampleAreas,
    onMealClick: (String) -> Unit ={},
    viewModel: HomeViewModel = viewModel(),
    favoriteViewModel: FavoriteViewModel = viewModel(),
    favorites: List<FavoriteEntity> = emptyList(),
) {
    var selectedArea by remember { mutableStateOf("All") }

    val allMeals          by viewModel.popularMeals.collectAsState()
    val areaFilteredMeals by viewModel.areaFilteredMeals.collectAsState()

    // Switch between all meals or filtered meals
    val mealsToShow = if (selectedArea == "All") allMeals else areaFilteredMeals

    Column {

        // ── Chips ──────────────────────────────────────────
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            // "All" chip
            item {
                FilterChip(
                    selected = selectedArea == "All",
                    onClick  = {
                        selectedArea = "All"
                    },
                    label  = { Text("All") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor     = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }

            // Area chips
            items(areas) { area ->
                FilterChip(
                    selected = selectedArea == area,
                    onClick  = {
                        selectedArea = area
                        viewModel.filterMealsByArea(area)
                        //onAreaClick(area)
                    },
                    label  = { Text(area) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor     = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ── Meals below chips ───────────────────────────────
        if (mealsToShow.isEmpty()){
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            } else {
                //  chunk into pairs — 2 cards per row
                val rows = mealsToShow.chunked(2)
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                rows.forEach { rowMeals ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        rowMeals.forEach { meal ->
                            val isFav = favorites.any {it.id == meal.id}
                            MealCard(
                                mealName     = meal.name,
                                mealCategory = meal.category ?: "",
                                imageUrl     = meal.thumbnail,
                                isFavorite      = isFav,
                                onClick = { onMealClick(meal.id) },
                                onFavoriteClick = { /* later: viewModel.toggleFavorite(meal.id) */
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
                                modifier     = Modifier.weight(1f)  // equal width
                            )
                        }
                        // fill empty space if odd number of meals
                        if (rowMeals.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAreaRow() {
    ModernAppJetpackComposeTheme {
        AreaRow()
    }
}
