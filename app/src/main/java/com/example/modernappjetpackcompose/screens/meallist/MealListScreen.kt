package com.example.modernappjetpackcompose.screens.meallist

// screens/meallist/MealListScreen.kt

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.modernappjetpackcompose.ui.theme.ModernAppJetpackComposeTheme
import com.example.modernappjetpackcompose.viewmodel.MealListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealListScreen(
    filter: String,           // "category" or "area"
    value: String,            // e.g. "Beef" or "Italian"
    onMealClick: (String) -> Unit = {},
    onBack: () -> Unit = {},
    viewModel: MealListViewModel = viewModel()
) {
    LaunchedEffect(filter, value) {
        viewModel.loadMeals(filter, value)
    }

    val meals     by viewModel.meals.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error     by viewModel.error.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = value,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Outlined.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                error != null -> {
                    Text(
                        text = "Error: $error",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                meals.isEmpty() -> {
                    Text(
                        text = "No meals found",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                else -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(meals) { meal ->
                            MealListCard(
                                mealName     = meal.name,
                                mealCategory = meal.category ?: "",
                                imageUrl     = meal.thumbnail,
                                onClick      = { onMealClick(meal.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewMealListScreen() {
    ModernAppJetpackComposeTheme {
        MealListScreen(filter = "category", value = "Beef")
    }
}