package com.example.modernappjetpackcompose.navigation

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Home : Screen("home")
    object Explore : Screen("explore")
    object Favorite : Screen("favorite")
    object Detail : Screen("detail/{mealId}") {
        fun createRoute(mealId: String) = "detail/$mealId"
    }
    object MealList : Screen ("meallist/{filterType}/{filterValue}") {
        fun createRoute(filterType: String, filterValue: String) =
            "meallist/$filterType/$filterValue"
    }
}