// screens/home/RandomMealBanner.kt
package com.example.modernappjetpackcompose.screens.home

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.modernappjetpackcompose.ui.theme.Green500
import com.example.modernappjetpackcompose.ui.theme.ModernAppJetpackComposeTheme
import kotlinx.coroutines.delay

@Composable
fun RandomMealBanner(
    mealName: String = "Teriyaki Chicken",
    mealCategory: String = "Chicken",
    imageUrl: String = "",
    onViewClick: () -> Unit = {},
    onRefreshClick: () -> Unit = {}
) {
    // Auto-refresh every 5 seconds
    LaunchedEffect(Unit) {
        while (true) {
            delay(5000L)          // wait 5 seconds
            onRefreshClick()      // call viewModel.refreshRandomMeal()
        }
    }

    // Animate content change when meal changes
    AnimatedContent(
        targetState = mealName,
        transitionSpec = {
            fadeIn() togetherWith fadeOut()
        },
        label = "banner_transition"
    ) { currentMealName ->

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(20.dp))
        ) {
            // Background meal image
            AsyncImage(
                model = imageUrl,
                contentDescription = currentMealName,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Dark overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf (
                                androidx.compose.ui.graphics.Color.Transparent,
                                androidx.compose.ui.graphics.Color.Transparent,
                                Green500.copy(alpha = 0.5f),
                                Green500.copy(alpha = 0.85f)
                            )
                        )
                    )
            )
            // Content
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)   // ← bottom only
                    .padding(16.dp)
            ) {
                Text(
                    text  = "✨ Featured Meal",
                    style = MaterialTheme.typography.labelMedium,
                    color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.9f)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text       = currentMealName,
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color      = androidx.compose.ui.graphics.Color.White,
                    maxLines   = 1
                )
                Text(
                    text  = mealCategory,
                    style = MaterialTheme.typography.bodySmall,
                    color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.8f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = onViewClick,
                    colors  = ButtonDefaults.buttonColors(
                        containerColor = androidx.compose.ui.graphics.Color.White,
                        contentColor   = Green500
                    ),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        "View Recipe",
                        fontWeight = FontWeight.SemiBold,
                        style      = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRandomMealBanner() {
    ModernAppJetpackComposeTheme {
        RandomMealBanner(
            mealName     = "Teriyaki Chicken",
            mealCategory = "Chicken",
            imageUrl     = "https://www.themealdb.com/images/media/meals/wvpsxx1468256321.jpg"
        )
    }
}
