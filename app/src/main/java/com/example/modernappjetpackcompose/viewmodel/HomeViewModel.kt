// viewmodel/HomeViewModel.kt
package com.example.modernappjetpackcompose.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.modernappjetpackcompose.data.local.FavoriteDatabase
import com.example.modernappjetpackcompose.data.model.Category
import com.example.modernappjetpackcompose.data.model.Meal
import com.example.modernappjetpackcompose.repository.MealRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(application: Application) : AndroidViewModel(application) {  // ✅ changed

    // ✅ Build repository with dao from database
    private val repository = MealRepository(
        dao = FavoriteDatabase.getDatabase(application).favoriteDao()
    )

    private val _randomMeal = MutableStateFlow<Meal?>(null)
    val randomMeal: StateFlow<Meal?> = _randomMeal

    private val _popularMeals = MutableStateFlow<List<Meal>>(emptyList())
    val popularMeals: StateFlow<List<Meal>> = _popularMeals

    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories

    private val _areas = MutableStateFlow<List<String>>(emptyList())
    val areas: StateFlow<List<String>> = _areas

    private val _areaFilteredMeals = MutableStateFlow<List<Meal>>(emptyList())
    val areaFilteredMeals: StateFlow<List<Meal>> = _areaFilteredMeals

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init { loadHome() }

    fun loadHome() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val meals = repository.getMeals()
                _randomMeal.value        = meals.random()
                _popularMeals.value      = meals.take(10)
                _categories.value        = repository.getCategories()
                _areaFilteredMeals.value = meals

                _areas.value = meals
                    .mapNotNull { it.area }
                    .distinct()
                    .sorted()

            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refreshRandomMeal() {
        viewModelScope.launch {
            try {
                _randomMeal.value = repository.getRandomMeal()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun filterMealsByArea(area: String) {
        viewModelScope.launch {
            try {
                _areaFilteredMeals.value = repository.getMealsByArea(area)
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}