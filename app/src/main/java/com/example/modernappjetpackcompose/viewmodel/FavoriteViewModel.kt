// viewmodel/FavoriteViewModel.kt
package com.example.modernappjetpackcompose.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.modernappjetpackcompose.data.local.FavoriteDatabase
import com.example.modernappjetpackcompose.data.local.FavoriteEntity
import com.example.modernappjetpackcompose.repository.MealRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoriteViewModel(application: Application) : AndroidViewModel(application) {

    private val dao        = FavoriteDatabase.getDatabase(application).favoriteDao()
    private val repository = MealRepository(dao)

    // ✅ All favorites from Room DB as StateFlow
    val favorites: StateFlow<List<FavoriteEntity>> = repository
        .getFavorites()
        .stateIn(
            scope         = viewModelScope,
            started       = SharingStarted.WhileSubscribed(5000),
            initialValue  = emptyList()
        )

    fun addFavorite(favorite: FavoriteEntity) {
        viewModelScope.launch {
            repository.addFavorite(favorite)
        }
    }

    fun removeFavorite(favorite: FavoriteEntity) {
        viewModelScope.launch {
            repository.removeFavorite(favorite)
        }
    }

    fun toggleFavorite(favorite: FavoriteEntity) {
        viewModelScope.launch {
            if (repository.isFavorite(favorite.id)) {
                repository.removeFavorite(favorite)
            } else {
                repository.addFavorite(favorite)
            }
        }
    }
}