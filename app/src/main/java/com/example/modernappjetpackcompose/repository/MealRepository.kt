package com.example.modernappjetpackcompose.repository

import com.example.modernappjetpackcompose.data.local.FavoriteDao
import com.example.modernappjetpackcompose.data.local.FavoriteEntity
import com.example.modernappjetpackcompose.data.model.Category
import com.example.modernappjetpackcompose.data.model.Meal
import com.example.modernappjetpackcompose.data.remote.RetrofitInstance
import kotlinx.coroutines.flow.Flow

class MealRepository(
    private val dao: FavoriteDao
) {
    private val api = RetrofitInstance.api

    // Fetch all meals
    suspend fun getMeals(): List<Meal> = api.getMeals()

    // Random meal — fetch all then pick one randomly
    suspend fun getRandomMeal(): Meal = api.getMeals().random()

    // Popular meals — first 10
    suspend fun getPopularMeals(): List<Meal> = api.getMeals().take(10)

    // Meals by category
    suspend fun getMealsByCategory(category: String): List<Meal> = api.getMeals().filter {
        it.category.equals(category, ignoreCase = true)
    }
    // Search meals by name
    suspend fun searchMeals(query: String): List<Meal> =
        api.getMeals().filter {
            it.name.contains(query, ignoreCase = true)
        }
    // Fetch all categories
    suspend fun getCategories(): List<Category> = api.getCategories()

    // Get meal by id
    suspend fun getMealById(id: String): Meal? =
        api.getMeals().find{it.id == id}
    suspend fun getMealsByArea(area: String): List<Meal> =
        api.getMeals().filter {
            it.area.equals(area, ignoreCase = true)
        }
    fun getFavorites(): Flow<List<FavoriteEntity>> = dao.getAllFavorites()
    suspend fun addFavorite(f: FavoriteEntity)          = dao.insertFavorite(f)
    suspend fun removeFavorite(f: FavoriteEntity)       = dao.deleteFavorite(f)
    suspend fun isFavorite(id: String): Boolean        = dao.isFavorite(id)
}