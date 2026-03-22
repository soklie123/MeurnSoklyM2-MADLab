package com.example.modernappjetpackcompose.screens.favorite

// screens/FavoriteScreen.kt
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.modernappjetpackcompose.ui.theme.ModernAppJetpackComposeTheme
import com.example.modernappjetpackcompose.viewmodel.FavoriteViewModel

@Composable
fun FavoriteScreen(
    onMealClick: (String) -> Unit = {},
    viewModel: FavoriteViewModel = viewModel()
) {
    val favorites by viewModel.favorites.collectAsState()
    Column (modifier = Modifier.fillMaxSize()){
        // Top bar
        Text(
            text = "My favorites",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(
                start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp
            )
        )
        // Empty State
        if (favorites.isEmpty()){
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ){
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    Text(
                        text = "🤍",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = "No favorites yet",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Tap the heart on any meal to save it",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                    )
                }
            }
        } else {
            // Favorite grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp, end = 16.dp, top = 8.dp, bottom = 80.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ){
                items(
                    items =  favorites,
                    key = {it.id}
                ) { favorite ->
                    FavoriteCard(
                        name       = favorite.name,
                        category   = favorite.category,
                        imageUrl   = favorite.thumbnail,
                        onClick    = { onMealClick(favorite.id) },
                        onRemove   = {
                            viewModel.removeFavorite(favorite)
                        }

                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, name = "Favorite Screen")
@Composable
fun PreviewFavoriteScreen() {
    ModernAppJetpackComposeTheme {
        FavoriteScreen()
    }
}

