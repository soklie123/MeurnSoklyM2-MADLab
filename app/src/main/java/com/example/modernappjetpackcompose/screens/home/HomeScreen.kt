package com.example.modernappjetpackcompose.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.modernappjetpackcompose.data.local.FavoriteEntity
import com.example.modernappjetpackcompose.ui.theme.ModernAppJetpackComposeTheme
import com.example.modernappjetpackcompose.viewmodel.FavoriteViewModel
import com.example.modernappjetpackcompose.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    onMealClick: (String) -> Unit = {},
    onCategoryClick: (String) -> Unit = {},
    onAreaClick: (String) -> Unit = {},
    onSeeAllPopular: () -> Unit = {}
) {
    val randomMeal by viewModel.randomMeal.collectAsState()
    val popularMeals by viewModel.popularMeals.collectAsState()
    val categories by viewModel.categories.collectAsState()
    val areas by viewModel.areas.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    val favoriteViewModel: FavoriteViewModel = viewModel()
    val favorites by favoriteViewModel.favorites.collectAsState()


    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(bottom = 80.dp)
    ) {
        item { HomeTopBar() }

        if (isLoading) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth().height(200.dp),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
            }
        } else if (error != null) {
            item {
                Box(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Error: $error",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        } else {

            // Random Meal Banner
            item {
                randomMeal?.let { meal ->
                    RandomMealBanner(
                        mealName       = meal.name,
                        mealCategory   = meal.category ?: "",
                        imageUrl       = meal.thumbnail,
                        onViewClick    = { onMealClick(meal.id) },
                        onRefreshClick = { viewModel.refreshRandomMeal() }
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(8.dp)) }

            // Popular Meals
            item {
                HomeSectionHeader(
                    title = "Popular Meals",
                    onSeeAllClick = onSeeAllPopular
                )
            }
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(popularMeals) { meal ->
                        val isFav = favorites.any {it.id == meal.id}
                        MealCard(
                            mealName     = meal.name,
                            mealCategory = meal.category ?: "",
                            imageUrl     = meal.thumbnail,
                            isFavorite      = isFav,
                            onClick      = { onMealClick(meal.id) },
                            onFavoriteClick = { /* later: viewModel.toggleFavorite(meal.id) */
                                favoriteViewModel.toggleFavorite(
                                    FavoriteEntity(
                                        id = meal.id,
                                        name = meal.name,
                                        thumbnail = meal.thumbnail,
                                        category = meal.category ?: "",
                                        area = meal.area ?: "",
                                    )
                                )
                            },
                            modifier = Modifier.width(160.dp) // width for horizontal list
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(4.dp)) }

            // Categories
            item {
                HomeSectionHeader(
                    title = "Categories",
                    onSeeAllClick = {}
                )
            }
            item {
                CategoryRow(
                    categories = categories.map { cat ->
                        CategoryItem(
                            name     = cat.name,
                            emoji    = "🍽️",
                            imageUrl = cat.thumbnail ?: ""
                        )
                    },
                    onCategoryClick = onCategoryClick                   // ✅ was missing
                )
            }

            item { Spacer(modifier = Modifier.height(4.dp)) }

            // Cuisines
            item {
                HomeSectionHeader(
                    title = "Cuisines",
                    onSeeAllClick = {}
                )
            }
            item {
                AreaRow(
                    areas = areas,
                    onMealClick = onMealClick,
                    viewModel = viewModel,
                    favoriteViewModel = favoriteViewModel,
                    favorites = favorites
                    //onAreaClick = onAreaClick                           // ✅ was missing
                )
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, name = "Home Screen")
@Composable
fun PreviewHomeScreen() {
    ModernAppJetpackComposeTheme {
        HomeScreen()
    }
}