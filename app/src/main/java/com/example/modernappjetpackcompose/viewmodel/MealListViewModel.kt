// viewmodel/MealListViewModel.kt
package com.example.modernappjetpackcompose.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.modernappjetpackcompose.data.local.FavoriteDatabase
import com.example.modernappjetpackcompose.data.model.Meal
import com.example.modernappjetpackcompose.repository.MealRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MealListViewModel(application: Application) : AndroidViewModel(application){

    private val repository = MealRepository(
        dao = FavoriteDatabase.getDatabase(application).favoriteDao()  // ✅
    )
    private val _meals     = MutableStateFlow<List<Meal>>(emptyList())
    val meals: StateFlow<List<Meal>> = _meals

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error     = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun loadMeals(filter: String, value: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _meals.value = when (filter) {
                    "category" -> repository.getMealsByCategory(value)
                    "area"     -> repository.getMealsByArea(value)
                    else       -> repository.getMeals()
                }
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }
}