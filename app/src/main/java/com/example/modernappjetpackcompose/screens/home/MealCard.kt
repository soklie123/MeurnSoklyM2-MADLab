// screens/home/MealCard.kt
package com.example.modernappjetpackcompose.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.BrokenImage
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import com.example.modernappjetpackcompose.ui.theme.Green100
import com.example.modernappjetpackcompose.ui.theme.Green500
import com.example.modernappjetpackcompose.ui.theme.ModernAppJetpackComposeTheme

@Composable
fun MealCard(
    mealName: String = "Teriyaki Chicken",
    mealCategory: String = "Chicken",
    imageUrl: String = "",
    isFavorite: Boolean = false,
    onClick: () -> Unit = {},
    onFavoriteClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column {

            // ── Image + Favorite button ─────────────────────
            Box {
                // Meal image
                SubcomposeAsyncImage(
                    model = imageUrl,
                    contentDescription = mealName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                    loading = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Green100),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                color = Green500,
                                modifier = Modifier.size(24.dp),
                                strokeWidth = 2.dp
                            )
                        }
                    },
                    error = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Green100),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.BrokenImage,
                                contentDescription = "No image",
                                tint = Green500,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                )

                // Favorite button on top right of image
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .size(28.dp)
                        .background(
                            color = Color.White.copy(alpha = 0.85f),
                            shape = RoundedCornerShape(50)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    IconButton(
                        onClick = onFavoriteClick,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite
                            else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (isFavorite) Color.Red
                            else Color.Gray,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            // ── Meal name + category ────────────────────────
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = mealName,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = mealCategory,
                    style = MaterialTheme.typography.labelSmall,
                    color = Green500
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMealCard() {
    ModernAppJetpackComposeTheme {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MealCard(
                mealName = "Teriyaki Chicken",
                mealCategory = "Chicken",
                imageUrl = "https://www.themealdb.com/images/media/meals/wvpsxx1468256321.jpg",
                isFavorite = false,
                modifier = Modifier.width(160.dp)
            )
            MealCard(
                mealName = "Sushi",
                mealCategory = "Japanese",
                imageUrl = "https://www.themealdb.com/images/media/meals/wvpsxx1468256321.jpg",
                isFavorite = true,
                modifier = Modifier.width(160.dp)

            )
        }
    }
}