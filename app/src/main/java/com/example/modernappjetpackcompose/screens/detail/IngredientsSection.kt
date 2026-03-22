// screens/detail/IngredientsSection.kt
package com.example.modernappjetpackcompose.screens.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.modernappjetpackcompose.data.model.Ingredient
import com.example.modernappjetpackcompose.ui.theme.Green100
import com.example.modernappjetpackcompose.ui.theme.Green500
import com.example.modernappjetpackcompose.ui.theme.ModernAppJetpackComposeTheme

@Composable
fun IngredientsSection(
    ingredients: List<Ingredient> = emptyList()
) {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {

        // Section header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Ingredients",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${ingredients.size} items",
                style = MaterialTheme.typography.bodySmall,
                color = Green500
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Ingredient grid — 2 per row
        val rows = ingredients.chunked(2)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            rows.forEach { rowIngredients ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    rowIngredients.forEach { ingredient ->
                        IngredientCard(
                            ingredient = ingredient,
                            modifier   = Modifier.weight(1f)
                        )
                    }
                    if (rowIngredients.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun IngredientCard(
    ingredient: Ingredient,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Green100)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = ingredient.ingredient,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = ingredient.measure,
            style = MaterialTheme.typography.bodySmall,
            color = Green500,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewIngredientsSection() {
    ModernAppJetpackComposeTheme {
        IngredientsSection(
            ingredients = listOf(
                Ingredient("Butter", "100g"),
                Ingredient("Sugar", "175g"),
                Ingredient("Eggs", "2 large"),
                Ingredient("Flour", "225g")
            )
        )
    }
}