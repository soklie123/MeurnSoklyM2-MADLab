package com.example.modernappjetpackcompose.data.remote

import com.example.modernappjetpackcompose.data.model.Category
import com.example.modernappjetpackcompose.data.model.Meal
import retrofit2.http.GET

interface MealApiService {

    // GET https://meal-db-sandy.vercel.app/meals
    @GET("meals")
    suspend fun getMeals(): List<Meal>

    // GET https://meal-db-sandy.vercel.app/categories
    @GET("categories")
    suspend fun getCategories(): List<Category>

}