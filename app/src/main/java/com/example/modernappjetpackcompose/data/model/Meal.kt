package com.example.modernappjetpackcompose.data.model

import com.google.gson.annotations.SerializedName

data class Meal (
    @SerializedName("id")               val id: String,
    @SerializedName("meal")             val name: String,        // ← "meal" not "strMeal"
    @SerializedName("meal_thumb")       val thumbnail: String,   // ← "meal_thumb"
    @SerializedName("category")         val category: String?,
    @SerializedName("area")             val area: String?,
    @SerializedName("instructions")     val instructions: String?,
    @SerializedName("drink_alternate")  val drinkAlternate: String?,
    @SerializedName("tags")             val tags: String?,
    @SerializedName("youtube")          val youtube: String?,
    @SerializedName("source_url")       val sourceUrl: String?,
    @SerializedName("ingredients")      val ingredients: List<Ingredient>?,
    @SerializedName("categoryId")       val categoryId: String?
)