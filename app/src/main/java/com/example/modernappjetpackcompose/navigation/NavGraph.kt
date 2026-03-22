// navigation/NavGraph.kt
package com.example.modernappjetpackcompose.navigation

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.modernappjetpackcompose.data.local.OnboardingPreference
import com.example.modernappjetpackcompose.screens.detail.MealDetailScreen
import com.example.modernappjetpackcompose.screens.explore.ExploreScreen
import com.example.modernappjetpackcompose.screens.favorite.FavoriteScreen
import com.example.modernappjetpackcompose.screens.home.HomeScreen
import com.example.modernappjetpackcompose.screens.meallist.MealListScreen
import com.example.modernappjetpackcompose.screens.onboarding.OnboardingScreen
import kotlinx.coroutines.launch

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    val context     = LocalContext.current
    val pref        = remember { OnboardingPreference(context) }
    val scope       = rememberCoroutineScope()

    // null = not yet loaded, avoids wrong screen flash
    val isCompleted by pref.isCompleted.collectAsState(initial = null)

    // Wait until preference is actually read
    val startDestination = when (isCompleted) {
        true -> Screen.Home.route
        false -> Screen.Onboarding.route
        null ->return // Still load render nothing
    }


    NavHost(
        navController    = navController,
        startDestination = startDestination,
        modifier         = modifier
    ) {
        // Onboarding
        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onFinished = {
                    scope.launch {
                        pref.setCompleted()
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    }
                }
            )
        }

        // Home
        composable(Screen.Home.route) {
            HomeScreen(
                onMealClick = { mealId ->
                    navController.navigate(Screen.Detail.createRoute(mealId))
                },
                onCategoryClick = { category ->
                    navController.navigate(
                        Screen.MealList.createRoute("category", category)
                    )
                },
                onAreaClick = { area ->
                    navController.navigate(
                        Screen.MealList.createRoute("area", area)
                    )
                },
                onSeeAllPopular = {
                    navController.navigate(
                        Screen.MealList.createRoute("popular", "all")
                    )
                }
            )
        }

        // Explore
        composable(Screen.Explore.route) {
            ExploreScreen(
                onMealClick = { mealId ->
                    navController.navigate(Screen.Detail.createRoute(mealId))
                }
            )
        }

        // Favorite
        composable(Screen.Favorite.route) {
            FavoriteScreen(
                onMealClick = { mealId ->
                    navController.navigate(Screen.Detail.createRoute(mealId))
                }
            )
        }

        // MealList
        composable(
            route = Screen.MealList.route,
            arguments = listOf(
                navArgument("filterType")  { type = NavType.StringType },
                navArgument("filterValue") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val filterType  = backStackEntry.arguments?.getString("filterType")  ?: ""  // ✅ fixed
            val filterValue = backStackEntry.arguments?.getString("filterValue") ?: ""  // ✅ fixed
            MealListScreen(
                filter      = filterType,
                value       = filterValue,
                onMealClick = { mealId ->
                    navController.navigate(Screen.Detail.createRoute(mealId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        // Detail
        composable(
            route = Screen.Detail.route,
            arguments = listOf(
                navArgument("mealId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val mealId = backStackEntry.arguments?.getString("mealId") ?: return@composable
            // MealDetailScreen(mealId = mealId) ← uncomment when ready
            MealDetailScreen(
                mealId = mealId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
