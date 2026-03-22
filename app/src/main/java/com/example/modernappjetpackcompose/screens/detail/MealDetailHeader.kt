
package com.example.modernappjetpackcompose.screens.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.modernappjetpackcompose.ui.theme.ModernAppJetpackComposeTheme

@Composable
fun MealDetailHeader(
    name: String = "Sticky Toffee Pudding",
    category: String = "Dessert",
    area: String = "British",
    tags: String = "Pudding, Cake",
    imageUrl: String = ""
) {
    Column {
        // ✅ Full width meal image
        AsyncImage(
            model = imageUrl,
            contentDescription = name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {

            // Meal name
            Text(
                text = name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Category + Area row
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (category.isNotEmpty()) {
                    AssistChip(
                        onClick = {},
                        label   = { Text("🍽 $category") }
                    )
                }
                if (area.isNotEmpty()) {
                    AssistChip(
                        onClick = {},
                        label   = { Text("🌍 $area") }
                    )
                }
            }

            // Tags
            if (tags.isNotEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "🏷 $tags",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMealDetailHeader() {
    ModernAppJetpackComposeTheme {
        MealDetailHeader()
    }
}