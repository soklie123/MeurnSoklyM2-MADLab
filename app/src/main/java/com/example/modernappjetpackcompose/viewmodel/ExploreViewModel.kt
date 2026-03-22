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


class ExploreViewModel(
    application: Application
): AndroidViewModel(application) {
    private val repository = MealRepository(
        dao = FavoriteDatabase.getDatabase(application).favoriteDao()
    )
    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories
    private val _meals = MutableStateFlow<List<Meal>>(emptyList())
    val meals: StateFlow<List<Meal>> = _meals
    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory
    // search query state
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error
    private var allMeals: List<Meal> = emptyList() // cache all meals
    init {
        loadExplore()
    }
    private fun loadExplore(){
        viewModelScope.launch {
            _isLoading.value = true
            try{
                allMeals = repository.getMeals()
                _meals.value = allMeals
                _categories.value = repository.getCategories()
            }catch(e: Exception){
                _error.value = e.message
            }finally {
                _isLoading.value = false

            }
        }
    }
    fun filterByCategory(category: String){
        _selectedCategory.value = category
        applyFilters()
    }
    fun onSearchQuery(query: String){
        _searchQuery.value = query
        applyFilters()
    }
    private fun applyFilters(){
        val category = selectedCategory.value
        val query = searchQuery.value

        _meals.value = allMeals
            .filter {
                meal ->
                category == "All" || meal.category.equals(category, ignoreCase = true)
            }
            .filter {meal ->
                query.isEmpty() || meal.name.contains(query, ignoreCase = true)
            }
    }
}
