// screens/detail/MealDetailScreen.kt
package com.example.modernappjetpackcompose.screens.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.modernappjetpackcompose.ui.theme.ModernAppJetpackComposeTheme
import com.example.modernappjetpackcompose.viewmodel.MealDetailViewModel

@Composable
fun MealDetailScreen(
    mealId: String = "",
    onBack: () -> Unit = {},
    viewModel: MealDetailViewModel = viewModel()
) {
    val meal       by viewModel.meal.collectAsState()
    val isLoading  by viewModel.isLoading.collectAsState()
    val error      by viewModel.error.collectAsState()
    val isFavorite by viewModel.isFavorite.collectAsState()

    // Load meal when screen opens
    LaunchedEffect(mealId) {
        viewModel.loadMeal(mealId)
    }

    Scaffold(
        topBar = {
            MealDetailTopBar(
                isFavorite      = isFavorite,
                onBack          = onBack,
                onFavoriteClick = { viewModel.toggleFavorite() }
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
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp)
                    )
                }
                meal != null -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Image + Name + Category + Area + Tags
                        MealDetailHeader(
                            name     = meal!!.name,
                            category = meal!!.category ?: "",
                            area     = meal!!.area ?: "",
                            tags     = meal!!.tags ?: "",
                            imageUrl = meal!!.thumbnail
                        )

                        // Ingredients list
                        IngredientsSection(
                            ingredients = meal!!.ingredients ?: emptyList()
                        )

                        Divider(modifier = Modifier.padding(horizontal = 16.dp))

                        //  Instructions + YouTube + Source
                        InstructionsSection(
                            instructions = meal!!.instructions ?: "",
                            youtubeUrl   = meal!!.youtube ?: "",
                            sourceUrl    = meal!!.sourceUrl ?: ""
                        )

                        Spacer(modifier = Modifier.height(24.dp))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewMealDetailScreen() {
    ModernAppJetpackComposeTheme {
        MealDetailScreen()
    }
}