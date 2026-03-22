// screens/home/CategoryRow.kt
package com.example.modernappjetpackcompose.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import com.example.modernappjetpackcompose.ui.theme.Green100
import com.example.modernappjetpackcompose.ui.theme.Green500
import com.example.modernappjetpackcompose.ui.theme.ModernAppJetpackComposeTheme

data class CategoryItem(
    val name: String,
    val emoji: String,
    val imageUrl: String = ""
)

val sampleCategories = listOf(
    CategoryItem("Chicken",    "🍗", "https://www.themealdb.com/images/category/chicken.png"),
    CategoryItem("Beef",       "🥩", "https://www.themealdb.com/images/category/beef.png"),
    CategoryItem("Seafood",    "🦐", "https://www.themealdb.com/images/category/seafood.png"),
    CategoryItem("Vegetarian", "🥗", "https://www.themealdb.com/images/category/vegetarian.png"),
    CategoryItem("Dessert",    "🍰", "https://www.themealdb.com/images/category/dessert.png"),
    CategoryItem("Pasta",      "🍝", "https://www.themealdb.com/images/category/pasta.png")
)

@Composable
fun CategoryRow(
    categories: List<CategoryItem> = sampleCategories,
    onCategoryClick: (String) -> Unit = {}
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(categories) { category ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onCategoryClick(category.name) }
            ) {
                SubcomposeAsyncImage(
                    model = category.imageUrl,
                    contentDescription = category.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    loading = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Green100),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                color = Green500,
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp
                            )
                        }
                    },
                    error = {
                        // Show emoji if image fails to load
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Green100),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = category.emoji,
                                style = MaterialTheme.typography.titleLarge
                            )
                        }
                    }
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = category.name,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCategoryRow() {
    ModernAppJetpackComposeTheme { CategoryRow() }
}