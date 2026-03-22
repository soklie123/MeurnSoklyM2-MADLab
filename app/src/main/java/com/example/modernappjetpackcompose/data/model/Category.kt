package com.example.modernappjetpackcompose.data.model

import com.google.gson.annotations.SerializedName
data class Category (
    @SerializedName("id")          val id: String,
    @SerializedName("category")    val name: String,
    @SerializedName("category_thumb")  val thumbnail: String? = null,
    @SerializedName("category_description") val description: String?
)