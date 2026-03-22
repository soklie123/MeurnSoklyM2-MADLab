package com.example.modernappjetpackcompose.screens.onboarding

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Search
import androidx.compose.ui.graphics.vector.ImageVector

data class OnboardingPageData(
    val icon: ImageVector,
    val title: String,
    val description: String
)

 val onboardingPages = listOf(
     OnboardingPageData(
         icon = Icons.Outlined.Restaurant,
         title = "Discover Meals",
         description = "Browse hundreds of delicious meals from around the world, all in one place."
     ),
     OnboardingPageData(
         icon = Icons.Outlined.Search,
         title = "Explore Categories",
         description = "Filter meals by category or cuisine. Find exactly what you're craving."
     ),
     OnboardingPageData(
         icon        = Icons.Outlined.Favorite,
         title       = "Save Favourites",
         description = "Save your favourite recipes locally and access them anytime, even offline."
     )
 )
