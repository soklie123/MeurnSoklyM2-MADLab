// viewmodel/MealDetailViewModel.kt
package com.example.modernappjetpackcompose.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.modernappjetpackcompose.data.local.FavoriteDatabase
import com.example.modernappjetpackcompose.data.local.FavoriteEntity
import com.example.modernappjetpackcompose.data.model.Meal
import com.example.modernappjetpackcompose.repository.MealRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MealDetailViewModel(application: Application) : AndroidViewModel(application) {  // ✅

    private val repository = MealRepository(
        dao = FavoriteDatabase.getDatabase(application).favoriteDao()  // ✅
    )

    private val _meal = MutableStateFlow<Meal?>(null)
    val meal: StateFlow<Meal?> = _meal

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite

    fun loadMeal(mealId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val fetchedMeal = repository.getMealById(mealId)
                _meal.value = fetchedMeal
                // Check Room DB if already favorited
                _isFavorite.value = repository.isFavorite(mealId)
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun toggleFavorite() {
        val currentMeal = _meal.value ?: return // need meal data to save
        viewModelScope.launch {
            if (_isFavorite.value){
                repository.removeFavorite(
                    FavoriteEntity(
                        id = currentMeal.id,
                        name = currentMeal.name,
                        thumbnail = currentMeal.thumbnail,
                        category = currentMeal.category ?: "",
                        area = currentMeal.area ?: "",
                    )
                )
                _isFavorite.value = false
            } else {
                // Save to Room DB
                repository.addFavorite(
                    FavoriteEntity(
                        id = currentMeal.id,
                        name = currentMeal.name,
                        thumbnail = currentMeal.thumbnail,
                        category = currentMeal.category ?: "",
                        area = currentMeal.area ?: "",
                    )
                )
                _isFavorite.value = true
            }
        }
    }
}
