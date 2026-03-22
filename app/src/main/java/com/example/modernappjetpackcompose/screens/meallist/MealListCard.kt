// screens/meallist/MealListCard.kt
package com.example.modernappjetpackcompose.screens.meallist

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
fun MealListCard(
    mealName: String = "Beef Stroganoff",
    mealCategory: String = "Beef",
    imageUrl: String = "",
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            SubcomposeAsyncImage(
                model = imageUrl,
                contentDescription = mealName,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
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
                        Text("🍽️", style = MaterialTheme.typography.titleLarge)
                    }
                }
            )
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
fun PreviewMealListCard() {
    ModernAppJetpackComposeTheme { MealListCard() }
}