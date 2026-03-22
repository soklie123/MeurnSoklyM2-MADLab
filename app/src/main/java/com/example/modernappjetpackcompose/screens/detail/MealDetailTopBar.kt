// screens/detail/MealDetailTopBar.kt
package com.example.modernappjetpackcompose.screens.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.modernappjetpackcompose.ui.theme.ModernAppJetpackComposeTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealDetailTopBar(
    isFavorite: Boolean = false,
    containerColor: Color = Color.Transparent,
    onBack: () -> Unit = {},
    onFavoriteClick: () -> Unit = {}
) {
    TopAppBar(
        title = {},
        windowInsets = WindowInsets(0.dp),
        modifier = Modifier.height(56.dp),
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = containerColor   //
        ),
        navigationIcon = {
            //  Rounded white back button
            Box(
                modifier = Modifier
                    .padding(start = 12.dp)
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.9f)),
                contentAlignment = Alignment.Center
            ) {
                IconButton(
                    onClick  = onBack,
                    modifier = Modifier.size(38.dp)
                ) {
                    Icon(
                        imageVector        = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint               = Color.Black,
                        modifier           = Modifier.size(20.dp)
                    )
                }
            }
        },
        actions = {
            //  Rounded white favorite button
            Box(
                modifier = Modifier
                    .padding(end = 12.dp)
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.9f)),
                contentAlignment = Alignment.Center
            ) {
                IconButton(
                    onClick  = onFavoriteClick,
                    modifier = Modifier.size(38.dp)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Favorite
                        else Icons.Outlined.FavoriteBorder,
                        contentDescription = if (isFavorite) "Remove favorite"
                        else "Add favorite",
                        tint = if (isFavorite) Color.Red else Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF4CAF50)
@Composable
fun PreviewMealDetailTopBarNormal() {
    ModernAppJetpackComposeTheme {
        Box(modifier = Modifier.background(Color(0xFF4CAF50))){
            MealDetailTopBar(isFavorite = false)
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF4CAF50)
@Composable
fun PreviewMealDetailTopBarFavorited() {
    ModernAppJetpackComposeTheme {
        MealDetailTopBar(isFavorite = true)
    }
}