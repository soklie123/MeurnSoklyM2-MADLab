package com.example.modernappjetpackcompose.data.model

import com.google.gson.annotations.SerializedName

data class Ingredient (
    @SerializedName("ingredient") val ingredient: String,
    @SerializedName("measure")    val measure: String
)